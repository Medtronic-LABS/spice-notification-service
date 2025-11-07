FROM eclipse-temurin:21-jdk-jammy
ADD target/*.jar notification-service
ENTRYPOINT ["java", "-jar","notification-service"]
EXPOSE 80
