package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RestroomResponse(
    @JsonProperty("response") Response<RestroomInfo> response
) {

  /**
   * 지하철 화장실 상세 정보
   *
   * @param facilityNo 시설번호 (fcltNo)
   * @param facilityName 시설명 (fcltNm) - 예: "건축)대합실화장실..."
   * @param lineName 호선명 (lineNm)
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param managementNo 관리번호 (mngNo)
   * @param gateInOut 게이트 내외 구분 (gateInoutSe) - **핵심 정보** (예: "내", "외")
   * @param groundUndergroundType 지상/지하 구분 (grndUdgdSe)
   * @param nearEntranceNo 근접 출입구 번호 (vcntEntrcNo)
   * @param detailPosition 상세 위치 (dtlPstn)
   * @param restroomType 화장실 상세 구분 (rstrmInfo) - (예: 남녀구분 등)
   * @param floor 위치한 층 (stnFlr)
   * @param wheelchairAccessible 휠체어 접근 가능 여부 (whlchrAcsPsbltyYn) - (Y/N)
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record RestroomInfo(
      @JsonProperty("fcltNo") String facilityNo,
      @JsonProperty("fcltNm") String facilityName,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("mngNo") String managementNo,
      @JsonProperty("gateInoutSe") String gateInOut,
      @JsonProperty("grndUdgdSe") String groundUndergroundType,
      @JsonProperty("vcntEntrcNo") String nearEntranceNo,
      @JsonProperty("dtlPstn") String detailPosition,
      @JsonProperty("rstrmInfo") String restroomType,
      @JsonProperty("stnFlr") String floor,
      @JsonProperty("whlchrAcsPsbltyYn") String wheelchairAccessible
  ) {}
}