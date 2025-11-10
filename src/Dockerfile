# Use a Java 21 JRE base image
FROM eclipse-temurin:21-jre-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the pre-built JAR file from the 'target' directory into the container
# Ensure your .jar file is in a 'target' folder next to this Dockerfile
COPY target/*.jar app.jar

# Expose the port the application runs on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java","-jar","app.jar"]
