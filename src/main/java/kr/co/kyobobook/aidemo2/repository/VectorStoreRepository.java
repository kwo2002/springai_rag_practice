package kr.co.kyobobook.aidemo2.repository;

import kr.co.kyobobook.aidemo2.model.VectorItem;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class VectorStoreRepository {

    private final JdbcTemplate postgresJdbcTemplate;

    /**
     * 아직 sparse_vector가 NULL인 데이터를 배치 사이즈만큼 조회
     */
    public List<VectorItem> findItemsToMigrate(int limit) {
        String sql = "SELECT id, content FROM vector_store WHERE sparse_vector IS NULL LIMIT ?";
        
        return postgresJdbcTemplate.query(sql, (rs, rowNum) -> new VectorItem(
                rs.getString("id"),
                rs.getString("content"),
                null // 아직 벡터 없음
        ), limit);
    }

    /**
     * 처리된 데이터를 일괄 업데이트 (Batch Update)
     * 성능을 위해 하나씩 UPDATE 하지 않고 묶어서 처리합니다.
     */
    public void batchUpdateSparseVectors(List<VectorItem> items) {
        String sql = "UPDATE vector_store SET sparse_vector = CAST(? AS sparsevec) WHERE id = CAST(? AS uuid)";

        postgresJdbcTemplate.batchUpdate(sql, items, items.size(), (ps, item) -> {
            // 1. 첫 번째 파라미터: 변환된 문자열 ("{index:val}/dim")
            ps.setString(1, item.getSparseVectorStr());
            // 2. 두 번째 파라미터: ID
            ps.setString(2, item.getId());
        });
    }
}