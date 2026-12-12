# ORM Demo - Java 17, JPA, Hibernate, and H2

A small runnable example demonstrating Object Relational Mapping in Java.

## Demonstrates
- Mapping the `Employee` Java class to the `employee` table with JPA annotations.
- Primary-key generation and column constraints.
- CRUD: create, read, update, and delete.
- JPQL query using a named parameter.
- Transaction commit and rollback.
- Automatic change tracking for managed entities.

## Technologies
- Java 17
- Jakarta Persistence (JPA)
- Hibernate ORM 6.6.4.Final
- H2 in-memory database
- Maven

## Run
Requires JDK 17+ and Maven. From the project root:

```bash
mvn clean compile
mvn exec:java
```

Hibernate creates the table at startup and drops it at shutdown. H2 runs in memory; no database installation is required.

## Key concepts
- `@Entity`: marks a persistent Java class.
- `@Table`: specifies the database table.
- `@Id` and `@GeneratedValue`: identify and generate the primary key.
- `@Column`: configures column mapping and constraints.
- `persist()`: inserts a new entity.
- `find()`: retrieves an entity by primary key.
- Managed entity changes are detected and synchronized at transaction commit.
- `remove()`: deletes an entity.
- JPQL queries entity names and properties rather than SQL table and column names.

This is a teaching example. Production applications should externalize database credentials, use schema migrations, validate inputs, and review transaction boundaries and generated SQL.
