FROM eclipse-temurin:21-jre-jammy
ARG GIT_SHA=unknown
LABEL org.opencontainers.image.revision=$GIT_SHA
ENV GIT_COMMIT=$GIT_SHA
ADD target/*.jar notification-service
ENTRYPOINT ["java", "-jar","notification-service"]
EXPOSE 80
