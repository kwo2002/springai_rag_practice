package kr.co.kyobobook.aidemo2.genai.etl;

import kr.co.kyobobook.aidemo2.model.DkyoboContentsDto;
import kr.co.kyobobook.aidemo2.service.TextEmbeddingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class DkyobobookEtlService {
    private static final Logger logger = LoggerFactory.getLogger(DkyobobookEtlService.class);
    private final JdbcTemplate dkyoboJdbcTemplate;
    private final VectorStore vectorStore;
    private final TextEmbeddingService textEmbeddingService;

    public DkyobobookEtlService(JdbcTemplate dkyoboJdbcTemplate, VectorStore vectorStore, TextEmbeddingService textEmbeddingService) {
        this.dkyoboJdbcTemplate = dkyoboJdbcTemplate;
        this.vectorStore = vectorStore;
        this.textEmbeddingService = textEmbeddingService;
    }


    public void ingestDocuments() throws IOException {
        String query = """
            select BRCD, CTTS_HNGL_NAME, SMMRY_CNTT, PUBC_NAME, SNTN_AUTH_NAME, SNTN_AUTH_CODE
            from tm_full_ctts_mstr
            order by RGST_DTTM desc limit 1001, 3000
            """;

        List<DkyoboContentsDto> contentsList = this.dkyoboJdbcTemplate.query(query, new BeanPropertyRowMapper<>(DkyoboContentsDto.class));
        if(!CollectionUtils.isEmpty(contentsList)) {
            TokenTextSplitter tokenTextSplitter = new TokenTextSplitter(500, 100, 5, 10000, true);

            for (DkyoboContentsDto dkyoboContentsDto : contentsList) {
                try {
                    String enrichedContent = String.format("""
                        저자명: %s
                        책제목: %s
                        책요약: %s
                        출판사명: %s
                        """, dkyoboContentsDto.getSntnAuthName(), dkyoboContentsDto.getCttsHnglName(), dkyoboContentsDto.getSmmryCntt(), dkyoboContentsDto.getPubcName());

                    String sparseVector = this.textEmbeddingService.convertToSparseVector(enrichedContent);

//                    String enrichedContent = dkyoboContentsDto.getSmmryCntt();

                    if (StringUtils.hasText(enrichedContent)) {
                        Map<String, Object> metadata = new HashMap<>();
                        metadata.put("source", dkyoboContentsDto.getBrcd());
                        metadata.put("title", dkyoboContentsDto.getCttsHnglName());
                        metadata.put("brcd", dkyoboContentsDto.getBrcd());
                        metadata.put("sntnAuthName", dkyoboContentsDto.getSntnAuthName());
                        metadata.put("authCode", dkyoboContentsDto.getSntnAuthCode());

                        Document document = new Document(enrichedContent, metadata);

                        List<Document> splitDocuments = tokenTextSplitter.apply(List.of(document));
                        vectorStore.add(splitDocuments);
                        logger.info("Processed: {} -> {} chunks", dkyoboContentsDto.getCttsHnglName(), splitDocuments.size());
                    }
                } catch (Exception e) {
                    logger.error("예외발생: {}", e.getMessage());
                }
            }
        }

    }
}
