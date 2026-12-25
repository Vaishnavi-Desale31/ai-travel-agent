# AI Travel Agent

A chat-based travel assistant built with Spring Boot and Spring AI. It uses an LLM with tool calling to answer questions about flights, hotels and weather, and it remembers earlier messages in each conversation.

**Live demo:** https://ai-travel-agent-or16.onrender.com
(The free Render instance sleeps when idle, so the first load can take about a minute.)

## Screenshots
![Trip plan with flights and hotels](Screenshot1.png)
![Live weather forecast](Screenshot2.png)
![CI/CD pipeline](Screenshot-cicd.png)
## System Architecture
![AI Travel Agent architecture](travel-architecture.png)

## Features
- Chat interface with light and dark mode
- LLM tool calling for flight search, hotel search and weather forecasts
- Per-conversation chat memory (separate chats via a `Conversation_ID` header)
- REST API: `POST /chat`
- Flight and hotel results are **sample data** for demonstration
- Weather forecasts are **live**, from OpenWeatherMap, for Goa, Mumbai and Delhi for the next few days, shown in Indian time

## Tech stack
- Java 21, Spring Boot 4.2, Spring AI 2.1
- Groq (OpenAI-compatible API) for the deployed version; Ollama (Llama 3.2) was used for local development
- OpenWeatherMap forecast API
- Docker (multi-stage build)
- GitHub Actions CI/CD, deployed on Render

## How it works
1. The browser sends the message to `POST /chat`.
2. `ChatService` calls the model through Spring AI's `ChatClient`, with a system prompt and memory.
3. If the question needs data, the model calls a tool (flight search, hotel search or weather forecast).
4. The tool result goes back to the model, which writes the final answer.

## Run locally
Requirements: Java 21, a free [Groq API key](https://console.groq.com/keys) and, for weather, a free [OpenWeatherMap API key](https://openweathermap.org/api).

```bash
export GROQ_API_KEY=your-key      # Windows PowerShell: $env:GROQ_API_KEY="your-key"
export OPENWEATHER_API_KEY=your-key   # Windows PowerShell: $env:OPENWEATHER_API_KEY="your-key"
./mvnw spring-boot:run
```

Open http://localhost:8080

## Run with Docker
```bash
docker build -t ai-travel-agent .
docker run -p 8080:8080 -e GROQ_API_KEY=your-key -e OPENWEATHER_API_KEY=your-key ai-travel-agent
```

## CI/CD
On every push to `main`, GitHub Actions builds and tests the project and checks the Docker image. If that passes, it triggers a deploy on Render through a deploy hook.

## Example questions
- Flights from Delhi to Goa next Friday
- Hotels in Goa under 2500
- I want to travel from Delhi to Goa next Friday. Show me the flights and also hotels in Goa under 2500.
- What is the weather in Goa tomorrow?