FROM amazoncorretto:25-alpine AS builder

WORKDIR /app

COPY pom.xml .
COPY . .

RUN ./mvnw clean package -DskipTests

FROM amazoncorretto:25-alpine AS runner

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
