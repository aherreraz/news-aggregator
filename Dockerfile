FROM eclipse-temurin:21-jdk-alpine
WORKDIR .
COPY /app/build/libs/app-1.0.1.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]