package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
    public record Response<T>(
        @JsonProperty("header") Header header,
        @JsonProperty("body") Body<T> body
    ) {}