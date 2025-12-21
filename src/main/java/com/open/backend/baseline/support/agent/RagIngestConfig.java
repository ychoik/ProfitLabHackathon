package com.open.backend.baseline.support.agent;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RagIngestConfig {

    @Bean
    ApplicationRunner ingest(VectorStore vectorStore) {
        return args -> {
            // 1회만 실행해서 벡터 DB에 문서 넣기
//            List<Document> docs = List.of(
//                    new Document("""
//                            Qdrant는 벡터 데이터베이스이며 HTTP 6333, gRPC 6334 포트를 사용한다.
//                            """, Map.of("source", "bootstrapped")),
//                    new Document("""
//                            RAG는 검색 결과를 컨텍스트로 넣어 LLM이 더 정확한 답을 하도록 돕는다.
//                            """, Map.of("source", "bootstrapped"))
//            );
//
//            var splitter = new TokenTextSplitter();
//            var chunks = splitter.apply(docs);
//
//            vectorStore.add(chunks);
        };
    }
}
