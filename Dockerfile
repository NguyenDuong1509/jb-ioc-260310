#stage 1: build
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle settings.gradle ./
RUN chmod +x gradlew
RUN ./gradlew clean dependencies --no-daemon
COPY src ./src
RUN ./gradlew bootJar -x test --no-daemon

#stage 2: run
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring
EXPOSE 9999
ENTRYPOINT ["ssh","-c","java -jar", "app.jar"]