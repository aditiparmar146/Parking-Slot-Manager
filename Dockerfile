
FROM eclipse-temurin:27-jdk

WORKDIR /app

COPY src ./src
COPY lib ./lib

RUN mkdir out && javac -cp "lib/mysql-connector-j-26.7.0.jar" -d out src/*.java

EXPOSE 10000

CMD ["java", "-cp", "out:lib/mysql-connector-j-26.7.0.jar", "ParkingServer"]
