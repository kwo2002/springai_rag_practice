package kr.co.kyobobook.aidemo2.genai.etl;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class HtmlIngestionService {
    private static final Logger logger = LoggerFactory.getLogger(HtmlIngestionService.class);
    private final VectorStore vectorStore;

    public HtmlIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Transactional
    public void ingestDocuments() throws IOException {
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("file:/Users/binchoi/Documents/confluence_htmls/*.html");

        // 문서 분할기 설정 (문맥 유지를 위해 청크 사이즈 조절 고려 가능)
        TokenTextSplitter tokenTextSplitter = new TokenTextSplitter(500, 100, 5, 10000, true);

        for (Resource resource : resources) {
            try {
                // 1. Jsoup으로 HTML 직접 파싱 (정밀한 제어)
                org.jsoup.nodes.Document jsoupDoc = Jsoup.parse(resource.getInputStream(), "UTF-8", "");

                // 2. 메타데이터 추출: 브레드크럼 (카테고리 경로)
                // 구조: <ol id="breadcrumbs"> -> <li> -> <span> -> <a href="...">텍스트</a>
                Elements breadcrumbLinks = jsoupDoc.select("#breadcrumbs li span a");
                List<String> categories = breadcrumbLinks.stream()
                    .map(Element::text)
                    .map(String::trim)
                    .collect(Collectors.toList());

                String categoryPath = String.join(" > ", categories); // 예: "제휴B2B개발팀 > B2B 종이책"

                // 3. 메타데이터 추출: 제목
                String title = jsoupDoc.select("#title-heading #title-text").text().trim();
                if (title.isEmpty()) title = "Untitled"; // 안전장치

                // 4. 본문 추출 (노이즈 제거)
                // 문서 전체 text()가 아니라, 실제 본문 영역만 타겟팅하는 것이 좋습니다.
                // Confluence의 경우 보통 'main-content' 또는 유사한 ID/Class를 가집니다.
                // 여기서는 예시로 body를 쓰되 네비게이션을 제외하는 로직을 추가합니다.
                jsoupDoc.select("#breadcrumbs").remove(); // 본문 텍스트에서 브레드크럼 중복 제거
                jsoupDoc.select("#main-header").remove(); // 헤더 중복 제거
                String bodyContent = jsoupDoc.body().text();

                // 5. [핵심] 콘텐츠 강화 (Content Enrichment)
                // 임베딩 벡터가 문서의 주제를 잘 반영하도록 명시적 정보를 텍스트에 추가
                String enrichedContent = String.format("""
                    [문서 정보]
                    카테고리: %s
                    제목: %s
                    
                    [본문 내용]
                    %s
                    """, categoryPath, title, bodyContent);

                // 6. 메타데이터 맵 구성
                Map<String, Object> metadata = new HashMap<>();
                metadata.put("source", Objects.requireNonNull(resource.getFilename()));
                metadata.put("title", title);
                metadata.put("category_path", categoryPath);

                // 필터링을 위한 계층별 저장 (나중에 "depth1 == '제휴B2B개발팀'" 등으로 검색 가능)
                if (categories.size() > 0) metadata.put("depth1", categories.get(0));
                if (categories.size() > 1) metadata.put("depth2", categories.get(1));
                if (categories.size() > 2) metadata.put("depth3", categories.get(2));

                // 7. Document 객체 생성
                Document document = new Document(enrichedContent, metadata);

                // 8. 분할 및 저장
                List<Document> splitDocuments = tokenTextSplitter.apply(List.of(document));

                // *Tip: 분할된 각 청크에도 원본 메타데이터가 자동으로 복사됩니다.
                vectorStore.add(splitDocuments);

                logger.info("Processed: {} -> {} chunks", title, splitDocuments.size());

            } catch (Exception e) {
                logger.error("Failed to process file: " + resource.getFilename(), e);
                // 전체 프로세스를 중단할지, 해당 파일만 건너뛸지 결정 (여기서는 로깅만 하고 계속 진행)
            }
        }
    }
}