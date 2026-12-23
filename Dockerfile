FROM node:22-alpine AS ui
WORKDIR /ui
COPY frontend/package*.json ./
RUN npm ci
COPY frontend/ .
RUN npm run build
FROM maven:3.9-eclipse-temurin-21 AS java-build
WORKDIR /app
COPY pom.xml .
COPY src src
COPY --from=ui /ui/dist/ src/main/resources/static/
RUN mvn -B -DskipTests package
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd -m appuser && chown appuser /app
COPY --from=java-build /app/target/fintrack-1.0.0.jar app.jar
USER appuser
ENV HOST=0.0.0.0
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
