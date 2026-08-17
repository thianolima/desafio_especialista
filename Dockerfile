# Estágio 1: Build (Igual para todos)
FROM maven:3.9.6-amazoncorretto-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Estágio 2: Runtime (Aqui definimos qual serviço sobe)
FROM amazoncorretto:21-alpine-jdk
WORKDIR /app

# Usamos um ARG para decidir qual JAR copiar
ARG MODULE_NAME=financas-api
COPY --from=build /app/${MODULE_NAME}/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
