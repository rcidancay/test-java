# Build stage
FROM eclipse-temurin:21-jdk-jammy AS build
WORKDIR /app

# Copy the entire project
COPY . .

# Build only the prices-api and its dependencies
RUN ./mvnw clean package -DskipTests -pl src/apps/prices-api -am

# Run stage
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=build /app/src/apps/prices-api/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
