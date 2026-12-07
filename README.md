# SpringAssistant
An AI assistant that answers questions about spring boot documentation (or anything you give the context for)

## How to run
Pre-Requisites:
- Docker
- Ollama
- Java 21+ and Spring Boot v4.1.3

First, you need docker, and ollama running locally
- With ollama, pull `ollama pull qwen3:4b` and `ollama pull nomic-embed-text`
- Then run the command `make run-full` to run both the spring application and the database inside a docker container
- if you prefer, you can run the spring application outside the container, just instead of `make run-full` use `make rl` to run database only and then run the spring application in your terminal (use the ingest profile to ingest the .md files inside the rag-docs folder)


