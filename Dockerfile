FROM openjdk:8
ADD target/koinworx_candidate.jar app.jar
EXPOSE 8080 3000
ENTRYPOINT ["java","-jar","app.jar"]