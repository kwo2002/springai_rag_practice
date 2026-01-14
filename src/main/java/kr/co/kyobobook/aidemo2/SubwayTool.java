package kr.co.kyobobook.aidemo2;

import kr.co.kyobobook.aidemo2.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.*;

import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class SubwayTool {
  private static final Logger logger = LoggerFactory.getLogger(SubwayTool.class);

    // RestClient 설정 시 baseUrl을 넣었다고 가정하므로 path만 관리
    private static final String ELEVATOR_API_PATH = "/getFcElvtr";
    private static final String BOOKSTORE_API_PATH = "/getFcBooksale";
    private static final String NURSINGROOM_API_PATH = "/getFcNrsrm";
    private static final String PARKINGLOT_API_PATH = "/getFcPklt";
    private static final String CULTUREFACILITY_API_PATH = "/getFcCultr";
    private static final String ATMINFO_API_PATH = "/getFcAtm";
    private static final String CIVILCOMPLAINTMACHINE_API_PATH = "/getFcAtdspnr";
    private static final String BICYCLESTORAGEINFO_API_PATH = "/getFcBcycl";
    private static final String LOSTANDFOUNDINFO_API_PATH = "/getFcLsatc";
    private static final String TICKETMACHINEINFO_API_PATH = "/getFcTkatm";
    private static final String RESTROOMINFO_API_PATH = "/getFcRstrm";
    private static final String CUSTOMERSAFETYROOMINFO_API_PATH = "/getFcCstct";
    private static final String TLUGGAGEINFO_API_PATH = "/getFcParcelLckr";
    private static final String COINLOCKERINFO_API_PATH = "/getFcLckr";

    private final RestClient restClient;

    @Value("${subway.api.key}")
    private String serviceKey;

    public SubwayTool() {
        String BASE_URL = "https://apis.data.go.kr/B553766/facility";
        this.restClient = RestClient.builder()
            .baseUrl(BASE_URL)
            .defaultHeader("Accept", "application/json")
            .defaultHeader("User-Agent", "SubwayInfo/1.0 (kwo2002@gmail.com)")
            .build();
    }

    /**
     * [Tool] 엘리베이터 정보 조회
     */
    @Tool(description = """
            서울 지하철 특정 역의 엘리베이터 상세 정보(상세 위치, 운행 층수, 현재 가동 상태, 고장 여부 등)를 조회합니다. 
            입력값 stationName은 '동대문', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
            """)
    public String getElevatorInfo(String stationName) {
        return fetchAndFormat(
                stationName,
                ELEVATOR_API_PATH,
                ElevatorResponse.class,          // 1. 응답 래퍼 클래스
                ElevatorResponse::response,      // 2. 래퍼에서 Response<T> 추출 함수
                this::formatElevatorInfo         // 3. 개별 아이템 포맷팅 함수
        );
    }

    /**
     * [Tool] 도서판매대 정보 조회
     */
    @Tool(description = """
            서울 지하철 특정 역의 도서판매대 상세 정보(위치, 이용 가능 시간, 운영 기관 연락처 등)를 조회합니다.
            입력값 stationName은 '동대문', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
            """)
    public String getBookStoreInfo(String stationName) {
        return fetchAndFormat(
                stationName,
                BOOKSTORE_API_PATH,
                BookStoreResponse.class,         // 1. 응답 래퍼 클래스
                BookStoreResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
                this::formatBookStoreInfo        // 3. 개별 아이템 포맷팅 함수
        );
    }

  /**
   * [Tool] 도서판매대 정보 조회
   */
  @Tool(description = """
  서울 지하철 특정 역의 수유실 상세 정보(상세 위치, 유모차 접근/게이트 내외 구분, 기저귀 교환대/전자레인지 등 내부 시설 유무)를 조회합니다.
  입력값 stationName은 '동대문', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getNursingRoomInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        NURSINGROOM_API_PATH,
        NursingRoomResponse.class,         // 1. 응답 래퍼 클래스
        NursingRoomResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatNursingRoomInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }


  @Tool(description = """
  서울 지하철역 인근 환승주차장의 상세 정보(위치, 주차 면수, 운영 시간, 기본/추가 주차 요금, 월 정기권 가격 등)를 조회합니다.
  '주차장', '주차비', '차 댈 곳' 등의 질문에 적합합니다.
  입력값 stationName은 '동대문', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getParkingLotInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        PARKINGLOT_API_PATH,
        ParkingLotResponse.class,         // 1. 응답 래퍼 클래스
        ParkingLotResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatParkingLotInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내의 문화시설(공연장, 전시장, 회의실 등) 상세 정보(위치, 대관료, 보유 장비, 이용 시간)를 조회합니다.
  '역 안에서 공연할 곳', '전시 공간', '행사 대관' 등의 질문에 적합합니다.
  입력값 stationName은 '성수', '동대문'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getCulturefacilityInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        CULTUREFACILITY_API_PATH,
        CultureFacilityResponse.class,         // 1. 응답 래퍼 클래스
        CultureFacilityResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatCulturalFacilityInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내의 ATM(현금자동입출금기) 상세 정보(위치, 운영 은행/기관명, 이용 가능 시간 등)를 조회합니다.
  '현금 인출', '돈 뽑을 곳', 'OO은행 ATM 위치' 등의 질문에 적합합니다.
  입력값 stationName은 '서울', '용산'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getATMInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        ATMINFO_API_PATH,
        ATMInfoResponse.class,         // 1. 응답 래퍼 클래스
        ATMInfoResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatATMInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 무인민원발급기의 위치, 운영 시간, 주요 서류(등기부등본, 가족관계증명서 등) 발급 가능 여부를 조회합니다.
  '등본 뽑을 곳', '가족관계증명서 발급기', '무인 발급기 위치' 등의 질문에 적합합니다.
  입력값 stationName은 '종각', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getCivilComplaintMachineInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        CIVILCOMPLAINTMACHINE_API_PATH,
        CivilComplaintMachineResponse.class,         // 1. 응답 래퍼 클래스
        CivilComplaintMachineResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatCivilComplaintMachineInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 인근 자전거 보관함(보관소)의 위치, 보관 가능 대수, 근접 출입구 정보를 조회합니다.
  '자전거 댈 곳', '따릉이 대여소 위치', '자전거 주차장' 등의 질문에 적합합니다.
  입력값 stationName은 '종로3가', '시청'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getBicycleStorageInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        BICYCLESTORAGEINFO_API_PATH,
        BicycleStorageResponse.class,         // 1. 응답 래퍼 클래스
        BicycleStorageResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatBicycleStorageInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 유실물보관소(분실물센터)의 전화번호, 운영 시간, 상세 위치 정보를 조회합니다.
  '지하철에 가방 두고 내렸어', '분실물 센터 전화번호', '유실물 보관소 위치' 등의 긴급한 질문에 적합합니다.
  입력값 stationName은 '시청', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getLostAndFoundInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        LOSTANDFOUNDINFO_API_PATH,
        LostAndFoundResponse.class,         // 1. 응답 래퍼 클래스
        LostAndFoundResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatLostAndFoundInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 승차권 자동발매기 및 교통카드 충전기의 위치, 기계 유형(발매/충전 겸용 여부), 설치 수량 정보를 조회합니다.
  '교통카드 충전할 곳', '현금 충전', '일회용 승차권 발매기 위치' 등의 질문에 적합합니다.
  입력값 stationName은 '청량리', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getTicketMachineInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        TICKETMACHINEINFO_API_PATH,
        TicketMachineResponse.class,         // 1. 응답 래퍼 클래스
        TicketMachineResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatTicketMachineInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 화장실의 위치(층수, 게이트 내/외 구분), 상세 위치, 휠체어 접근 가능 여부를 조회합니다.
  '화장실 어디야', '개찰구 밖 화장실', '장애인 화장실 위치' 등의 질문에 적합합니다.
  입력값 stationName은 '동묘앞', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getRestroomInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        RESTROOMINFO_API_PATH,
        RestroomResponse.class,         // 1. 응답 래퍼 클래스
        RestroomResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatRestroomInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 고객안전실(구 역무실, i-Center)의 전화번호, 상세 위치, 운영 시간 정보를 조회합니다.
  '역무실 전화번호', '직원에게 도움 요청', '미아 신고', '비상 상황' 등의 질문에 적합합니다.
  입력값 stationName은 '서울', '청량리'와 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getCustomerSafetyRoomInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        CUSTOMERSAFETYROOMINFO_API_PATH,
        CustomerSafetyRoomResponse.class,         // 1. 응답 래퍼 클래스
        CustomerSafetyRoomResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatCustomerSafetyRoomInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 '또타러기지'(T-Luggage, 유인 짐 보관소 및 배송 서비스)의 위치, 이용 요금(크기별 가격), 운영 기관 연락처를 조회합니다.
  '큰 캐리어 보관할 곳', '짐 배송 서비스', '유인 보관소 가격' 등의 질문에 적합합니다. (일반 코인 락커와 다름)
  입력값 stationName은 '서울', '홍대입구'와 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getTLuggageInfoInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        TLUGGAGEINFO_API_PATH,
        TLuggageResponse.class,         // 1. 응답 래퍼 클래스
        TLuggageResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatTLuggageInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  @Tool(description = """
  서울 지하철역 내 물품보관함(T-Locker)의 **실시간 빈 자리 현황**(소형/중형/대형 잔여 개수), 상세 위치, 이용 요금 및 운영 시간 정보를 조회합니다.
  '물품보관함 빈 자리 있어?', '사물함 위치', '보관함 요금 얼마야' 등의 질문에 적합합니다.
  입력값 stationName은 '청량리', '서울'과 같이 '역' 글자를 제외한 정확한 한글 역명을 권장합니다.
  """)
  public String getCoinLockerInfo(String stationName) {
    return fetchAndFormat(
        stationName,
        COINLOCKERINFO_API_PATH,
        CoinLockerResponse.class,         // 1. 응답 래퍼 클래스
        CoinLockerResponse::response,     // 2. 래퍼에서 Response<T> 추출 함수
        this::formatCoinLockerInfo        // 3. 개별 아이템 포맷팅 함수
    );
  }

  // =================================================================================
    // Core Logic (Template Method)
    // =================================================================================

    /**
     * 공통 API 호출 및 데이터 가공 메서드 (제네릭)
     *
     * @param stationName       역 이름
     * @param apiPath           API 경로
     * @param wrapperClass      API 응답 래퍼 클래스 타입 (W)
     * @param responseExtractor 래퍼(W)에서 Response<T>를 꺼내는 함수
     * @param itemFormatter     개별 아이템(T)을 String으로 변환하는 함수
     * @param <W>               Wrapper Type (예: ElevatorResponse)
     * @param <T>               Item Type (예: ElevatorInfo)
     * @return LLM용 결과 문자열
     */
    private <W, T> String fetchAndFormat(
            String stationName,
            String apiPath,
            Class<W> wrapperClass,
            Function<W, Response<T>> responseExtractor,
            Function<T, String> itemFormatter
    ) {
        String refinedStationName = normalizeStationName(stationName);

        try {
            // 1. API 호출
            // (UriComponentsBuilder 등을 쓰면 더 깔끔하지만, 기존 스타일 유지하며 중복 제거)
            W wrapper = restClient.get()
                .uri(apiPath + "?serviceKey={serviceKey}&dataType=json&stnNm={stationName}&numOfRows={numOfRows}", serviceKey, refinedStationName, 100)
                    .retrieve()
                    .body(wrapperClass);

            // 2. 기본 응답 검증
            if (wrapper == null) {
                return "API 호출 중 오류가 발생했습니다. (응답 없음)";
            }

            Response<T> response = responseExtractor.apply(wrapper);
            if (response == null || response.header() == null) {
                return "API 응답 형식이 올바르지 않습니다.";
            }

            // 3. 결과 코드 검증
            String resultCode = String.valueOf(response.header().resultCode());
            if (!"00".equals(resultCode) && !"0".equals(resultCode)) {
                return "오류 발생: " + response.header().resultMsg();
            }

            // 4. 데이터(Body/Items) 존재 여부 확인
            Body<T> body = response.body();
            if (body == null || body.items() == null || CollectionUtils.isEmpty(body.items().itemList())) {
                return refinedStationName + "역에는 조회된 정보가 없습니다.";
            }

            // 5. 결과 포맷팅 (Stream 처리)
            return body.items().itemList().stream()
                    .map(itemFormatter)
                    .collect(Collectors.joining("\n-------------------\n"));

        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                return "🚨 API 인증 실패 (401): 서비스 키를 확인해주세요.";
            }
            return "🚨 클라이언트 요청 오류 (" + e.getStatusCode() + "): " + e.getMessage();

        } catch (HttpServerErrorException e) {
            return "🚨 서울교통공사 서버 오류 (500): 잠시 후 다시 시도해주세요.";

        } catch (ResourceAccessException e) {
            return "🚨 네트워크 연결 오류: 서버에 접속할 수 없습니다.";

        } catch (RestClientException e) {
            return "🚨 데이터 처리 오류: 응답 형식이 올바르지 않습니다. (API 서버가 점검 중일 수 있습니다)";

        } catch (Exception e) {
            return "🚨 알 수 없는 시스템 오류 발생: " + e.getMessage();
        }
    }

    // =================================================================================
    // Helper Methods (Formatter & Utils)
    // =================================================================================

    private String normalizeStationName(String stationName) {
        return stationName.endsWith("역")
                ? stationName.substring(0, stationName.length() - 1)
                : stationName;
    }

    private String formatElevatorInfo(ElevatorResponse.ElevatorInfo e) {
        return String.format("""
                        [시설명: %s]
                        - 위치: %s
                        - 운행구간: %s(%s) ~ %s(%s)
                        - 상태: %s
                        """,
                e.facilityName(),
                e.detailPosition(),
                e.startFloor(), e.startFloorType(),
                e.endFloor(), e.endFloorType(),
                e.operatingStatus()
        );
    }

    private String formatBookStoreInfo(BookStoreResponse.BookstoreInfo e) {
        return String.format("""
                        [시설명: %s]
                        - 역명: %s %s (%s)
                        - 위치: %s (%s층, %s)
                        - 운영시간: %s
                        - 연락처: %s
                        """,
                e.fcltNm(),
                e.lineNm(),
                e.stnNm(),
                e.stnCd(),
                e.dtlPstn(),
                e.stnFlr(),
                e.grndUdgdSe(),
                e.utztnPsbltyHr(),
                e.operInstTelno()
        );
    }

  private String formatNursingRoomInfo(NursingRoomResponse.NursingRoomInfo e) {
    return String.format("""
                    [시설명: %s (%s)]
                    - 역명: %s %s (%s)
                    - 위치: %s (%s층, %s)
                    - 접근성: 게이트 %s / 유모차 %s
                    - 운영시간: %s
                    - 이용방식: %s
                    - 주요시설: 기저귀교환대(%s), 전자레인지(%s), 세면대(%s), 정수기(%s), 공기청정기(%s)
                    - 연락처: %s
                    """,
        e.fcltNm(), e.fcltSeNm(),       // 예: 수유실 (가족수유실)
        e.lineNm(), e.stnNm(), e.stnCd(),
        e.dtlPstn(), e.stnFlr(), e.grndUdgdSe(),
        e.gateInoutSe(), e.stllAcsYn(), // 예: 외부 / Y
        e.utztnHr(),                    // 예: 영업시간내
        e.nrsrmUtztnMth(),              // 예: 1인가족 단독사용
        e.dprSwchbrdCnt(),              // 예: 1 (개수)
        e.mwovenEn(),                   // 예: Y (전자레인지)
        e.wshstndEn(),                  // 예: Y (세면대)
        e.chwpEn(),                     // 예: N (냉온정수기)
        e.acnrEn(),                     // 예: Y (공기청정기)
        e.operInstTelno()
    );
  }

  private String formatParkingLotInfo(ParkingLotResponse.ParkingLotInfo e) {
    // 주소 결정 (도로명 우선, 없으면 지번)
    String address = (e.roadAddress() != null && !e.roadAddress().isBlank())
        ? e.roadAddress() : e.lotNumberAddress();

    // 운영시간 포맷팅 (24시간인 경우 00:00~00:00 등으로 올 수 있음 -> 그대로 표기하되 라벨링)
    String operationTime = String.format("""
            (평일) %s ~ %s
              (토요일) %s ~ %s
              (공휴일) %s ~ %s""",
        e.weekdayStartTime(), e.weekdayEndTime(),
        e.satStartTime(), e.satEndTime(),
        e.holidayStartTime(), e.holidayEndTime());

    // 요금 정보 조립 (0원이면 표시 안 함 등 유연하게)
    StringBuilder feeBuilder = new StringBuilder();
    feeBuilder.append(String.format("기본: %d분 %d원", e.basicTimeMinutes(), e.basicFee()));

    if (e.additionalTimeMinutes() != null && e.additionalTimeMinutes() > 0) {
      feeBuilder.append(String.format(", 추가: %d분당 %d원", e.additionalTimeMinutes(), e.additionalFee()));
    }
    if (e.dailyPassFee() != null && e.dailyPassFee() > 0) {
      feeBuilder.append(String.format("\n              일주차: %d원", e.dailyPassFee()));
    }
    if (e.monthlyPassFee() != null && e.monthlyPassFee() > 0) {
      feeBuilder.append(String.format("\n              월정기권: %d원", e.monthlyPassFee()));
    }

    return String.format("""
            [시설명: %s (%s)]
            - 위치: %s %s (%s번 출구 인근)
            - 주소: %s
            - 규모: %d면 (%s)
            - 운영시간:
              %s
            - 요금정보(%s):
              %s
            - 결제방법: %s
            - 문의: %s (%s)
            """,
        e.parkingName(), e.parkingType(),     // 구파발역 (노외)
        e.lineName(), e.stationName(), e.nearEntranceNo(), // 3호선 구파발 (1번 출구 인근)
        address,
        e.capacity(), e.parkingSection(),     // 399면 (공영)
        operationTime.trim(),
        e.feeType(),                          // 유료
        feeBuilder.toString(),
        e.paymentMethod() != null ? e.paymentMethod() : "현장 확인 필요",
        e.operatorTelNo(), e.operatorName()
    );
  }

  private String formatCulturalFacilityInfo(CultureFacilityResponse.CulturalFacilityInfo e) {
    // 비용 정보 처리 (null이면 문의 필요)
    String fee = (e.usageFee() != null && !e.usageFee().isBlank())
        ? e.usageFee() : "문의 필요 (또는 무료)";

    // 장비 정보 처리
    String equipment = (e.equipment() != null && !e.equipment().isBlank())
        ? e.equipment() : "정보 없음";

    return String.format("""
            [시설명: %s]
            - 역명: %s %s
            - 위치: %s %s층 (%s / %s번 출구 인근)
            - 운영시간: %s
            - 이용비용: %s
            - 보유장비: %s
            - 문의전화: %s
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.groundUndergroundType(), e.floor(), // 예: 지상 2층
        e.detailPosition(), e.nearEntranceNo(), // 예: 3번 출구 옆 / 3번 출구 인근
        e.usageHours(),
        fee,
        equipment,
        e.operatorTelNo()
    );
  }

  private String formatATMInfo(ATMInfoResponse.ATMInfo e) {
    // 운영사/은행 정보가 없는 경우 대비
    String bankName = (e.financialInstitutionName() != null && !e.financialInstitutionName().isBlank())
        ? e.financialInstitutionName() : "정보 없음";

    return String.format("""
            [시설명: %s (%s)]
            - 위치: %s %s층 (%s)
            - 운영사/은행: %s
            - 이용시간: %s
            - 장애신고: %s
            """,
        e.facilityName(), e.stationName(),  // 예: ATM (서울역)
        e.groundUndergroundType(), e.floor(), // 예: 지하 B1층
        e.detailPosition(),                 // 예: 4호선 연결통로
        bankName,                           // 예: 효성티앤에스
        e.usageHours(),                     // 예: 05:00~24:00
        e.operatorTelNo()                   // 예: 0809202220
    );
  }

  private String formatCivilComplaintMachineInfo(CivilComplaintMachineResponse.CivilComplaintMachineInfo e) {
    // 편의기능 요약 문자열 생성
    StringBuilder accessibility = new StringBuilder();
    if ("가능".equals(e.wheelchairAccessible()) || "제공".equals(e.wheelchairAccessible())) accessibility.append("휠체어조작, ");
    if ("제공".equals(e.voiceGuidance())) accessibility.append("음성안내, ");
    if ("부착".equals(e.brailleLabel())) accessibility.append("점자라벨, ");
    if ("제공".equals(e.screenZoom())) accessibility.append("화면확대, ");

    String accessInfo = accessibility.length() > 0
        ? accessibility.substring(0, accessibility.length() - 2) // 마지막 쉼표 제거
        : "정보 없음";

    return String.format("""
            [시설명: %s]
            - 역명: %s %s
            - 위치: %s %s층 (%s)
            - 운영시간: %s (%s)
              (평일) %s ~ %s / (주말·공휴일) %s ~ %s
            - 발급지원여부:
              등기부등본: %s
              가족관계: %s
            - 편의기능: %s
            - 문의처: %s (%s)
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.groundUndergroundType(), e.floor(), e.detailPosition(), // 예: 지하 B1층 (대합실)
        e.operationNote(), e.usageFee(),      // 예: 연중무휴 (증명서별 상이)
        e.weekdayStartTime(), e.weekdayEndTime(),
        e.holidayStartTime(), e.holidayEndTime(),
        e.registryIssueStatus(),       // 예: 미발급
        e.familyRelationIssueStatus(), // 예: 미발급
        accessInfo,                    // 예: 휠체어조작, 음성안내
        e.managementAgency(), e.operatorTelNo() // 예: 종로구청 (02...)
    );
  }

  private String formatBicycleStorageInfo(BicycleStorageResponse.BicycleStorageInfo e) {
    // 상세 위치 정제 (연속된 쉼표 제거 등)
    String cleanPosition = e.detailPosition() != null
        ? e.detailPosition().replace(",,", ", ").replaceAll(" +", " ").trim()
        : "상세 위치 정보 없음";

    return String.format("""
            [시설명: %s]
            - 역명: %s %s
            - 위치: %s번 출구 인근 (%s)
            - 보관규모: %s대
            - 관리기관: %s
            - 문의전화: %s
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.nearEntranceNo(),
        cleanPosition,
        e.capacity(),
        e.operatorName(),
        e.operatorTelNo() != null ? e.operatorTelNo() : "정보 없음"
    );
  }

  private String formatLostAndFoundInfo(LostAndFoundResponse.LostAndFoundInfo e) {
    return String.format("""
            [시설명: %s]
            - 역명: %s %s
            - 문의전화: %s
            - 운영시간: %s
            - 위치: %s번 출구 인근 (%s %s층)
            - 상세위치: %s
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.operatorTelNo() != null ? e.operatorTelNo() : "전화번호 정보 없음", // 가장 중요
        e.usageHours(),
        e.nearEntranceNo(),
        e.groundUndergroundType(), e.floor(),
        e.detailPosition()
    );
  }

  private String formatTicketMachineInfo(TicketMachineResponse.TicketMachineInfo e) {
    return String.format("""
            [시설: 승차권발매기 (%s)]
            - 유형: %s
            - 위치: %s번 출구 인근 (%s %s층)
            - 상세위치: %s
            - 설치수량: %s대
            """,
        e.stationName(),          // 예: 청량리
        e.machineType(),          // 예: 발매/충전 겸용 (가장 중요)
        e.nearEntranceNo(),       // 예: 6
        e.groundUndergroundType(), e.floor(), // 예: 지하 B2
        e.detailPosition(),       // 예: (B1) 6번 출입구 개집표기 방향
        e.quantity()              // 예: 1
    );
  }

  private String formatRestroomInfo(RestroomResponse.RestroomInfo e) {
    // 1. 게이트 내/외 정보 처리
    String gateInfo = (e.gateInOut() != null && !e.gateInOut().isBlank())
        ? String.format("게이트 %s부", e.gateInOut())
        : "게이트 내/외 정보 없음";

    // 2. 휠체어 접근성 처리
    String wheelchair = "Y".equalsIgnoreCase(e.wheelchairAccessible()) ? "가능" : "불가능/정보없음";

    // 3. 상세 위치가 null일 경우 시설명 등으로 대체 시도
    String position = (e.detailPosition() != null && !e.detailPosition().isBlank())
        ? e.detailPosition()
        : "상세 위치 미기재 (시설명 참조)";

    return String.format("""
            [시설명: %s]
            - 역명: %s %s
            - 위치: %s층 (%s)
            - 상세위치: %s
            - 접근성: 휠체어 %s
            - 구분: %s
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.floor(), gateInfo,        // 예: 1층 (게이트 외부)
        position,                   // 예: 3번 출구 옆
        wheelchair,                 // 예: 가능
        e.restroomType() != null ? e.restroomType() : "일반"
    );
  }

  private String formatCustomerSafetyRoomInfo(CustomerSafetyRoomResponse.CustomerSafetyRoomInfo e) {
    // 근접 출입구 정보가 유효한지 확인 ('-' 또는 null 제외)
    String entranceInfo = (e.nearEntranceNo() != null && !"-".equals(e.nearEntranceNo()) && !e.nearEntranceNo().isBlank())
        ? String.format("%s번 출구 인근 ", e.nearEntranceNo())
        : "";

    return String.format("""
            [시설명: %s (역무실)]
            - 역명: %s %s
            - 긴급연락처: %s
            - 운영시간: %s
            - 위치: %s%s층 (%s)
            - 상세위치: %s
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.operatorTelNo() != null ? e.operatorTelNo() : "정보 없음",
        e.usageHours(),
        entranceInfo, e.floor(), e.groundUndergroundType(), // 예: 1번 출구 인근 B1층 (지하)
        e.detailPosition()
    );
  }

  private String formatTLuggageInfo(TLuggageResponse.TLuggageInfo e) {
    // 요금 정보가 길기 때문에 가독성을 위해 줄바꿈 처리 고려
    String feeInfo = (e.usageFee() != null)
        ? e.usageFee().replace("/", "\n              ") // 슬래시를 줄바꿈으로 변환해 가독성 확보
        : "요금 정보 없음";

    return String.format("""
            [시설명: 또타러기지 (유인 짐 보관/배송)]
            - 역명: %s %s
            - 위치: %s %s층 (%s)
            - 상세위치: %s
            - 이용요금: 
              %s
            - 운영기관: %s (%s)
            """,
        e.lineName(), e.stationName(),
        e.groundUndergroundType(), e.floor(), // 예: 지하 1층
        e.stationName(),                      // (참고용 역명 반복)
        e.detailPosition(),                   // 예: 1번 출구 방향
        feeInfo,                              // 파싱된 요금 정보
        e.operatorName(), e.operatorTelNo()
    );
  }

  private String formatCoinLockerInfo(CoinLockerResponse.CoinLockerInfo e) {
    // Format availability string
    String availability = String.format("소형: %d개, 중형: %d개, 대형: %d개 (총 %d개 중)",
        e.availableSmall(), e.availableMedium(), e.availableLarge(), e.totalCount());

    // Clean up fee text (handle escaped newlines if necessary, though raw string usually works)
    String cleanFee = e.feeExplanation() != null ? e.feeExplanation().replace("\r\n", "\n").trim() : "요금 정보 없음";

    return String.format("""
            [시설명: 물품보관함 (%s)]
            - 위치: %s %s (%s)
            - 현재 사용 가능: %s
            - 운영시간: %s ~ %s
            - 이용요금:
            %s
            - 결제수단: %s
            - 고객센터: %s
            """,
        e.facilityName(),
        e.lineName(), e.stationName(),
        e.detailPosition(), // e.g., "4번 출입구 계단 밑"
        availability,       // e.g., "소형: 12개, 중형: 2개..."
        formatTime(e.operationStart()), formatTime(e.operationEnd()), // Helper to format 050000 -> 05:00
        cleanFee,
        e.paymentMethods(),
        e.customerServiceTel()
    );
  }

  // Helper method for time string (050000 -> 05:00)
  private String formatTime(String timeStr) {
    if (timeStr == null || timeStr.length() < 4) return timeStr;
    return timeStr.substring(0, 2) + ":" + timeStr.substring(2, 4);
  }

  public static void main(String[] args) {
    SubwayTool subwayService = new SubwayTool();
    System.out.println(subwayService.getElevatorInfo("종로3가"));
  }
}