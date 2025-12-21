FROM amazoncorretto:21

WORKDIR /usr/app

COPY ./build/libs/*.jar app.jar

CMD ["java", "-jar", "-Dspring.profiles.active=deploy", "-Duser.timezone=Asia/Seoul", "app.jar"]
