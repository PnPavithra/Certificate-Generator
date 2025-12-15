# Microservices Lab — Service URLs and Startup

This repository contains multiple Spring Boot microservices and a frontend. Below are the default local URLs used in development.

- Eureka Server: http://localhost:8761
- API Gateway: http://localhost:8080

- Student Service: http://localhost:8081
- Certificate Service: http://localhost:8086
- Email Service: http://localhost:8087
- PDF Generator Service: http://localhost:8088

- Frontend (static): http://localhost:5500  (served by `start_frontend.ps1` using Python `http.server`)

Quick start

1. Start all backends (Eureka -> services -> gateway):

```powershell
.\start.ps1
```

2. Start frontend (in another terminal):

```powershell
.\start_frontend.ps1
# then open http://localhost:5500
```

3. To stop services:

```powershell
.\stop.ps1
```

Notes

- If a service fails to start because of a database error, ensure MySQL is running and credentials in each service `application.properties` are correct.
- The frontend expects the API Gateway at `http://localhost:8080` (see `Frontend/app.js`).
- If a port conflict occurs, change `server.port` in the relevant service's `src/main/resources/application.properties`.