# ---- Etapa 1: build del WAR con Gradle ----
FROM gradle:8.5-jdk11 AS build
WORKDIR /app
COPY . .
RUN gradle war --no-daemon -x test

# ---- Etapa 2: imagen de ejecucion con Tomcat ----
FROM tomcat:9.0-jdk11-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/build/libs/*.war /usr/local/tomcat/webapps/productocliente.war
EXPOSE 8080
CMD ["catalina.sh", "run"]