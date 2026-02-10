FROM maven:3.9.11-eclipse-temurin-11-alpine

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean install -DskipTests

CMD ["mvn", "test"]
