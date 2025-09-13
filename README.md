# AI Image Processing API

A Spring Boot REST API that analyzes images using AI vision models.

## Quick Start

1. Configure API settings in `src/main/resources/application.yml`:
```yaml
openai:
  base-url: https://your-ai-provider-url
  api-key: your-api-key-here
ai:
  model: qwen-vl-max
```

2. Edit the prompt in `src/main/resources/prompt.txt` to customize image analysis

3. Run:
```bash
./mvnw clean spring-boot:run
```

## Usage

**Endpoint:** `GET /process-image?imageUrl=<image-url>`

**Example:**
```bash
curl "http://localhost:8080/process-image?imageUrl=https://example.com/image.jpg"
```

**Response:**
```json
{
  "imageName": "Mountain Landscape",
  "description": "A scenic mountain landscape with snow-capped peaks"
}
```

## Tech Stack

- Spring Boot 3.5.5
- OpenAI Java Client 3.5.1
- Java 24