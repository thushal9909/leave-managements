FROM openjdk:17-jdk-slim
# Maven builds the jar in the target folder
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]