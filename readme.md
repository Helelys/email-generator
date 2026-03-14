```markdown
# Automatic Email Generator API

A simple REST API that automatically generates email addresses.  
This API can be used to generate random emails for testing systems, creating mock data, or populating development databases.

---

## Features

- Automatic email generation
- Simple and lightweight REST API
- Useful for test data generation
- Easy integration with other systems

---

## Endpoint

### Generate Emails

```

GET /emails

````

Returns a list of automatically generated email addresses.

---

## Example Response

```json
{
  "emails": [
    "john.smith@example.com"
  ]
}
````

---

## Example Request

```
GET http://localhost:8080/emails
```

---

## Technologies

* Java
* Spring Boot
* REST API

---

## Use Cases

* Populate test databases
* Generate mock users
* API testing
* Development environments

---

## Running the Project

### 1. Clone the repository

```
git clone https://github.com/your-repository/email-generator-api.git
```

### 2. Enter the project directory

```
cd email-generator-api
```

### 3. Run the project

```
./mvnw spring-boot:run
```

The API will start at:

```
http://localhost:8080
```

---

## License

This project is open source and can be used for educational and development purposes.

```
```
