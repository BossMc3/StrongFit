# StrongFit — Workout Tracker API

A REST API backend application for managing exercises and tracking training progress.

## Technologies used
- **Java 17** & **Spring Boot 4**
- **Spring Web** (REST API)
- **Spring Data JPA** & **H2 Database**
- **Maven**

## Implemented features
- [x] Full CRUD operations for exercises (`GET`, `POST`, `PUT`, `DELETE`)
- [x] Data persistence in the H2 database
- [ ] Recording of workout sets (`WorkoutSet`) and their relationship with exercises
- [ ] Calculation of progress per exercise (maximum weight, total volume)

## How to run locally
```bash
./mvnw spring-boot:run

