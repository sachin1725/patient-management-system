# ---------- Build Stage ----------
FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Mount local volume to cache Maven dependencies
VOLUME ["/root/.m2"]

# Copy pom first to cache dependencies
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline -B

# Copy the full source
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# ---------- Run Stage ----------
FROM openjdk:17-jdk AS runner

WORKDIR /app

# Copy the built jar from the previous stage
COPY --from=builder /app/target/billing-service-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your app runs on
EXPOSE 4001
EXPOSE 9001

# Set the entrypoint to run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
