# Stage 1: Build
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Stage 2: Runtime (The Fix)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# This copies the JAR from the build stage to the current stage
COPY --from=build /app/target/*.jar app.jar
# Order service usually runs on 8082
EXPOSE 8082
ENTRYPOINT ["java","-jar","app.jar"]