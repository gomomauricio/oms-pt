# 🚀 Order Management System (OMS)

> Proyecto desarrollado con fines educativos y de portafolio para demostrar buenas prácticas de desarrollo Backend utilizando Java, Spring Boot, Apache Kafka, CQRS, MongoDB y Arquitectura basada en Eventos.

---

# 📌 Descripción

Order Management System (OMS) es una aplicación que simula el flujo completo de creación de órdenes de compra.

El proyecto está construido utilizando una arquitectura moderna basada en eventos, separando las operaciones de escritura y lectura mediante **CQRS** e integrando **Apache Kafka + Avro + Schema Registry** para la comunicación entre servicios.

Este proyecto tiene como objetivo demostrar conocimientos aplicables a proyectos empresariales.

---

# 🏗 Arquitectura

```
                   REST API
                      │
                      ▼
              Order Controller
                      │
                      ▼
             Order Command Service
                      │
         ┌────────────┴────────────┐
         ▼                         ▼
   MongoDB (Write)         Kafka Producer
                                   │
                                   ▼
                           order-created
                                   │
                          Kafka Consumer
                                   │
                                   ▼
                     Order View Repository
                          MongoDB (Read)
```

---

# 🛠 Tecnologías

- Java 17
- Spring Boot
- Spring Data MongoDB
- Spring Web
- Apache Kafka
- Apache Avro
- Confluent Schema Registry
- CQRS
- Docker
- Maven
- Swagger / OpenAPI
- JUnit 5
- Mockito

---

# 📂 Estructura

```
src
├── controller
├── service
├── repository
├── model
├── dto
├── events
├── kafka
├── config
└── exception
```

---

# ✨ Características

✔ Creación de órdenes

✔ Persistencia en MongoDB

✔ Publicación de eventos en Kafka

✔ Serialización mediante Avro

✔ Validación de esquemas mediante Schema Registry

✔ Separación Command / Query (CQRS)

✔ API REST documentada con Swagger

✔ Pruebas unitarias

---

# 🔄 Flujo del sistema

1. El cliente envía una solicitud REST.
2. Se valida la información.
3. La orden se guarda en MongoDB.
4. Se publica un evento `OrderCreated`.
5. Kafka distribuye el evento.
6. Un consumidor actualiza el modelo de lectura.

---

# 📦 Eventos

Actualmente el sistema publica:

```
OrderCreatedEvent
```

Ejemplo:

```json
{
  "orderId":"ORD-1001",
  "customer":"Mauricio",
  "total":1500.50
}
```

---

# 🧱 Patrones implementados

- Repository
- Dependency Injection
- CQRS
- Event Driven Architecture
- DTO
- Service Layer
- Producer / Consumer
- Exception Handling

---

# 🚀 Ejecutar el proyecto

## Clonar

```bash
git clone  https://github.com/gomomauricio/oms-pt.git
```

---

## Levantar infraestructura

```bash
docker compose up -d
```

Servicios incluidos:

- Kafka
- Schema Registry
- MongoDB

---

## Ejecutar

```bash
mvn spring-boot:run
```

---

# 📖 Swagger

```
http://localhost:8080/swagger-ui.html
```

---

# 🧪 Pruebas

```bash
mvn test
```

---

# 📚 Aprendizajes

Durante el desarrollo de este proyecto se aplicaron conceptos como:

- Arquitectura basada en eventos
- Comunicación asíncrona
- Apache Kafka
- Avro Serialization
- Schema Evolution
- CQRS
- MongoDB
- Docker
- Testing con Mockito

---

# 🚧 Próximas mejoras

- [ ] Spring Security + JWT
- [ ] Docker Compose completo
- [ ] Kubernetes
- [ ] Observabilidad (Zipkin / Prometheus / Grafana)
- [ ] Resiliencia con Retry y Dead Letter Topics
- [ ] Kafka Streams
- [ ] Integración con PostgreSQL
- [ ] Testcontainers
- [ ] GitHub Actions CI/CD

---

# 👨‍💻 Autor

**Mauricio González Mondragón**

Java Backend Developer

Especializado en:

- Java
- Spring Boot
- Kafka
- MongoDB
- Docker
- REST APIs
 
[LinkedIn](https://www.linkedin.com/in/mauriciogm/)
 
[GitHub](https://github.com/gomomauricio/)

---

 