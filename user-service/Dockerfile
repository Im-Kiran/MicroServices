## Stage 1: Build the application using a Maven image that has JDK 21
#FROM maven:3.9.6-eclipse-temurin-21 AS build
#COPY . .
#RUN mvn clean package -DskipTests
#
## Stage 2: Create the final, smaller runtime image using OpenJDK 21
#FROM openjdk:21-slim
#COPY --from=build /target/*.jar app.jar
#ENTRYPOINT ["java","-jar","/app.jar"]




# Stage 1: Build (Keep this as is if it's working)
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Stage 2: Runtime (FIXED PART)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]