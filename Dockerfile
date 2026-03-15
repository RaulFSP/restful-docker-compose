from eclipse-temurin:21-jdk as build
workdir /app

copy mvnw .
copy pom.xml .
copy .mvn .mvn
run ./mvnw dependency:go-offline
copy src src
run ./mvnw clean package -DskipTests

from eclipse-temurin:21-jre
workdir /app
copy --from=build /app/target/*.jar app.jar
expose 8080
cmd ["java","-jar","app.jar"]