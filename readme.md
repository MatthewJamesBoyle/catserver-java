# Cat Server

Server with one endpoint `/` that returns a random cat fact and image.

## Tech Stack

- Java 21
- Spring Boot 3.2
- Maven
- Mockito for testing

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/catserver-1.0.0.jar
```

## Test

```bash
mvn test
```

## API

### GET /

Returns a random cat image URL and fact.

**Response:**
```json
{
  "imageUrl": "https://cdn2.thecatapi.com/images/abc.jpg",
  "fact": "Cats sleep 70% of their lives."
}
```
