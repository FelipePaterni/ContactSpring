# Stage 1: Build da aplicação com Java 24
FROM openjdk:24-jdk AS build
WORKDIR /app

# Instalar Maven
RUN microdnf update && microdnf install -y maven

# Copiar arquivos do projeto
COPY pom.xml .
COPY src ./src

# Fazer o build
RUN mvn clean package -DskipTests

# Stage 2: Runtime da aplicação
FROM openjdk:24-jdk-slim
WORKDIR /app
COPY --from=build /app/target/contacts-0.0.1.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

