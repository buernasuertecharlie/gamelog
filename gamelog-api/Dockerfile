# ---------- Etapa 1: compilación ----------

FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

# Primero solo el pom: Docker reutiliza esta capa mientras no cambien las dependencias.

COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q -DskipTests package

# ---------- Etapa 2: ejecución ----------

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --create-home gamelog
COPY --from=build /build/target/gamelog-api-*.jar app.jar
USER gamelog
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
