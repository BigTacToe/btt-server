# Use Maven to build the application
FROM maven:3.9.5-openjdk-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Use OpenJDK to run the application
FROM openjdk:17-jdk
WORKDIR /app
COPY --from=build /app/target/your-app.jar app.jar
EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
