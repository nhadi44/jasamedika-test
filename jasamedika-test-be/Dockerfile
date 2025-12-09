# ====== STAGE 1: Build ======
FROM eclipse-temurin:25-jdk AS builder

WORKDIR /app

# copy mvnw (jika pakai maven wrapper)
COPY mvnw mvnw.cmd ./
COPY .mvn .mvn

# copy pom & src
COPY pom.xml .
RUN ./mvnw -q -e -B dependency:go-offline

COPY src ./src

# build jar
RUN ./mvnw -q -e -B clean package -DskipTests

# ====== STAGE 2: Run ======
FROM eclipse-temurin:25-jre

WORKDIR /app

# copy jar dari builder stage
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]

