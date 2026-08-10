🚀 **Project: AI-Powered HR Policy Assistant using Spring Boot & Spring AI**

I built an **AI-powered HR Policy Chatbot** using **Spring Boot and Spring AI** that allows employees to interact with an HR assistant, ask questions about company policies, and have natural conversations.

### 🔹 How the Project Works

The application combines **RAG (Retrieval-Augmented Generation)** with an LLM to provide answers based on the company's actual HR policy document instead of relying only on the model's general knowledge.

**1️⃣ HR Policy PDF Ingestion**

When the Spring Boot application starts:

**HR Policy PDF → Text Extraction → Chunking → Embeddings → Vector Store**

* `PagePdfDocumentReader` reads the company HR policy PDF.
* `TokenTextSplitter` divides the extracted content into smaller chunks.
* The chunks are converted into numerical vector representations using an `EmbeddingModel`.
* The embeddings are stored in Spring AI's `SimpleVectorStore`.

This creates a searchable knowledge base from the company's HR policies.

**2️⃣ RAG-Based Question Answering**

When an employee asks an HR-related question:

**Employee Question → HR Question Detection → Semantic Search → Relevant Policy Chunks → LLM → Answer**

The application first determines whether the question is related to an HR policy.

For HR-related questions, `QuestionAnswerAdvisor` searches the vector store for semantically relevant policy content and provides that context to the AI model.

The LLM then generates an answer based on the retrieved company policy information.

This helps reduce hallucinations and ensures that policy-related answers are grounded in the company's provided documentation.

**3️⃣ Conversation Memory**

The application uses `MessageWindowChatMemory` to maintain recent conversation history.

For example:

Employee: *"My name is Rahul."*
AI: *"Nice to meet you, Rahul!"*
Employee: *"What is the leave policy?"*
AI: *"According to the company HR policy..."*

The chatbot can use previous messages when they are relevant to the ongoing conversation.

A `conversationId` is used to maintain separate conversations.

**4️⃣ Smart HR vs General Conversation**

The chatbot behaves differently depending on the user's question.

For example:

💬 **General conversation:**
*"Hello, my name is Rahul."*

→ Normal LLM conversation
→ Higher temperature for more natural responses
→ HR document retrieval is skipped

📄 **HR policy question:**
*"How many days of leave can employees take?"*

→ HR question detected
→ HR policy vector store searched
→ Relevant policy information retrieved
→ LLM generates the response using that context
→ Lower temperature for more consistent answers

**5️⃣ Employee Authentication APIs**

The backend also provides basic employee registration and login functionality using Spring Data/JPA repository operations.

Endpoints include:

* `POST /api/register`
* `POST /api/login`
* `POST /hr/ask`
* `POST /hr/add-note`

**6️⃣ Dynamic Knowledge Base Updates**

The application also provides an `/hr/add-note` endpoint that allows additional policy information to be added to the vector store dynamically.

This makes it possible to extend the chatbot's knowledge base without modifying the original PDF.

### 🏗️ Architecture

**Frontend**
⬇️
**Spring Boot REST API**
⬇️
**HR Chat Controller**
⬇️
**Question Classification**
⬇️
**RAG Pipeline**
⬇️
**Vector Store → Semantic Search → Relevant HR Policy Chunks**
⬇️
**Spring AI ChatClient + LLM**
⬇️
**AI-generated Response**

Alongside this, **ChatMemory** maintains conversation context.

### 🛠️ Technologies Used

* Java
* Spring Boot
* Spring AI
* Spring Web / REST APIs
* Spring Data JPA
* Spring AI `ChatClient`
* RAG (Retrieval-Augmented Generation)
* Embeddings
* Vector Search
* `SimpleVectorStore`
* `QuestionAnswerAdvisor`
* `MessageWindowChatMemory`
* PDF document processing
* Token-based text chunking
* Maven
* CORS
* LLM integration

### 🎯 Key Learning

This project helped me understand how traditional **Spring Boot backend development** can be combined with **Generative AI** concepts such as:

**Document Processing → Embeddings → Vector Search → RAG → LLM → Conversational Memory**

It also gave me practical experience in designing an AI application where responses to domain-specific questions are grounded in an organization's own knowledge base.

#Java #SpringBoot #SpringAI #GenerativeAI #RAG #ArtificialIntelligence #LLM #BackendDevelopment #RESTAPI #VectorDatabase #MachineLearning #SoftwareDevelopment
