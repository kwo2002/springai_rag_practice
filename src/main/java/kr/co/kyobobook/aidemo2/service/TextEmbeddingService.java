package kr.co.kyobobook.aidemo2.service;

import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.ko.KoreanAnalyzer;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Service
public class TextEmbeddingService {

    // 벡터 차원 크기 (pgvector sparsevec 컬럼 정의와 맞춰야 함, 예: 10000)
    private static final int VECTOR_DIM = 30000;
    
    // Nori Analyzer (Thread-safe 여부 확인 필요, 일반적인 사용에서는 인스턴스 재사용 가능)
    private final KoreanAnalyzer analyzer = new KoreanAnalyzer();

    /**
     * 텍스트를 입력받아 pgvector의 sparsevec 포맷 문자열로 변환
     * 예: "아버지 가방" -> "{123:1.0, 456:1.0}/10000"
     */
    public String convertToSparseVector(String text) {
        if (text == null || text.isBlank()) {
            return String.format("{}/%d", VECTOR_DIM);
        }

        // 1. 형태소 분석 (토큰 추출)
        List<String> tokens = analyzeText(text);

        // 2. 토큰을 인덱스로 변환 및 가중치(TF) 계산
        // TreeMap을 사용하여 Key(인덱스) 기준 오름차순 정렬 자동화
        Map<Integer, Float> vectorMap = new TreeMap<>();

        for (String token : tokens) {
            // 해시 함수로 문자열을 0 ~ VECTOR_DIM-1 사이의 정수로 변환
            // hashCode는 음수가 나올 수 있으므로 Math.abs 사용
            int index = Math.abs(token.hashCode()) % VECTOR_DIM;
            
            // 기존 값에 +1.0 (단어 빈도수 증가)
            vectorMap.put(index, vectorMap.getOrDefault(index, 0.0f) + 1.0f);
        }

        // 3. pgvector 포맷으로 변환
        return formatToPgVector(vectorMap);
    }

    /**
     * Nori Analyzer를 사용하여 텍스트에서 형태소 추출
     */
    private List<String> analyzeText(String text) {
        List<String> tokens = new ArrayList<>();
        
        // TokenStream은 Closeable이므로 try-with-resources 사용 권장
        try (TokenStream tokenStream = analyzer.tokenStream("content", new StringReader(text))) {
            // 토큰의 텍스트 속성에 접근하기 위한 Attribute
            CharTermAttribute attr = tokenStream.addAttribute(CharTermAttribute.class);

            tokenStream.reset(); // 스트림 리셋 필수
            
            while (tokenStream.incrementToken()) {
                // 필요하다면 여기서 품사(POS) 확인 로직 추가 가능
                tokens.add(attr.toString());
            }
            
            tokenStream.end(); // 스트림 종료 처리
        } catch (IOException e) {
            // 메모리 내 연산(StringReader)이므로 실제 IO 에러 확률은 낮음
            throw new RuntimeException("형태소 분석 중 오류 발생", e);
        }
        
        return tokens;
    }

    /**
     * Map 데이터를 "{idx:val, idx:val}/dim" 문자열로 변환
     */
    private String formatToPgVector(Map<Integer, Float> vectorMap) {
        if (vectorMap.isEmpty()) {
            return String.format("{}/%d", VECTOR_DIM);
        }

        // "index:value" 형태의 문자열 리스트 생성
        String body = vectorMap.entrySet().stream()
                .map(entry -> entry.getKey() + ":" + entry.getValue())
                .collect(Collectors.joining(","));

        // 최종 포맷 반환
        return String.format("{%s}/%d", body, VECTOR_DIM);
    }
}