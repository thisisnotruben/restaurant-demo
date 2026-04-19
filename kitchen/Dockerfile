FROM gradle:latest AS build
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src
RUN gradle build

FROM eclipse-temurin:25-jre
COPY --from=build /home/gradle/src/build/libs/*.jar /opt/app.jar

EXPOSE 8080
ENTRYPOINT java -jar /opt/app.jar
