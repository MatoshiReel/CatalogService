## CatalogService - catalog of movies with smart search in the Reel app.
One of the microservices of the server-side Reel app, 
which provides access to a wide catalog of movies for authorized users 
with fast, smart search by name and description.
It also provides an endpoint for pushing new movies to the database for authorized clients with the ADMIN role.

The following security measures are implemented:
- Storing sensitive configuration data in an env;
- All project dependencies have been audited and cleared of vulnerabilities listed in the KEV (Known Exploited Vulnerabilities) catalog.
- This microservice operates within an internal network and is not directly exposed to external clients.
  All external communication is routed through the API Gateway service, where TLS termination is enforced to ensure secure data transmission.
- Some routes of this microservice are accessible only to authorized clients with the ADMIN role, with access control enforced in the GatewayService.

*** 

## Table of contents
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
    - [Internal Structure](#internal-structure)
    - [Environment Variables](#environment-variables)
    - [External Dependencies](#external-dependencies)
    - [Diagram](#diagram)
- [Database Schema](#database-schema)
- [Installation](#installation)
- [Usage](#usage)
- [Developer Notes](#developer-notes)
- [LICENSE](#license)

## Tech Stack

1. **Web**
    - **Spring Boot Devtools** - Microservice quick start and autoconfiguration
    - **Spring Boot Web** - REST API development
    - **Gson** - DTO serialization and deserialization
2. **DataBase Connection**
    - **Spring Boot Data JPA** - connection to the major SQL database
    - **PostgreSQL Driver**
    - **Spring Boot Data ElasticSearch** - connection to Elasticsearch
3. **Logging**
    - **Logback** - logging framework
4. **API Documentation**
    - **SpringDoc OpenAPI** - automating generation of API documentation
5. **Testing**
    - **JUnit5** - Unit testing and integration tests startup
    - **Hamcrest** - simple result assertions
    - **REST Assured** - API testing
    - **H2** - in-memory database for testing
6. **Development Productivity**
    - **Lombok plugin** - autogeneration routine code

[Back to table of contents](#table-of-contents)

## Architecture

### Internal Structure
This microservice follows the architecture pattern CSR (Controller-Service-Repository)
with layered structure:
- **Controller** - handles HTTP requests and responses
- **Service** - contains business logic
- **Repository** - manages data persistence
- **Entity** - represents database entities
- **DTO** - represents data transfer objects
- **Mapper** - maps between DTOs and Entities
- **Document** - represents Elasticsearch documents
- **Config** - contains Spring configuration classes

<img src="src/main/resources/static/module-structure.png" alt="module-structure" width="300">

### Environment Variables
- **SQL Database connection**
    - **DB_DRIVER** - e.g., `org.postgresql.Driver` (PostgreSQL) or `org.h2.Driver` (H2)
    - **DB_URL** - database connection url
    - **DB_USERNAME** - database username
    - **DB_PASSWORD** - database password
- **Elasticsearch connection**
    - **ES_URL** - connection URL, e.g., `localhost:9200`
    - **ES_SSL_FINGERPRINT** - SHA-256 fingerprint of the SSL certificate
    - **ES_USERNAME** - username
    - **ES_PASSWORD** - password
- **Logging**
    - **LOG_PATH** - path to the directory for log files

### External Dependencies

- **PostgreSQL** - primary data storage
- **ElasticSearch** - smart search

### Diagram

<img src="src/main/resources/static/microservice-architecture.png" alt="microservice-architecture" width="400">

[Back to table of contents](#table-of-contents)

## Database Schema

### PostgreSQL

<img src="src/main/resources/static/postgres-schema.png" alt="postgres-schema" width="600">

### Elasticsearch

<img src="src/main/resources/static/elasticsearch-schema.png" alt="elasticsearch-schema" width="200">

[Back to table of contents](#table-of-contents)

## Installation

in progress

[Back to table of contents](#table-of-contents)

## Usage

After starting the microservice, the API documentation is available at:
http://localhost:8091/swagger-ui.html

Or, after starting the microservice, you can download OpenAPI specification in YAML format from:
http://localhost:8091/v3/api-docs.yaml

[Back to table of contents](#table-of-contents)

## Developer Notes

If you are a developer working on this microservice, follow the guidelines below:

1. Follow a consistent code style and adhere to the "code-is-documentation" principle.
2. After adding, modifying or removing code, make sure to review and update:
    - Javadocs
    - Unit tests
3. After adding, modifying or removing code in the controller layer, make sure to review and update:
    - API documentation
    - API tests
    - Check for known vulnerabilities
4. Commit your changes to the local git repository with a short description message for it
5. Keep the README.md file up to date and updating after code working

[Back to table of contents](#table-of-contents)

## LICENSE

This code is licensed under the GNU AGPLv3 License – see the LICENSE file for details.

[Back to table of contents](#table-of-contents)
