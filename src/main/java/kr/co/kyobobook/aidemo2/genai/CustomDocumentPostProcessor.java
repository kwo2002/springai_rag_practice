package kr.co.kyobobook.aidemo2.genai;

import kr.co.kyobobook.aidemo2.RerankClient;
import kr.co.kyobobook.aidemo2.model.RerankRequest;
import kr.co.kyobobook.aidemo2.model.RerankResponse;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.Query;
import org.springframework.ai.rag.postretrieval.document.DocumentPostProcessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class CustomDocumentPostProcessor implements DocumentPostProcessor {
    @Value("${app.ai.embedding.rerank.model}")
    private String rerankModel;

    private final RerankClient rerankClient;

    public CustomDocumentPostProcessor(RerankClient rerankClient) {
        this.rerankClient = rerankClient;
    }

    @Override
    public List<Document> process(Query query, List<Document> documents) {
        List<String> list = documents.stream().map(d -> d.getText()).toList();
        RerankRequest rerankRequest = RerankRequest.builder()
            .documents(list)
            .model(rerankModel)
            .query(query.text())
            .returnDocuments(true)
            .rawScores(true)
            .topN(10)
            .build();
        RerankResponse rerank = this.rerankClient.rerank(rerankRequest);
        List<RerankResponse.Result> results = rerank.getResults();

        List<RerankResponse.Result> sortedResults = results.stream().sorted(Comparator.comparing(RerankResponse.Result::getRelevanceScore).reversed()).toList();

        if (true) {
            throw new IllegalStateException();
        }

        return results.stream()
            .map(result -> Document.builder()
                .id(rerank.getId())
                .text(result.getDocument())
                .score(result.getRelevanceScore())
                .build())
            .toList();
    }
}
