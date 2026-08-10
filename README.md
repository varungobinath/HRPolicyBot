🚀 **AI-Powered HR Policy Assistant | Spring Boot + Spring AI + Local LLM**

I developed an **AI-powered HR Policy Assistant** using **Java, Spring Boot, and Spring AI**, combining **RAG (Retrieval-Augmented Generation)**, semantic search, conversational memory, and locally running AI models.

### 🔹 How it works

📄 **1. HR Policy Ingestion**

The company's HR policy PDF is processed when the application starts:

**PDF → Text Extraction → Chunking → Embeddings → Vector Store**

* `PagePdfDocumentReader` extracts content from the HR policy PDF.
* `TokenTextSplitter` divides the document into smaller chunks.
* **nomic-embed-text-local** converts the text chunks into vector embeddings.
* The embeddings are stored in Spring AI's `SimpleVectorStore`.

🔎 **2. RAG-Based Retrieval**

When an employee asks a policy-related question:

**User Question → HR Question Detection → Semantic Search → Relevant Policy Chunks**

`QuestionAnswerAdvisor` searches the vector store for semantically relevant HR policy content and provides the retrieved context to the AI model.

🤖 **3. Local LLM Response Generation**

The retrieved policy context is passed to the locally running:

**DeepSeek-R1-Qwen7B**

The LLM generates the final response based on the retrieved company policy information.

💬 **4. Conversational Memory**

Implemented `MessageWindowChatMemory` to maintain recent conversation history using a `conversationId`, allowing the assistant to remember relevant context during a conversation.

🧠 **5. Intelligent Conversation Handling**

The application distinguishes between:

* HR policy questions → **RAG + policy retrieval**
* General conversation → **Direct LLM interaction**

This prevents unnecessary retrieval for simple conversations such as greetings or introductions.

🔐 **6. Employee APIs**

Implemented REST APIs for:

* Employee registration
* Employee login
* HR policy questions
* Dynamically adding policy notes

### 🏗️ Architecture

**HR Policy PDF**
↓
**PDF Reader**
↓
**Token Chunking**
↓
**nomic-embed-text-local**
↓
**SimpleVectorStore**
↓
**User Question**
↓
**HR Question Detection**
↓
**Semantic Retrieval (RAG)**
↓
**Relevant HR Policy Context**
↓
**Chat Memory**
↓
**Spring AI ChatClient**
↓
**DeepSeek-R1-Qwen7B (Local LLM)**
↓
**Grounded AI Response**

### 🛠️ Technologies

**Java | Spring Boot | Spring AI | RAG | DeepSeek-R1-Qwen7B | nomic-embed-text-local | Embeddings | Vector Search | SimpleVectorStore | Chat Memory | REST API | Spring Data JPA | Maven**

### 🎯 Key Learning

This project gave me hands-on experience in integrating **Generative AI with traditional backend development**, especially understanding the complete RAG pipeline:

**Documents → Chunking → Embeddings → Vector Search → Retrieval → LLM → Context-aware Response**

A major part of the project was also experimenting with **local AI models**, allowing the application to perform embedding generation and response generation locally without depending entirely on external cloud AI APIs.

#Java #SpringBoot #SpringAI #GenerativeAI #RAG #LLM #DeepSeek #AI #ArtificialIntelligence #BackendDevelopment #VectorSearch #Embeddings #SoftwareDevelopment
