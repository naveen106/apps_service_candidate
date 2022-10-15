FROM openjdk:8
ADD target/koinworx_candidate.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]