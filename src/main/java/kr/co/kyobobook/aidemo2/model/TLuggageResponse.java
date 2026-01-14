package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TLuggageResponse(
    @JsonProperty("response") Response<TLuggageInfo> response
) {

  /**
   * 지하철 또타러기지(유인 짐 보관/배송 센터) 상세 정보
   *
   * @param lineName 호선명 (lineNm)
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param groundUndergroundType 지상/지하 구분 (grndUdgdSe)
   * @param floor 위치한 층 (stnFlr)
   * @param detailPosition 상세 위치 (dtlPstn) - 예: "1호선 1번 출구에서..."
   * @param operatorName 운영기관명 (operInstNm) - 예: "서울도시철도엔지니어링㈜"
   * @param operatorTelNo 운영기관 전화번호 (operInstTelno)
   * @param usageFee 이용 요금 정보 (utztnCrg) - **핵심 정보** (예: "대형: 6,000원...")
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record TLuggageInfo(
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("grndUdgdSe") String groundUndergroundType,
      @JsonProperty("stnFlr") String floor,
      @JsonProperty("dtlPstn") String detailPosition,
      @JsonProperty("operInstNm") String operatorName,
      @JsonProperty("operInstTelno") String operatorTelNo,
      @JsonProperty("utztnCrg") String usageFee
  ) {}
}