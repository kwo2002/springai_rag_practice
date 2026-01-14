package kr.co.kyobobook.aidemo2;

import kr.co.kyobobook.aidemo2.model.RerankRequest;
import kr.co.kyobobook.aidemo2.model.RerankResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "rerankClient", url = "${spring.ai.openai.embedding.base-url}")
public interface RerankClient {

    @PostMapping(value = "/rerank", consumes = "application/json")
    RerankResponse rerank(@RequestBody RerankRequest request);
}