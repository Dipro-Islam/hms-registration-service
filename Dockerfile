# For Java 11
FROM openjdk:11
LABEL maintainer="shaiful"

ADD target/registration-service-0.0.1.jar registration-service-0.0.1.jar
ENTRYPOINT ["java","-jar","registration-service-0.0.1.jar"]


# docker build -t shaiful365/registration-service-0.0.1 .
