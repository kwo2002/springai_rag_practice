package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ATMInfoResponse(
    @JsonProperty("response") Response<ATMInfo> response
) {

  /**
   * 지하철 ATM(현금자동입출금기) 상세 정보
   *
   * @param facilityName 시설명 (fcltNm) - 예: "ATM"
   * @param managementNo 관리번호 (mngNo)
   * @param lineName 호선명 (lineNm)
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param groundUndergroundType 지상/지하 구분 (grndUdgdSe)
   * @param floor 위치한 층 (stnFlr)
   * @param detailPosition 상세 위치 (dtlPstn)
   * @param financialInstitutionName 금융기관명/운영사 (fnstNm) - 예: "효성티앤에스", "신한은행"
   * @param operatorTelNo 운영기관 전화번호 (operInstTelno)
   * @param usageHours 이용 가능 시간 (utztnPsbltyHr)
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record ATMInfo(
      @JsonProperty("fcltNm") String facilityName,
      @JsonProperty("mngNo") String managementNo,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("grndUdgdSe") String groundUndergroundType,
      @JsonProperty("stnFlr") String floor,
      @JsonProperty("dtlPstn") String detailPosition,
      @JsonProperty("fnstNm") String financialInstitutionName,
      @JsonProperty("operInstTelno") String operatorTelNo,
      @JsonProperty("utztnPsbltyHr") String usageHours
  ) {}
}