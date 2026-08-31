FROM eclipse-temurin:21-jdk-alpine
ADD target/helm-demo-latest.jar helm-demo-latest.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/helm-demo-latest.jar"]