FROM mcr.microsoft.com/playwright/java:v1.63.0-noble
WORKDIR /app
RUN apt-get update && apt-get install -y --no-install-recommends maven && rm -rf /var/lib/apt/lists/*
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY . .
ENV BASE_URL=https://demoqa.com API_URL=https://demoqa.com BROWSER_HEADLESS=true TIMEOUT_MS=15000
CMD ["mvn","-B","clean","test"]
