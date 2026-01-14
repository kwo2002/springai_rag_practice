package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
     * 아이템 리스트 래퍼
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Items<T>(
        @JsonProperty("item") List<T> itemList
    ) {}
