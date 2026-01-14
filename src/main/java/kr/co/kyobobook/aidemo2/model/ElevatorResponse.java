package kr.co.kyobobook.aidemo2.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 지하철 편의시설(엘리베이터) API 응답 구조
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ElevatorResponse(
    // 최상위 루트 키가 없는 경우 이 부분은 제외하고 Body나 Header를 바로 사용해야 할 수 있습니다.
    // 보통 서울시 데이터는 'SearchSTNTimeTableByIDService' 같은 래퍼가 있습니다.
    @JsonProperty("response") Response<ElevatorInfo> response
) {

    /**
     * 편의시설 위치 정보 엘리베이터 조회 데이터
     * * @param facilityNo 시설번호 (fcltNo)
     * @param facilityName 시설명 (fcltNm) - 예: '엘리베이터'
     * @param lineName 호선명 (lineNm)
     * @param stationCode 역코드 (stnCd)
     * @param stationNo 역번호 (stnNo)
     * @param stationName 역명 (stnNm)
     * @param createdDate 기준일자 (crtrYmd) - YYYYMMDD
     * @param serialNo 승강기 일련번호 (elvtrSn)
     * @param managementNo 관리번호 (mngNo)
     * @param nearEntranceNo 근접 출입구 정보 (vcntEntrcNo)
     * @param detailPosition 상세위치 (dtlPstn)
     * @param startFloorType 시작층 지상/지하 구분 (bgngFlrGrndUdgdSe)
     * @param startFloor 시작층 (bgngFlr)
     * @param endFloorType 종료층 지상/지하 구분 (endFlrGrndUdgdSe)
     * @param endFloor 종료층 (endFlr)
     * @param passengerCapacity 정원 (pscpNope) - 스키마상 String, 실제값 Number 가능성 있음 (String 권장)
     * @param weightLimit 중량(KG) (pscpWht) - 스키마상 String
     * @param operatingStatus 가동현황 (oprtngSitu)
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ElevatorInfo(
        @JsonProperty("fcltNo") String facilityNo,
        @JsonProperty("fcltNm") String facilityName,
        @JsonProperty("lineNm") String lineName,
        @JsonProperty("stnCd") String stationCode,
        @JsonProperty("stnNo") String stationNo,
        @JsonProperty("stnNm") String stationName,
        @JsonProperty("crtrYmd") String createdDate,
        @JsonProperty("elvtrSn") String serialNo,
        @JsonProperty("mngNo") String managementNo,
        @JsonProperty("vcntEntrcNo") String nearEntranceNo,
        @JsonProperty("dtlPstn") String detailPosition,
        @JsonProperty("bgngFlrGrndUdgdSe") String startFloorType,
        @JsonProperty("bgngFlr") String startFloor,
        @JsonProperty("endFlrGrndUdgdSe") String endFloorType,
        @JsonProperty("endFlr") String endFloor,
        @JsonProperty("pscpNope") String passengerCapacity,
        @JsonProperty("pscpWht") String weightLimit,
        @JsonProperty("oprtngSitu") String operatingStatus
    ) {}
}