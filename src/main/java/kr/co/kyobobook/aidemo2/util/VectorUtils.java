package kr.co.kyobobook.aidemo2.util;

import kr.co.kyobobook.aidemo2.model.SparseToken;

import java.util.Comparator;
import java.util.List;

public class VectorUtils {

    // BERT Base Vocab Size (모델에 따라 다를 수 있으니 확인 필요: 30522 or 32000)
    private static final int SPLADE_DIMENSION = 30522;

    public static String toSparseVecString(List<SparseToken> tokens) {
        if (tokens == null || tokens.isEmpty()) {
            return null;
        }

        // 1. 인덱스 오름차순 정렬 (pgvector 포맷 필수 요건)
        tokens.sort(Comparator.comparing(SparseToken::getIndex));

        // 2. 문자열 빌딩: {1:0.5, 10:0.2}/30522
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < tokens.size(); i++) {
            SparseToken token = tokens.get(i);
            sb.append(token.getIndex()).append(":").append(token.getValue());
            if (i < tokens.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("}/").append(SPLADE_DIMENSION);

        return sb.toString();
    }
}