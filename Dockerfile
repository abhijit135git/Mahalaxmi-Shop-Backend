# Use OpenJDK 17 as base image
FROM eclipse-temurin:17-jre-alpine

# Install bash for better script execution
RUN apk add --no-cache bash

# Set working directory
WORKDIR /app

# Copy the JAR file
COPY target/shop-0.0.1-SNAPSHOT.jar app.jar

# Expose port 8080
EXPOSE 8080

# Set environment variables
ENV PORT=8080
ENV JAVA_OPTS="-Xmx512m -Xms256m"

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar app.jar"]
