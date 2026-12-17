# Этап 1: сборка и тестирование
FROM maven:3.10-eclipse-temurin-27 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package

# Этап 2: запуск приложения
FROM eclipse-temurin:27-jre

WORKDIR /app

COPY --from=build /app/target/console-paint-1.0.0.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]