package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BicycleStorageResponse(
    @JsonProperty("response") Response<BicycleStorageInfo> response
) {

  /**
   * 지하철 자전거 보관함 상세 정보
   *
   * @param facilityName 시설명 (fcltNm) - 예: "자전거보관함"
   * @param managementNo 관리번호 (mngNo)
   * @param lineName 호선명 (lineNm)
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param nearEntranceNo 근접 출입구 번호 (vcntEntrcNo)
   * @param detailPosition 상세 위치 (dtlPstn) - 예: "1번 출구에서 약 100미터"
   * @param capacity 보관 대수 (keepCntom) - 예: "10"
   * @param operatorName 운영기관명 (operInstNm) - 예: "서울특별시 용산구청"
   * @param operatorTelNo 운영기관 전화번호 (operInstTelno)
   * @param installationType 설치 구분 (instlSe)
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record BicycleStorageInfo(
      @JsonProperty("fcltNm") String facilityName,
      @JsonProperty("mngNo") String managementNo,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("vcntEntrcNo") String nearEntranceNo,
      @JsonProperty("dtlPstn") String detailPosition,
      @JsonProperty("keepCntom") String capacity,
      @JsonProperty("operInstNm") String operatorName,
      @JsonProperty("operInstTelno") String operatorTelNo,
      @JsonProperty("instlSe") String installationType
  ) {}
}