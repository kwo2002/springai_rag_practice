package kr.co.kyobobook.aidemo2.service;

import kr.co.kyobobook.aidemo2.TeiClient;
import kr.co.kyobobook.aidemo2.model.SparseToken;
import kr.co.kyobobook.aidemo2.model.TeiSparseRequest;
import kr.co.kyobobook.aidemo2.model.VectorItem;
import kr.co.kyobobook.aidemo2.repository.VectorStoreRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SparseMigrationService {

    private final VectorStoreRepository repository;
    private final TeiClient teiClient; // FeignClient

    // 한 번에 처리할 레코드 수 (API 호출 부하 고려)
    private static final int BATCH_SIZE = 50; 
    
    // OpenSearch SPLADE 모델 차원 수 (변경 시 수정 필요)
    private static final int MODEL_DIMENSION = 30522;

    public void migrateAll() {
        log.info("=== Sparse Vector Migration Started ===");
        int totalProcessed = 0;

        while (true) {
            // 1. 대상 데이터 조회
            List<VectorItem> items = repository.findItemsToMigrate(BATCH_SIZE);
            if (items.isEmpty()) {
                break; // 처리할 데이터 없음
            }

            // 2. TEI API 호출 및 변환
            List<VectorItem> itemsToUpdate = new ArrayList<>();

            for (VectorItem item : items) {
                try {
                    String vectorStr = getSparseVectorString(item.getContent());
                    if (vectorStr != null) {
                        item.setSparseVectorStr(vectorStr);
                        itemsToUpdate.add(item);
                    }
                } catch (Exception e) {
                    log.error("Error processing ID {}: {}", item.getId(), e.getMessage());
                    // 실패한 건은 건너뛰고 진행 (나중에 NULL인 것만 다시 시도됨)
                }
            }

            // 3. DB 일괄 업데이트
            if (!itemsToUpdate.isEmpty()) {
                repository.batchUpdateSparseVectors(itemsToUpdate);
                totalProcessed += itemsToUpdate.size();
                log.info("Processed batch: {} items (Total: {})", itemsToUpdate.size(), totalProcessed);
            }
        }

        log.info("=== Migration Completed. Total Updated: {} ===", totalProcessed);
    }

    // TEI 호출 및 포맷팅 로직
    private String getSparseVectorString(String content) {
        if (content == null || content.isBlank()) return null;

        TeiSparseRequest request = TeiSparseRequest.builder()
                .inputs(content)
                .truncate(true)
                .build();

        // API 호출
        List<List<SparseToken>> response = teiClient.getSparseEmbedding(request);

        if (response != null && !response.isEmpty()) {
            return toSparseVecString(response.get(0));
        }
        return null;
    }

    // 포맷 변환 유틸 메서드 ({idx:val}/dim)
    private String toSparseVecString(List<SparseToken> tokens) {
        if (tokens == null || tokens.isEmpty()) return null;

        // 인덱스 정렬 (pgvector 필수)
        tokens.sort((a, b) -> a.getIndex().compareTo(b.getIndex()));

        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < tokens.size(); i++) {
            sb.append(tokens.get(i).getIndex())
              .append(":")
              .append(tokens.get(i).getValue());
            if (i < tokens.size() - 1) sb.append(",");
        }
        sb.append("}/").append(MODEL_DIMENSION);
        
        return sb.toString();
    }
}