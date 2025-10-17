## ---- Build ----
#FROM maven:3.9.9-eclipse-temurin-21 AS build
#WORKDIR /workspace
#
## Parent POM + module POM (cache-friendly)
#COPY java-services/pom.xml java-services/pom.xml
#COPY java-services/registery-server/pom.xml java-services/registery-server/pom.xml
#RUN --mount=type=cache,target=/root/.m2 \
#    mvn -q -f java-services/pom.xml -pl registery-server -am dependency:go-offline
#
## Source & package this module only
#COPY java-services/ java-services/
#RUN --mount=type=cache,target=/root/.m2 \
#    mvn -q -f java-services/pom.xml -pl registery-server -am -DskipTests package
#
## ---- Runtime ----
#FROM eclipse-temurin:21-jre
#WORKDIR /app
## curl for healthcheck
#RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*
#COPY --from=build /workspace/java-services/registery-server/target/*.jar /app/app.jar
#
#ENV SERVER_PORT=8088 \
#    JAVA_OPTS="-XX:MaxRAMPercentage=75 -XX:+UseContainerSupport"
#EXPOSE 8088
#
#HEALTHCHECK --interval=15s --timeout=3s --retries=10 \
#  CMD curl -fsS http://localhost:${SERVER_PORT}/actuator/health || exit 1
#
#ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]
# ---- Build ----
# ---- Build stage ----
# ---- Build ----
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Copy parent POM (for version mgmt) and this module's POM
COPY java-services/pom.xml java-services/pom.xml
COPY java-services/registery-server/pom.xml java-services/registery-server/pom.xml

# Warm deps for THIS MODULE ONLY (avoid reading siblings)
RUN --mount=type=cache,target=/root/.m2 \
    mvn -q -f java-services/registery-server/pom.xml dependency:go-offline

# Now copy sources and build this module
COPY java-services/ java-services/
RUN --mount=type=cache,target=/root/.m2 \
    mvn -q -f java-services/registery-server/pom.xml -DskipTests package


