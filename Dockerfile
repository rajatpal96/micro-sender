# Use the official OpenJDK 21 image as the base image
FROM openjdk:21-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY build/libs/sender-0.0.1-SNAPSHOT.jar /app/sender-0.0.1-SNAPSHOT.jar

# Expose the port that the application will run on
EXPOSE 8080

# Define the command to run the application
ENTRYPOINT ["java", "-jar", "/app/sender-0.0.1-SNAPSHOT.jar"]
