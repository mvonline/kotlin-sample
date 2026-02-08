# Build stage
FROM gradle:8.7-jdk17 AS build
WORKDIR /home/gradle/src
COPY . .
RUN gradle --no-daemon clean bootJar

# Runtime stage
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /home/gradle/src/build/libs/*.jar /app/app.jar
EXPOSE 8080 9090
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
