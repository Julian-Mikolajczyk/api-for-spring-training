# Library API (Training)

Jednodniowy projekt w Spring Boot (bez bazy; in-memory).

## Szybki start
```bash
mvn spring-boot:run
```

### Uwierzytelnianie
- User: `user` / `password`
- Admin: `admin` / `adminpass`

### Endpoints
- GET `/hello` (public)
- CRUD `/books` (Basic Auth)
- GET `/actuator/health`, `/actuator/info` (public)

### Testy
```bash
mvn test
```
