# notes

spring ai stuff from cert, thrown into one app.

run ollama + `ollama pull llama3.2:1b` and `ollama pull nomic-embed-text` (rag uses embed model)

`./gradlew bootRun`

urls i was messing with:
- `/openAI/chat`
- `/openAI/chat-bean` — structured, bit brittle
- `/openAI/poc/stream?topic=...` — `curl -N`
- `/openAI/poc/ask-knowledge?question=...`
- `/openAI/poc/remembering-chat?conversationId=x&message=...`

openai: uncomment dep in build.gradle, set key in props, same chatclient pattern
