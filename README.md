# Auth Client Service

## Description

Auth Service based on JWT authentication with cors configured and Spring Security

## Environment Variables

- SPRING_USER: user configuration to use only have 2 options dev or prod if you choose dev this is the only necessary
  and skip the other environments
- DB_HOST: Host of the database
- DB_PORT: Port of the database
- DB_NAME: Name of the database to use
- DB_USERNAME: Username database
- DB_PASSWORD: Password of the user you want to use
- JWT_SECRET: Secret key for sign the JWT we recommend generate with the next command `openssl rand -base64 32` in Linux
  or WSL
- JWT_USER: Issuer of the JWT
- ALLOWED_ORIGINS: Allowed origins for CORS configuration in format of Array
  (eg: http://localhost:3000,http://localhost:5173)

## Documentation

The app have a Swagger API documentation in the next url `http://localhost:8080/swagger-ui.html`, this documentation
have all endpoints for test de application and the authorize button for test the secured endpoints

## How to run

### Dev

For run in dev you only need to run the next command and get docker installed in your machine

````zsh
docker compose up -d
````

this command up the database and auth service if you want to prove with other ENVs only change the environments in
`docker-compose.yaml`

### Prod

For run in prod environment I recommend use a pipeline CI/CD for automatization, or you need to following the next steps

> Is necessary see the environments section for configuration

1. Run command `./mvnw clean package -DskipTests` or `./mvnw.cmd clean package -DskipTests` if you are in windows

2. Go to the target directory in the root of the project

3. Copy the `auth-client-0.0.1-SNAPSHOT.jar`

4. Put the file in your server with the necessary dependencies (Check the tech stack for know)

5. Run `java -jar auth-client-0.0.1-SNAPSHOT.jar` and your app is running correctly (if you don't have the environments
   necessary the app only fails)

## Tech Stack

- Java 25
- Spring Security
- Spring Boot
- Flyway
- PostgreSQL
- JWT
