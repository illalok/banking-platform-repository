# Select a Maven image that already includes the Java 21 JDK for compiling the service.
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Set the working directory inside the temporary build container.
WORKDIR /workspace

# Copy the Maven descriptor first so Docker can cache dependency downloads between builds.
COPY pom.xml .

# Download dependencies before copying source code to improve Docker layer caching.
RUN mvn -B dependency:go-offline

# Copy this microservice's Java source and resources into the build container.
COPY src ./src

# Compile, run tests, and package the executable Spring Boot JAR.
RUN mvn -B clean package

# Start a fresh, smaller image containing only the Java 21 runtime for production execution.
FROM eclipse-temurin:21-jre

# Set the working directory in the final runtime container.
WORKDIR /app

# Copy only the packaged JAR from the build stage; Maven and source files stay out of the runtime image.
COPY --from=build /workspace/target/*.jar app.jar

# Document that the Spring Boot process listens on port 8080 inside the container.
EXPOSE 8080

# Launch the Spring Boot application when this container starts.
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
