package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ParkingLotResponse(
    @JsonProperty("response") Response<ParkingLotInfo> response
) {

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record ParkingLotInfo(
      // 1. 기본 식별 정보
      @JsonProperty("pkltMngNo") String parkingManagementNo, // 주차장 관리번호
      @JsonProperty("pkltNm") String parkingName,            // 주차장명
      @JsonProperty("pkltSe") String parkingSection,         // 주차장 구분 (공영 등)
      @JsonProperty("pkltType") String parkingType,          // 주차장 유형 (노외 등)
      @JsonProperty("mngNo") String managementNo,            // 관리번호 (null 가능)

      // 2. 위치 및 역 정보
      @JsonProperty("lineNm") String lineName,               // 호선명
      @JsonProperty("stnCd") String stationCode,             // 역코드
      @JsonProperty("stnNm") String stationName,             // 역명
      @JsonProperty("stnNo") String stationNo,               // 역번호
      @JsonProperty("vcntEntrcNo") String nearEntranceNo,    // 근접 출입구 번호
      @JsonProperty("lctnRoadNmAddr") String roadAddress,    // 도로명 주소
      @JsonProperty("lctnLotnoAddr") String lotNumberAddress,// 지번 주소
      @JsonProperty("LAT") Double latitude,                  // 위도 (JSON Number)
      @JsonProperty("LOT") Double longitude,                 // 경도 (JSON Number)

      // 3. 주차 공간 정보
      @JsonProperty("prkCmptmtCnt") Integer capacity,        // 주차 구획수 (JSON Number)
      @JsonProperty("gdarSe") String gradeSection,           // 급지 구분
      @JsonProperty("pwdbsDvrPrkZoneHldYn") String hasDisabilityZone, // 장애인 주차구역 보유 여부 (null 가능)

      // 4. 운영 시간 (String "00:00")
      @JsonProperty("operDow") String operationDays,         // 운영 요일
      @JsonProperty("wkdayOperBgngTm") String weekdayStartTime,
      @JsonProperty("wkdayOperEndTm") String weekdayEndTime,
      @JsonProperty("satOperBgngTm") String satStartTime,
      @JsonProperty("satOperEndTm") String satEndTime,
      @JsonProperty("lhldyOperBgngTm") String holidayStartTime,
      @JsonProperty("lhldyOperEndTm") String holidayEndTime,

      // 5. 요금 정보 (JSON Number)
      @JsonProperty("crgInfo") String feeType,               // 요금 정보 (유료/무료)
      @JsonProperty("prkBscHr") Integer basicTimeMinutes,    // 기본 시간(분)
      @JsonProperty("prkBscCrg") Integer basicFee,           // 기본 요금(원)
      @JsonProperty("addUnitHr") Integer additionalTimeMinutes, // 추가 단위 시간(분)
      @JsonProperty("addUnitCrg") Integer additionalFee,     // 추가 단위 요금(원)
      @JsonProperty("dayPrkvCrgAplyHr") Integer dailyPassHours, // 일주차 적용 시간
      @JsonProperty("dayPrkvCrg") Integer dailyPassFee,      // 일주차 요금
      @JsonProperty("mmCmtkCrg") Integer monthlyPassFee,     // 월 정기권 요금
      @JsonProperty("stlmMthd") String paymentMethod,        // 결제 방법 (null 가능)

      // 6. 관리 기관
      @JsonProperty("pvsnInstNm") String providerName,       // 제공 기관명
      @JsonProperty("mngInstNm") String operatorName,        // 관리 기관명
      @JsonProperty("mngInstTelno") String operatorTelNo,    // 문의 전화번호
      @JsonProperty("spcltMttr") String specialNotes,        // 특기사항 (null 가능)
      @JsonProperty("crtrYmd") String referenceDate          // 기준일자
  ) {}
}