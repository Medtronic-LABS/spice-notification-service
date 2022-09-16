FROM openjdk:11
ADD target/*.jar notification-service
ENTRYPOINT ["java", "-jar","notification-service"]
EXPOSE 80
