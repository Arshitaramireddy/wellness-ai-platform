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
#FROM maven:3.9.9-eclipse-temurin-21 AS build
#WORKDIR /workspace
#
## Copy parent POM (for version mgmt) and this module's POM
#COPY java-services/pom.xml java-services/pom.xml
#COPY java-services/registery-server/pom.xml java-services/registery-server/pom.xml
#
## Warm deps for THIS MODULE ONLY (avoid reading siblings)
#RUN --mount=type=cache,target=/root/.m2 \
#    mvn -q -f java-services/registery-server/pom.xml dependency:go-offline
#
## Now copy sources and build this module
#COPY java-services/ java-services/
#RUN --mount=type=cache,target=/root/.m2 \
#    mvn -q -f java-services/registery-server/pom.xml -DskipTests package

# ---- build stage ----
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# 👇 set this per-service when you build (or keep hard-coded)
ARG SERVICE=registery-server

# 1) Copy only POMs first to leverage Docker layer cache
COPY java-services/pom.xml java-services/pom.xml
COPY java-services/${SERVICE}/pom.xml java-services/${SERVICE}/pom.xml

# 2) Warm the dependency cache for THIS module only
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -ntp -f java-services/${SERVICE}/pom.xml \
    -DskipTests dependency:go-offline

# 3) Now copy sources and build the fat jar
COPY java-services/ java-services/
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -ntp -f java-services/${SERVICE}/pom.xml \
    -DskipTests clean package
    # If your Boot plugin doesn't repackage on 'package', add:
    #  && mvn -B -ntp -f java-services/${SERVICE}/pom.xml -DskipTests spring-boot:repackage

# ---- runtime stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app

# same ARG so we can reuse the name here
ARG SERVICE=registery-server

# copy the built jar (wildcard keeps it simple)
COPY --from=build /workspace/java-services/${SERVICE}/target/*.jar /app/app.jar

# expose if needed (e.g., Eureka server is often 8761)
# EXPOSE 8761

ENTRYPOINT ["java","-XX:+UseG1GC","-jar","/app/app.jar"]

