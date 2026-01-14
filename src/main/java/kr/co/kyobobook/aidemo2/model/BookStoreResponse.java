package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BookStoreResponse(
    @JsonProperty("response") Response<BookstoreInfo> response
) {

  /**
   * 지하철 편의시설 위치 정보 도서판매대 조회
   * @param fcltNm 지하철 편의시설 - 도서판매대 (예: "도서판매대")
   * @param mngNo 지하철 편의시설 관리번호 (예: null)
   * @param lineNm 호선명 (예: "6호선")
   * @param stnCd 해당 지하철 역코드 (예: "2615")
   * @param stnNm 해당 지하철 역명 (예: "연신내")
   * @param stnNo 해당 지하철 역번호 (예: "614")
   * @param crtrYmd 기준일자 (일자형식: YYYYMMDD) (예: "20250531")
   * @param grndUdgdSe 지하철 편의시설 위치 지상/지하 구분 (예: "지하")
   * @param stnFlr 지하철 편의시설이 위치한 층 (예: "B1")
   * @param dtlPstn 지하철 편의시설 위치 (예: "고객안내센터 앞")
   * @param vcntEntrcNo 지하철 편의시설 근접 출입구 번호 (예: "6호선 대합실")
   * @param operInstTelno 지하철 편의시설 - 운영기관 전화번호 (예: "0222344230")
   * @param utztnPsbltyHr 지하철 편의시설 - 이용가능시간 (예: "12:00~20:00")
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record BookstoreInfo(
      @JsonProperty("fcltNm")
      String fcltNm,

      @JsonProperty("mngNo")
      String mngNo,

      @JsonProperty("lineNm")
      String lineNm,

      @JsonProperty("stnCd")
      String stnCd,

      @JsonProperty("stnNm")
      String stnNm,

      @JsonProperty("stnNo")
      String stnNo,

      @JsonProperty("crtrYmd")
      String crtrYmd,

      @JsonProperty("grndUdgdSe")
      String grndUdgdSe,

      @JsonProperty("stnFlr")
      String stnFlr,

      @JsonProperty("dtlPstn")
      String dtlPstn,

      @JsonProperty("vcntEntrcNo")
      String vcntEntrcNo,

      @JsonProperty("operInstTelno")
      String operInstTelno,

      @JsonProperty("utztnPsbltyHr")
      String utztnPsbltyHr
  ) {}
}