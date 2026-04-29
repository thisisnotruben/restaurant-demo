FROM eclipse-temurin:25-jre

ARG JAR_PATH=./
ARG JAR_NAME=kitchen-1.0.0

COPY ${JAR_PATH}${JAR_NAME}.jar /opt/app.jar

EXPOSE 8080
ENTRYPOINT java -jar /opt/app.jar
