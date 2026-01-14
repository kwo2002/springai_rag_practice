package kr.co.kyobobook.aidemo2.genai;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;

import java.util.List;

public class CustomQuestionAnswerAdvisor implements CallAdvisor {

    private final VectorStore vectorStore;

    public CustomQuestionAnswerAdvisor(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        String userPrompt = chatClientRequest.prompt().getContents();
        List<Document> documents = this.vectorStore.similaritySearch(
            SearchRequest.builder()
                .query(userPrompt)
                .topK(50) // 유사한 문서 상위 5개 추출 [8]
                .similarityThreshold(0.5) // 유사도 임계값 설정 [9]
                .build()
        );


        callAdvisorChain.nextCall(chatClientRequest);

        return null;
    }

    @Override
    public String getName() {
        return "CustomQuestionAnswerAdvisor";
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
