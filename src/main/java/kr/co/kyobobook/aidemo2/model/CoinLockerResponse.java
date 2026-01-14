package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CoinLockerResponse(
    @JsonProperty("response") Response<CoinLockerInfo> response
) {

  /**
   * 지하철 물품보관함(T-Locker) 상세 정보
   *
   * @param facilityName 시설명 (lckrNm)
   * @param stationName 역명 (stnNm)
   * @param lineName 호선명 (lineNm)
   * @param detailPosition 상세 위치 (lckrDtlLocNm) - 예: "4번 출입구 계단 밑"
   * @param totalCount 전체 보관함 수 (lckrCnt)
   * @param availableSmall 사용 가능 소형 수 (usePsbltySmttypeLckrCnt) - **핵심 정보**
   * @param availableMedium 사용 가능 중형 수 (usePsbltyMdtypeLckrCnt)
   * @param availableLarge 사용 가능 대형 수 (usePsbltyLrtypeLckrCnt)
   * @param feeExplanation 요금 설명 (utztnCrgExpln)
   * @param paymentMethods 결제 수단 (stlmMnsNm)
   * @param usageMethod 이용 방법 (useMthdExpln) - 앱/OTP 사용법
   * @param customerServiceTel 고객센터 전화번호 (custCntrTelno)
   * @param operationStart 평일 운영 시작 시각 (wkdayOperBgngTm) - 포맷팅 필요
   * @param operationEnd 평일 운영 종료 시각 (wkdayOperEndTm) - 포맷팅 필요
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record CoinLockerInfo(
      @JsonProperty("lckrNm") String facilityName,
      @JsonProperty("stnNm") String stationName,
      @JsonProperty("lineNm") String lineName,
      @JsonProperty("lckrDtlLocNm") String detailPosition,

      // 수량 정보 (Integer)
      @JsonProperty("lckrCnt") Integer totalCount,
      @JsonProperty("usePsbltySmttypeLckrCnt") Integer availableSmall,
      @JsonProperty("usePsbltyMdtypeLckrCnt") Integer availableMedium,
      @JsonProperty("usePsbltyLrtypeLckrCnt") Integer availableLarge,

      // 이용 정보
      @JsonProperty("utztnCrgExpln") String feeExplanation,
      @JsonProperty("stlmMnsNm") String paymentMethods,
      @JsonProperty("useMthdExpln") String usageMethod,
      @JsonProperty("custCntrTelno") String customerServiceTel,

      // 시간 정보 (String "HHMMSS")
      @JsonProperty("wkdayOperBgngTm") String operationStart,
      @JsonProperty("wkdayOperEndTm") String operationEnd
  ) {}
}