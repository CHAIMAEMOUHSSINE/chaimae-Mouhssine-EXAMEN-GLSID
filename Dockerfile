# Stage 1 : Compilation
FROM maven:3.9-eclipse-temurin-21 AS build

ARG SERVICE_NAME

WORKDIR /app

COPY . .

RUN mvn -B clean package -pl ${SERVICE_NAME} -am -DskipTests

RUN cp ${SERVICE_NAME}/target/*.jar /app/application.jar

# Stage 2 : Exécution
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/application.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]