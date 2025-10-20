# Stage 1: Build the application
# We use a Maven image that includes Java 17 to build the .jar file
FROM maven:3.9.6-eclipse-temurin-17-focal AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Stage 2: Create the final, small image
# We use a slim Java 17 image that doesn't have all the Maven build tools
FROM openjdk:17-slim-bullseye
WORKDIR /app

# Copy the .jar file built in Stage 1
COPY --from=build /app/target/kaiburr-task-1-0.0.1-SNAPSHOT.jar app.jar

# Tell Docker to run this command when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]