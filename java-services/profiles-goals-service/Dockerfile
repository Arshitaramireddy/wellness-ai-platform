FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# layer the POMs first for better caching
COPY java-services/pom.xml java-services/pom.xml
COPY java-services/profiles-goals-service/pom.xml java-services/profiles-goals-service/pom.xml
RUN --mount=type=cache,target=/root/.m2 mvn -q -f java-services/profiles-goals-service/pom.xml dependency:go-offline

# now bring sources and build a Boot jar
COPY java-services/ java-services/
RUN --mount=type=cache,target=/root/.m2 mvn -q -f java-services/profiles-goals-service/pom.xml -DskipTests clean package

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*

# copy the Boot jar by its deterministic name (NOT *.jar)
COPY --from=build /workspace/java-services/profiles-goals-service/target/profiles-goals-service.jar /app/app.jar

ENV SERVER_PORT=8083 JAVA_OPTS="-XX:MaxRAMPercentage=75 -XX:+UseContainerSupport"
EXPOSE 8083
HEALTHCHECK --interval=15s --timeout=3s --retries=10 CMD curl -fsS http://localhost:${SERVER_PORT}/actuator/health || exit 1
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]

# ---- Build ----
#FROM maven:3.9.9-eclipse-temurin-21 AS build
#WORKDIR /workspace
#
## Build arg so you can reuse this file for other services too
#ARG SERVICE=profiles-goals-service
#
## Copy POMs first for layer caching
#COPY java-services/pom.xml java-services/pom.xml
#COPY java-services/${SERVICE}/pom.xml java-services/${SERVICE}/pom.xml
#
## Pre-fetch deps for THIS module
#RUN --mount=type=cache,target=/root/.m2 \
#  mvn -B -ntp -f java-services/${SERVICE}/pom.xml -DskipTests dependency:go-offline
#
## Now copy sources and build an executable Boot jar
#COPY java-services/ java-services/
#RUN --mount=type=cache,target=/root/.m2 \
#  mvn -B -ntp -f java-services/${SERVICE}/pom.xml -DskipTests clean package spring-boot:repackage \
#  && BOOT_JAR="$(ls java-services/${SERVICE}/target/*.jar | grep -v '\.original$' | head -n 1)" \
#  && cp "$BOOT_JAR" /workspace/app.jar
#
## ---- Runtime ----
#FROM eclipse-temurin:21-jre
#WORKDIR /app
#
## curl for healthcheck (keep slim)
#RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*
#
## Copy the already-picked executable jar
#COPY --from=build /workspace/app.jar /app/app.jar
#
## Spring Boot respects SERVER_PORT env (maps to server.port)
#ENV SERVER_PORT=8083 \
#    JAVA_OPTS="-XX:MaxRAMPercentage=75 -XX:+UseContainerSupport"
#
#EXPOSE 8083
#
#HEALTHCHECK --interval=15s --timeout=3s --retries=10 \
#  CMD curl -fsS http://localhost:${SERVER_PORT}/actuator/health || exit 1
#
## Use exec form; pass JAVA_OPTS; Boot jar is executable (has Main/Start-Class)
#ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]