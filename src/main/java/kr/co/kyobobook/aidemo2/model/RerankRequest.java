package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class RerankRequest {

    private String query;
    
    private List<String> documents;

    @JsonProperty("return_documents")
    @Builder.Default
    private Boolean returnDocuments = false;

    @JsonProperty("raw_scores")
    @Builder.Default
    private Boolean rawScores = false;

    // "BAAI/bge-reranker-v2-m3" 등 모델명 지정
    private String model;

    @JsonProperty("top_n")
    private Integer topN;
}