package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TicketMachineResponse(
    @JsonProperty("response") Response<TicketMachineInfo> response
) {

  /**
   * 지하철 승차권 자동발매기 상세 정보
   *
   * @param facilityNo 시설번호 (fcltNo)
   * @param facilityName 시설명 (fcltNm) - 내부 관리용 이름이 많음 (예: "전자)발매기...")
   * @param lineName 호선명 (lineNm)
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param managementNo 관리번호 (mngNo)
   * @param machineType 기계 유형 (tkmchnType) - **핵심 정보** (예: "발매/충전 겸용", "교통카드 충전기")
   * @param quantity 설치 수량 (tkmchnQty) - (예: "1", "3")
   * @param detailPosition 상세 위치 (dtlPstn) - (예: "(B1) 6번 출입구 개집표기 방향")
   * @param nearEntranceNo 근접 출입구 번호 (vcntEntrcNo)
   * @param groundUndergroundType 지상/지하 구분 (grndUdgdSe)
   * @param floor 위치한 층 (stnFlr)
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record TicketMachineInfo(
      @JsonProperty("fcltNo") String facilityNo,
      @JsonProperty("fcltNm") String facilityName,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("mngNo") String managementNo,
      @JsonProperty("tkmchnType") String machineType,
      @JsonProperty("tkmchnQty") String quantity,
      @JsonProperty("dtlPstn") String detailPosition,
      @JsonProperty("vcntEntrcNo") String nearEntranceNo,
      @JsonProperty("grndUdgdSe") String groundUndergroundType,
      @JsonProperty("stnFlr") String floor
  ) {}
}