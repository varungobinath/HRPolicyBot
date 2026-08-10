package com.example.hrpolicybotbackend.config;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel; //converts text into a vector of numbers
import org.springframework.ai.reader.pdf.PagePdfDocumentReader; //read pdf and turns its contents into Spring AI Document objects
import org.springframework.ai.transformer.splitter.TokenTextSplitter;//splits large pieces of text into smaller chunks.
import org.springframework.ai.vectorstore.SimpleVectorStore;//you can search for text that is semantically similar to a user's question
import org.springframework.ai.vectorstore.VectorStore;//in-memory implementation
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;//execute code automatically when your Spring Boot application starts
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;//Represents your PDF resource.

import java.util.List;

@Configuration
public class HrRagConfig {

    @Value("classpath:docs/company_hr_policy.pdf")
    private Resource pdfResource;

    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {//creating a vector store
        return SimpleVectorStore.builder(embeddingModel).build();
    }
    // embedding - concept in rag application, convert sentence into numeric vector

    @Bean
    public CommandLineRunner ingestHrPolicy(VectorStore vectorStore) {// run the code when springboot application starts
//        return new CommandLineRunner() {
//            @Override
//            public void run(String... args) {
//                // ...
//            }
//        };
        return args -> { // lambda

            // 1. Read PDF
            PagePdfDocumentReader pdfReader =
                    new PagePdfDocumentReader(pdfResource);// read the pdf

            List<Document> documents = pdfReader.get();// pdf converts to list of document objects
            // each document have each page

            // 2. Split PDF into chunks
            // Create a text splitter that breaks the HR policy into reasonably sized chunks suitable for embedding and retrieval.
            TokenTextSplitter splitter = TokenTextSplitter.builder()
                    .withChunkSize(800)
                    .withMinChunkSizeChars(350) //helps prevent chunks from becoming too small.
                    .withMinChunkLengthToEmbed(5)//prevents extremely short text from being embedded.
                    .withMaxNumChunks(1000)//maximum on the number of chunks produced.
                    .withKeepSeparator(true)//tells the splitter to preserve separators when splitting text.
                    .build();
            // convert from pdf->[page1, page2, page3] to (splitter) [chuck1, chuck2, chuck3,.....]
            List<Document> chunks = splitter.apply(documents);

            // 3. Create embeddings and store vectors
            vectorStore.add(chunks);

            System.out.println(
                    "HR Policy PDF ingested successfully! Total chunks: "
                            + chunks.size()
            );
        };
    }
}
//PDF → read text → split into chunks → convert chunks into embeddings → store embeddings in a vector store → later retrieve relevant chunks when the user asks a question.