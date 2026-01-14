package kr.co.kyobobook.aidemo2.genai.etl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class MyPagePdfDocumentReader {
    private static final Logger logger = LoggerFactory.getLogger(MyPagePdfDocumentReader.class);
    private final VectorStore vectorStore;

    public MyPagePdfDocumentReader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }


    // 2. 대용량 PDF 처리 로직
    public void processLargePdfFiles(Resource[] resources) {
        // 병렬 스트림으로 여러 파일을 동시에 처리 (속도 향상)
        Arrays.stream(resources).parallel().forEach(resource -> {
            try {
                // [Extract] PDF 읽기
                PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(resource,
                    PdfDocumentReaderConfig.builder()
                        .withPageTopMargin(0)
                        .withPagesPerDocument(1) // 페이지 단위로 1차 분리
                        .build());

                List<Document> rawDocuments = pdfReader.get();

                // [Transform] 메타데이터 추가 (파일명 등)
                rawDocuments.forEach(doc -> {
                    doc.getMetadata().put("filename", resource.getFilename());
                    doc.getMetadata().put("ingestion_date", LocalDate.now().toString());
                });

                // [Transform] 토큰 단위로 정교하게 자르기
                // defaultChunkSize: 800 토큰 (약 3000자), minChunkSizeChars: 350자
                TokenTextSplitter splitter = new TokenTextSplitter(800, 350, 5, 10000, true);
                List<Document> splitDocuments = splitter.apply(rawDocuments);

                // [Load] 벡터 DB 저장 (BatchingStrategy가 자동 적용됨)
                // 한 번에 많은 양을 넘겨도 내부적으로 쪼개서 처리함
                vectorStore.add(splitDocuments);

                logger.info("Processed file: {} with {} chunks", resource.getFilename(), splitDocuments.size());

            } catch (Exception e) {
                logger.error("Failed to process " + resource.getFilename(), e);
                // 전체 프로세스가 멈추지 않도록 예외를 로깅만 하고 넘어감
            }
        });
    }

    List<Document> getDocsFromPdfWithCatalog() throws Exception {

        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("file:/Users/binchoi/Downloads/confl_pdf/**/*.pdf");

        for (Resource resource : resources) {
            PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(resource,
                PdfDocumentReaderConfig.builder()
                    .withPageTopMargin(0)
                    .withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
                        .withNumberOfTopTextLinesToDelete(0)
                        .build())
                    .withPagesPerDocument(1)
                    .build());

            List<Document> documents = pdfReader.get();

            TokenTextSplitter tokenTextSplitter = new TokenTextSplitter(800, 350, 5, 10000, true);
            List<Document> splitDocuments = tokenTextSplitter.apply(documents);

            logger.info("Split into {} chunks.", splitDocuments.size());

            try {
                vectorStore.add(splitDocuments);
                logger.info("Successfully loaded json data into pgvector.");
            } catch (Exception e) {
                logger.error("Failed to load json data into pgvector.", e);
                throw new RuntimeException("Failed to load json data into pgvector.", e);
            }
        }

	    return null;
    }
}