package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
     * @param numOfRows 페이지 결과 수
     * @param pageNo 페이지 번호
     * @param totalCount 데이터 총 개수
     * @param items 조회 데이터 배열 래퍼
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Body<T>(
        @JsonProperty("numOfRows") Integer numOfRows,
        @JsonProperty("pageNo") Integer pageNo,
        @JsonProperty("totalCount") Integer totalCount,
        @JsonProperty("items") Items<T> items
    ) {}