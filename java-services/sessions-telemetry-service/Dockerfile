FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY java-services/pom.xml java-services/pom.xml
COPY java-services/sessions-telemetry-service/pom.xml java-services/sessions-telemetry-service/pom.xml
RUN --mount=type=cache,target=/root/.m2 mvn -q -f java-services/sessions-telemetry-service/pom.xml dependency:go-offline

COPY java-services/ java-services/
RUN --mount=type=cache,target=/root/.m2 mvn -q -f java-services/sessions-telemetry-service/pom.xml -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*
COPY --from=build /workspace/java-services/sessions-telemetry-service/target/*.jar /app/app.jar

ENV SERVER_PORT=8087 JAVA_OPTS="-XX:MaxRAMPercentage=75 -XX:+UseContainerSupport"
EXPOSE 8087
HEALTHCHECK --interval=15s --timeout=3s --retries=10 CMD curl -fsS http://localhost:${SERVER_PORT}/actuator/health || exit 1
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]
