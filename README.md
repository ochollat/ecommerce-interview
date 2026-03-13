# E-Commerce Application

A Spring Boot-based e-commerce platform with JWT authentication and PostgreSQL database.

## Prerequisites

Before you begin, ensure you have met the following requirements:

- **Java 21**: Make sure Java 21 is installed on your machine.
    - You can check if it's installed by running `java -version` in your terminal.
    - If not installed, download and install from [OpenJDK](https://openjdk.org/)
      or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/).

- **Docker & Docker Compose**: Required for running PostgreSQL database.
    - Verify installation with `docker --version` and `docker-compose --version`
    - Download from [Docker](https://www.docker.com/get-started/)

- **Gradle**: The project uses Gradle wrapper, so no separate installation needed.
    - If you prefer to use system Gradle, ensure it's installed: `gradle -v`

## Quick Start

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd e-commerce
```

### 2. Set Up Environment Variables

```bash
cp .env.sample .env
```

The `.env` file contains:

- Database connection settings
- Application port (default: 8080)
- JWT configuration (secret and expiration times)

### 3. Start PostgreSQL Database

```bash
docker-compose up -d
```

This starts PostgreSQL in the background using the configuration in `compose.yaml`.

### 4. Run the Application

```bash
./gradlew bootRun
```

Or if you prefer using system Gradle:

```bash
gradle bootRun
```

The application will start on `http://localhost:8080`

## Available Commands

### Development Commands

```bash
# Build the project
./gradlew build

# Run tests
./gradlew test

# Run the application (development)
./gradlew bootRun

# Clean build artifacts
./gradlew clean
```

### Production Commands

```bash
# Create executable JAR
./gradlew bootJar

# Run the JAR file
java -jar build/libs/e-commerce-0.0.1-SNAPSHOT.jar
```

## Application Structure

- **Main Class**: `com.example.ecommerce.ECommerceApplication`
- **Database**: PostgreSQL (via Docker Compose)
- **Authentication**: JWT-based
- **Framework**: Spring Boot 4.0.3 with Java 21

## API Endpoints

Once the application is running, you can access:

- **Application**: `http://localhost:8080`
- **Actuator Health**: `http://localhost:8080/actuator/health`

## Database Setup

The PostgreSQL database is automatically configured via Docker Compose with these settings:

- **Database**: mydatabase
- **User**: myuser
- **Password**: secret
- **Port**: 5432

Make sure your `.env` file matches these database settings or update them accordingly.

## Troubleshooting

### Port Already in Use

If port 8080 is already in use, change the `PORT` variable in your `.env` file.

### Database Connection Issues

1. Ensure PostgreSQL is running: `docker-compose ps`
2. Check database logs: `docker-compose logs postgres`
3. Verify `.env` database settings match Docker Compose configuration

### Build Issues

```bash
# Clean and rebuild
./gradlew clean build
```

## Pending Tasks

- Fix bug with postgres startup
- Add flyway migration for initial schema + seeding
- Cart management
    - Looking to add session management for cart + cart items since there is no cart table
    - Use session to track cart items and once session expires cart items are removed from the list
- Use message digest to handle idempotency
- For fully atomic checkout (I would use @Transactional to bind all operations to the same transaction and only on
  commit does the full flow end) 
