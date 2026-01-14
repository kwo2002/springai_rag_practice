package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class RerankResponse {

    private String object;
    private List<Result> results;
    private String model;
    private Usage usage;
    private String id;
    private Long created;

    @Data
    public static class Result {
        @JsonProperty("relevance_score")
        private Double relevanceScore;

        private Integer index;

        // return_documents가 false면 null이 올 수 있음
        private String document;
    }

    @Data
    public static class Usage {
        @JsonProperty("prompt_tokens")
        private Integer promptTokens;

        @JsonProperty("total_tokens")
        private Integer totalTokens;
    }
}