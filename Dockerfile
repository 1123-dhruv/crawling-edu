FROM maven:3.9.5-eclipse-temurin-11

WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Run the application
CMD ["mvn", "exec:java", "-Dexec.mainClass=com.webscraper.Main"]
