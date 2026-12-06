
# Stage 1: Build the application using Maven and Java 21 JDKs
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Set the working directory inside the build container
WORKDIR /workspace

# Copy Maven configuration
COPY pom.xml .

# Download Maven dependencies
RUN mvn -B dependency:go-offline

# Copy Java source code and resources
COPY src ./src

# Compile, test, package and install the application
RUN mvn -B clean install

# Stage 2: Create a lightweight runtime image with Java 21 JRE
FROM eclipse-temurin:21-jre

# Set the application working directory
WORKDIR /app

# Create a restricted Linux application user with UID 10001
RUN useradd --system --uid 10001 --create-home appuser

# Copy the executable JAR and assign ownership to appuser
COPY --from=build --chown=appuser:appuser /workspace/target/*.jar app.jar

# Run the application with restricted permissions
USER appuser

# Document the Spring Boot application port
EXPOSE 8080

# Start the Spring Boot application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
