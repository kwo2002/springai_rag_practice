package kr.co.kyobobook.aidemo2;

import kr.co.kyobobook.aidemo2.model.SparseToken;
import kr.co.kyobobook.aidemo2.model.TeiSparseRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@FeignClient(name = "tei-client", url = "${app.ai.embedding.sparse.url}")
public interface TeiClient {

    @PostMapping("/embed_sparse")
    List<List<SparseToken>> getSparseEmbedding(@RequestBody TeiSparseRequest request);
}