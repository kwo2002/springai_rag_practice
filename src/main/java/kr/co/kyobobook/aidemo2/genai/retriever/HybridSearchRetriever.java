package kr.co.kyobobook.aidemo2.genai.retriever;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.Query;
import org.springframework.ai.rag.retrieval.search.DocumentRetriever;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Stream;

@Component
public class HybridSearchRetriever implements DocumentRetriever {
    private final JdbcTemplate postgresJdbcTemplate;
    private final VectorStore vectorStore;

    public HybridSearchRetriever(JdbcTemplate postgresJdbcTemplate, VectorStore vectorStore) {
        this.postgresJdbcTemplate = postgresJdbcTemplate;
        this.vectorStore = vectorStore;
    }

    @Override
    public List<Document> retrieve(Query query) {

        String q = query.text();
        List<Document> denseDocuments = this.vectorStore.similaritySearch(
            SearchRequest.builder()
                .query(q)
                .topK(50) // 유사한 문서 상위 5개 추출 [8]
                .similarityThreshold(0.3) // 유사도 임계값 설정 [9]
                .build()
        );

        List<Document> sparseDocuments = searchPostgresFts(q, 50);

        Map<String, Document> d = new HashMap<>();
        Stream.concat(denseDocuments.stream(), sparseDocuments.stream())
            .forEach(document -> {
                d.putIfAbsent(document.getId(), document);
            });

        return new ArrayList<>(d.values());
    }

    // JDBC를 이용한 Sparse 검색 구현
    private List<Document> searchPostgresFts(String query, int topK) {
        ObjectMapper objectMapper = new ObjectMapper();

        String likeQuery = "%" + query + "%";
        String sql = """
            SELECT id, content, metadata,
                   bigm_similarity(content, ?) as sim_score
            FROM vector_store
            WHERE content LIKE ?  -- 인덱스를 타는 고속 검색 조건
            ORDER BY sim_score DESC -- 유사도 높은 순 정렬
            LIMIT ?
        """;

        return postgresJdbcTemplate.query(sql, (rs, rowNum) -> {
            String id = rs.getString("id");
            String content = rs.getString("content");
            String metaJson = rs.getString("metadata");

            Map<String, Object> metadata = new HashMap<>();
            try {
                if (metaJson != null) {
                    metadata = objectMapper.readValue(metaJson, new TypeReference<>() {});
                }
            } catch (Exception e) {
                // 로깅 처리 필요
            }

            return new Document(id, content, metadata);
        }, query, likeQuery, topK);
    }
}
