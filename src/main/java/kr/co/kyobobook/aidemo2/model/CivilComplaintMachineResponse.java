package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CivilComplaintMachineResponse(
    @JsonProperty("response") Response<CivilComplaintMachineInfo> response
) {

  /**
   * 지하철 무인민원발급기 상세 정보
   *
   * @param facilityName 시설명 (dspnsrNm) - 예: "무인민원발급기"
   * @param stationCode 역코드 (stnCd)
   * @param stationName 역명 (stnNm)
   * @param lineName 호선명 (lineNm)
   * @param stationNo 역번호 (stnNo)
   * @param createdDate 기준일자 (crtrYmd)
   * @param groundUndergroundType 지상/지하 구분 (grndUdgdSe)
   * @param floor 위치한 층 (stnFlr)
   * @param detailPosition 상세 위치 (instlPlcDtlPstn)
   * @param managementAgency 운영기관명 (mngInstNm)
   * @param operatorTelNo 운영기관 전화번호 (operInstTelno)
   * @param usageFee 이용 요금 (utztnCrg)
   * @param weekdayStartTime 평일 시작 시간 (wkdayOperBgngTm)
   * @param weekdayEndTime 평일 종료 시간 (wkdayOperEndTm)
   * @param holidayStartTime 공휴일 시작 시간 (lhldyOperBgngTm)
   * @param holidayEndTime 공휴일 종료 시간 (lhldyOperEndTm)
   * @param operationNote 운영시간 참고 (operHrRefCn) - 예: "연중무휴"
   * @param registryIssueStatus 등기사항증명서 발급 여부 (rgMttrPrdocIssuSe)
   * @param familyRelationIssueStatus 가족관계 발급 여부 (famRelDelIssuSe)
   * @param wheelchairAccessible 휠체어 조작 가능 여부 (whlchrUserFnctnng)
   * @param voiceGuidance 시각장애인 음성안내 (vslimprdDvrVoiceGd)
   * @param brailleLabel 점자라벨 부착 (brailleLblAttch)
   * @param screenZoom 화면 확대 기능 (scrnEnlgmtFwk)
   * @param earphoneSocket 이어폰 소켓 (earphnSckt)
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record CivilComplaintMachineInfo(
      @JsonProperty("dspnsrNm") String facilityName,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("stnCd") String stationCode,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("stnNo") String stationNo,
      @JsonProperty("crtrYmd") String createdDate,
      @JsonProperty("grndUdgdSe") String groundUndergroundType,
      @JsonProperty("stnFlr") String floor,
      @JsonProperty("instlPlcDtlPstn") String detailPosition,
      @JsonProperty("mngInstNm") String managementAgency,
      @JsonProperty("operInstTelno") String operatorTelNo,
      @JsonProperty("utztnCrg") String usageFee,
      @JsonProperty("wkdayOperBgngTm") String weekdayStartTime,
      @JsonProperty("wkdayOperEndTm") String weekdayEndTime,
      @JsonProperty("lhldyOperBgngTm") String holidayStartTime,
      @JsonProperty("lhldyOperEndTm") String holidayEndTime,
      @JsonProperty("operHrRefCn") String operationNote,

      // 주요 발급 가능 여부
      @JsonProperty("rgMttrPrdocIssuSe") String registryIssueStatus,
      @JsonProperty("famRelDelIssuSe") String familyRelationIssueStatus,

      // 주요 편의 기능
      @JsonProperty("whlchrUserFnctnng") String wheelchairAccessible,
      @JsonProperty("vslimprdDvrVoiceGd") String voiceGuidance,
      @JsonProperty("brailleLblAttch") String brailleLabel,
      @JsonProperty("scrnEnlgmtFwk") String screenZoom,
      @JsonProperty("earphnSckt") String earphoneSocket
  ) {}
}