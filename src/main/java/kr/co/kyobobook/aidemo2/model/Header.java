package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
     * @param resultCode 결과코드 (스키마상 integer)
     * @param resultMsg 결과메세지
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Header(
        @JsonProperty("resultCode") String resultCode,
        @JsonProperty("resultMsg") String resultMsg
    ) {}
