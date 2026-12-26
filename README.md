# Campus Event API

A Spring Boot REST API to create campus events, register students and list events. Data is kept in memory, so it resets on restart.

## How to run

Needs Java 17+ and Maven.

```
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Endpoints

### Create an event

`POST /events`

Request:

```json
{"name":"TechFest","date":"2027-01-15"}
```

Response (201 Created):

```json
{"id":1,"name":"TechFest","date":"2027-01-15","attendees":[]}
```

### Register for an event

`POST /events/1/register`

Request:

```json
{"student":"Ronak"}
```

Response (200 OK):

```json
{"id":1,"name":"TechFest","date":"2027-01-15","attendees":["Ronak"]}
```

### List all events

`GET /events`

Response (200 OK):

```json
[{"id":1,"name":"TechFest","date":"2027-01-15","attendees":["Ronak"]}]
```

### Errors

| Case | Status |
|---|---|
| Missing field | 400 |
| Unknown event id | 404 |
| Student already registered | 409 |
