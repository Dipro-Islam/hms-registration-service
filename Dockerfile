FROM openjdk:8-jdk-alpine
ADD registration-web/target/registration-service.jar registration-service.jar
EXPOSE 9710
ENTRYPOINT ["java","-jar","registration-service.jar"]