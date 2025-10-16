# Gateway Service

Spring Cloud Gateway routing to customer, crp, and audit services.

- Port: 8080
- Package: `com.wms.gateway`

## Routes

- `/v1/auth/**`, `/v1/user/**`, `/v1/kyc/**` -> `http://localhost:8081`
- `/v1/crp/**` -> `http://localhost:8082`
- `/v1/audit/**` -> `http://localhost:8083`

Adds `X-Correlation-Id` and extracts `X-User-Id` from JWT `sub` (best effort, signature verification TODO).

## Run

`mvn -DskipTests spring-boot:run`

