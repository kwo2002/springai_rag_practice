package kr.co.kyobobook.aidemo2.genai.etl;

import kr.co.kyobobook.aidemo2.service.SparseMigrationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.test.annotation.Rollback;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EtlTest {
    @Autowired
    private MyPagePdfDocumentReader myPagePdfDocumentReader;

    @Autowired
    private HtmlIngestionService htmlIngestionService;

    @Autowired
    private DkyobobookEtlService dkyobobookEtlService;

    @Autowired
    private SparseMigrationService sparseMigrationService;
    @Test
    void storePdf() throws Exception {
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("file:/Users/binchoi/Downloads/confl_pdf/**/*.pdf");

        this.myPagePdfDocumentReader.processLargePdfFiles(resources);
    }

    @Test
    @Rollback(false)
    void storeHtml() throws Exception {
        this.htmlIngestionService.ingestDocuments();
    }

    @Test
    @Rollback(false)
    void storeDb() throws Exception {
        this.dkyobobookEtlService.ingestDocuments();
    }

    @Test
    @Rollback(false)
    void updateSparse() throws Exception {
        this.sparseMigrationService.migrateAll();
    }

}