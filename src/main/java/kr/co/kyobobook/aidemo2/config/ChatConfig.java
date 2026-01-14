package kr.co.kyobobook.aidemo2.config;

import kr.co.kyobobook.aidemo2.RerankClient;
import kr.co.kyobobook.aidemo2.SubwayTool;
import kr.co.kyobobook.aidemo2.genai.CustomDocumentPostProcessor;
import kr.co.kyobobook.aidemo2.genai.CustomQuestionAnswerAdvisor;
import kr.co.kyobobook.aidemo2.genai.retriever.HybridSearchRetriever;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.retrieval.search.DocumentRetriever;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

@Configuration
public class ChatConfig {
    @Value("classpath:/prompts/system.st")
    private Resource systemResource;

    private final CustomDocumentPostProcessor customDocumentPostProcessor;

    public ChatConfig(CustomDocumentPostProcessor customDocumentPostProcessor) {
        this.customDocumentPostProcessor = customDocumentPostProcessor;
    }

    @Bean
    ChatClient chatClient(ChatClient.Builder chatClientBuilder, VectorStore vectorStore, HybridSearchRetriever hybridSearchRetriever, SubwayTool subwayTool) {

        ChatMemory chatMemory = MessageWindowChatMemory.builder()
            .maxMessages(5)
            .build();

        // 1. 질문 변환기 설정 (질문을 검색하기 좋게 다듬음)
//        QueryTransformer rewriteTransformer = RewriteQueryTransformer.builder()
//            .chatClientBuilder(chatClientBuilder) // 변환에도 AI 모델을 사용함
//            .build();
//
//// 2. 검색기 설정
//        DocumentRetriever retriever = VectorStoreDocumentRetriever.builder()
//            .vectorStore(vectorStore)
//            .similarityThreshold(0.5) // 정확도 높임 (0.7 이상만)
//            .topK(30)                  // 상위 5개만
//            // .filterExpression("category == 'IT'") // 필요 시 메타데이터 필터 추가
//            .build();
//
//// 3. 컨텍스트 주입기 설정
        ContextualQueryAugmenter augmenter = ContextualQueryAugmenter.builder()
            .allowEmptyContext(true) // 검색 결과 없어도 답변 허용 (중요)
            .build();
//
//        // 4. 최종 Advisor 조립
        Advisor retrievalAugmentationAdvisor = RetrievalAugmentationAdvisor.builder()
//            .queryTransformers(rewriteTransformer) // [변환]
            .documentRetriever(hybridSearchRetriever)          // [검색]
            .queryAugmenter(augmenter)             // [주입]
            .documentPostProcessors(this.customDocumentPostProcessor)
            .build();

//        Advisor advisor = RetrievalAugmentationAdvisor.builder()
//            .documentRetriever(VectorStoreDocumentRetriever.builder()
//                .similarityThreshold(0.7)
//                .vectorStore(vectorStore)
//                .build())
//            .build();

        Advisor advisor = QuestionAnswerAdvisor.builder(vectorStore).build();


        return chatClientBuilder
            .defaultAdvisors(
//                MessageChatMemoryAdvisor.builder(chatMemory).build(),
//                new CustomQuestionAnswerAdvisor(vectorStore),
                retrievalAugmentationAdvisor,
                SimpleLoggerAdvisor.builder().build())
//            .defaultSystem(systemResource)
//            .defaultTools(subwayTool)
            .build();
    }

    @Bean
    public RestClientCustomizer restClientCustomizer() {
        return restClientBuilder -> restClientBuilder
            .requestFactory(new SimpleClientHttpRequestFactory()); // 가장 단순한 기본 HTTP 클라이언트 사용
    }

}
