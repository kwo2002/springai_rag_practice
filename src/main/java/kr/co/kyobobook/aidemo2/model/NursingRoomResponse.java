package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NursingRoomResponse(
    @JsonProperty("response") Response<NursingRoomInfo> response
) {

  /**
   * 지하철 편의시설(수유실) 상세 정보
   *
   * @param fcltNm 시설명 (예: "수유실")
   * @param stnCd 역코드 (예: "0153")
   * @param stnNm 역명 (예: "종로3가")
   * @param lineNm 호선명 (예: "1호선")
   * @param stnNo 역번호 (예: "130")
   * @param crtrYmd 기준일자 (예: null)
   * @param fcltSeNm 구분 (예: "가족수유실", "모유수유실", "착유실")
   * @param cusarThrghSeNm 단독/고객안전실경유 여부 (예: "단독")
   * @param nrsrmUtztnMth 이용 방식 (예: "1인가족 단독사용")
   * @param stllAcsYn 유모차 접근 가능 여부 (Y/N)
   * @param doorItphnEn 출입문 인터폰 유무 (Y/N)
   * @param itphnEn 내부 인터폰 유무 (Y/N)
   * @param nrspcLockEn 수유공간 잠금장치 유무 (Y/N)
   * @param vstcdEn 방문증 필요 유무 (Y/N)
   * @param hnstzYn 손소독제 비치 여부 (Y/N)
   * @param dprSwchbrdCnt 기저귀 교환대 수 (숫자 또는 문자열)
   * @param dprBoxEn 기저귀 수거함 유무 (Y/N)
   * @param nrspttEn 수유용 칸막이 유무 (Y/N)
   * @param spsofaEn 1인용 소파 유무 (Y/N)
   * @param mpsofaEn 다인용 소파 유무 (Y/N)
   * @param tableEn 테이블 유무 (Y/N)
   * @param wshstndEn 세면대 유무 (Y/N)
   * @param trmmtEn 온도계 유무 (Y/N)
   * @param hgmtEn 습도계 유무 (Y/N)
   * @param wthtEn 온수기 유무 (Y/N)
   * @param rfgrEn 냉장고 유무 (Y/N)
   * @param mwovenEn 전자레인지 유무 (Y/N)
   * @param chlhtrEn 냉난방기 유무 (Y/N)
   * @param acEn 에어컨 유무 (Y/N)
   * @param fanEn 선풍기 유무 (Y/N)
   * @param htrEn 히터 유무 (Y/N)
   * @param acnrEn 공기청정기 유무 (Y/N)
   * @param dspdprEn 일회용 기저귀 패드 유무 (Y/N)
   * @param tsEn 각티슈 유무 (Y/N)
   * @param ptlEn 페이퍼타월 유무 (Y/N)
   * @param safiEn 유아용 살균소독제 유무 (Y/N)
   * @param lsEn 물비누 유무 (Y/N)
   * @param chwpEn 냉온정수기 유무 (Y/N)
   * @param infntBedEn 유아침대 유무 (Y/N)
   * @param nrsstlEn 수유용 발받침대 유무 (Y/N)
   * @param nrsplwEn 수유쿠션 유무 (Y/N)
   * @param nrslgtEn 수유등 유무 (Y/N)
   * @param bmbEn 유아모빌 유무 (Y/N)
   * @param mwovenosEn 렌지받침대 유무 (Y/N)
   * @param portEn 포트 유무 (Y/N)
   * @param drtbEn 화장대 유무 (Y/N)
   * @param sofaCnt 소파 수 (숫자 또는 문자열)
   * @param infntBedCnt 유아침대 수 (숫자 또는 문자열)
   * @param stnFlr 위치한 층 (예: "B1")
   * @param exitNo 출구번호 (예: "12")
   * @param utztnHr 이용시간 (예: "영업시간내")
   * @param operInstTelno 운영기관 전화번호 (예: "0261101301")
   * @param gateInoutSe 게이트 내외 구분 (예: "외부")
   * @param dtlPstn 상세위치 (예: "B1 고객안전실 인접")
   * @param fcar 면적 (FCAR)
   * @param grndUdgdSe 지상/지하 구분 (예: "지하")
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record NursingRoomInfo(
      @JsonProperty("fcltNm") String fcltNm,
      @JsonProperty("stnCd") String stnCd,
      @JsonProperty("stnNm") String stnNm,
      @JsonProperty("lineNm") String lineNm,
      @JsonProperty("stnNo") String stnNo,
      @JsonProperty("crtrYmd") String crtrYmd,
      @JsonProperty("fcltSeNm") String fcltSeNm,
      @JsonProperty("cusarThrghSeNm") String cusarThrghSeNm,
      @JsonProperty("nrsrmUtztnMth") String nrsrmUtztnMth,
      @JsonProperty("stllAcsYn") String stllAcsYn,
      @JsonProperty("doorItphnEn") String doorItphnEn,
      @JsonProperty("itphnEn") String itphnEn,
      @JsonProperty("nrspcLockEn") String nrspcLockEn,
      @JsonProperty("vstcdEn") String vstcdEn,
      @JsonProperty("hnstzYn") String hnstzYn,
      @JsonProperty("dprSwchbrdCnt") String dprSwchbrdCnt,
      @JsonProperty("dprBoxEn") String dprBoxEn,
      @JsonProperty("nrspttEn") String nrspttEn,
      @JsonProperty("spsofaEn") String spsofaEn,
      @JsonProperty("mpsofaEn") String mpsofaEn,
      @JsonProperty("tableEn") String tableEn,
      @JsonProperty("wshstndEn") String wshstndEn,
      @JsonProperty("trmmtEn") String trmmtEn,
      @JsonProperty("hgmtEn") String hgmtEn,
      @JsonProperty("wthtEn") String wthtEn,
      @JsonProperty("rfgrEn") String rfgrEn,
      @JsonProperty("mwovenEn") String mwovenEn,
      @JsonProperty("chlhtrEn") String chlhtrEn,
      @JsonProperty("acEn") String acEn,
      @JsonProperty("fanEn") String fanEn,
      @JsonProperty("htrEn") String htrEn,
      @JsonProperty("acnrEn") String acnrEn,
      @JsonProperty("dspdprEn") String dspdprEn,
      @JsonProperty("tsEn") String tsEn,
      @JsonProperty("ptlEn") String ptlEn,
      @JsonProperty("safiEn") String safiEn,
      @JsonProperty("lsEn") String lsEn,
      @JsonProperty("chwpEn") String chwpEn,
      @JsonProperty("infntBedEn") String infntBedEn,
      @JsonProperty("nrsstlEn") String nrsstlEn,
      @JsonProperty("nrsplwEn") String nrsplwEn,
      @JsonProperty("nrslgtEn") String nrslgtEn,
      @JsonProperty("bmbEn") String bmbEn,
      @JsonProperty("mwovenosEn") String mwovenosEn,
      @JsonProperty("portEn") String portEn,
      @JsonProperty("drtbEn") String drtbEn,
      @JsonProperty("sofaCnt") String sofaCnt,
      @JsonProperty("infntBedCnt") String infntBedCnt,
      @JsonProperty("stnFlr") String stnFlr,
      @JsonProperty("exitNo") String exitNo,
      @JsonProperty("utztnHr") String utztnHr,
      @JsonProperty("operInstTelno") String operInstTelno,
      @JsonProperty("gateInoutSe") String gateInoutSe,
      @JsonProperty("dtlPstn") String dtlPstn,
      @JsonProperty("FCAR") String fcar,
      @JsonProperty("grndUdgdSe") String grndUdgdSe
  ) {}
}