# Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Build the application, skipping tests to speed up the process
RUN mvn clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Render assigns a dynamic port via the PORT environment variable
ENV PORT=8080
EXPOSE ${PORT}

# Copy the users.xlsx file into the image so it exists when the app starts
# Note: You MUST have a users.xlsx file in the root of your project before deploying
COPY users.xlsx .

ENTRYPOINT ["java","-jar","/app/app.jar"]
