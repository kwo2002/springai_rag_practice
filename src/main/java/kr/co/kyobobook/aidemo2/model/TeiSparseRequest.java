package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeiSparseRequest {

    /**
     * 입력 텍스트 (단일 문자열 또는 문자열 리스트 가능하지만, 예시대로 String으로 처리)
     */
    private String inputs;

    @JsonProperty("prompt_name")
    private String promptName;

    @Builder.Default
    private boolean truncate = false;

    @JsonProperty("truncation_direction")
    @Builder.Default
    private String truncationDirection = "Right";
}