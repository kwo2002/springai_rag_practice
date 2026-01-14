package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CultureFacilityResponse(
    @JsonProperty("response") Response<CulturalFacilityInfo> response
) {

  /**
   * 지하철 문화시설(공연장, 전시장, 회의실 등) 상세 정보
   *
   * @param facilityName 시설명 (fcltNm)
   * @param managementNo 관리번호 (mngNo)
   * @param lineName 호선명 (lineNm)
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param groundUndergroundType 지상/지하 구분 (grndUdgdSe)
   * @param floor 위치한 층 (stnFlr)
   * @param nearEntranceNo 근접 출입구 번호 (vcntEntrcNo)
   * @param detailPosition 상세 위치 (dtlPstn)
   * @param operatorTelNo 운영기관 전화번호 (operInstTelno)
   * @param usageFee 대여 비용 (utztnCrg) - 예: "무료", "1시간 5만원"
   * @param equipment 보유 장비 (cultrFcltHldEqpmnt) - 예: "앰프, 마이크, 조명"
   * @param usageHours 이용 가능 시간 (utztnPsbltyHr)
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record CulturalFacilityInfo(
      @JsonProperty("fcltNm") String facilityName,
      @JsonProperty("mngNo") String managementNo,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("grndUdgdSe") String groundUndergroundType,
      @JsonProperty("stnFlr") String floor,
      @JsonProperty("vcntEntrcNo") String nearEntranceNo,
      @JsonProperty("dtlPstn") String detailPosition,
      @JsonProperty("operInstTelno") String operatorTelNo,
      @JsonProperty("utztnCrg") String usageFee,
      @JsonProperty("cultrFcltHldEqpmnt") String equipment,
      @JsonProperty("utztnPsbltyHr") String usageHours
  ) {}
}