
# Stage 1: Build the application using Maven and Java 21 JDK
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Set the working directory
WORKDIR /workspace

# Copy Maven configuration
COPY pom.xml .

# Download Maven dependencies
RUN mvn -B dependency:go-offline

# Copy Java source code and resources
COPY src ./src

# Build, test, package and install the application
RUN mvn -B clean install

# Stage 2: Create the Java 21 runtime image
FROM eclipse-temurin:21-jre

# Set the application directory
WORKDIR /app

# Create a restricted Linux application user
RUN useradd --system --uid 10001 --create-home appuser

# Copy the executable JAR from the build stage
COPY --from=build --chown=appuser:appuser /workspace/target/*.jar app.jar

# Run using the non-root application user
USER appuser

# Document the application port
EXPOSE 8080

# Start the Spring Boot application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
