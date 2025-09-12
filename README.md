# Javers Audit Demo

A Spring Boot application demonstrating automatic audit trail implementation using Javers framework. Track every database change with zero boilerplate code.

## Features

- **Automatic Change Tracking**: Every CRUD operation is automatically audited
- **Field-Level Granularity**: Track changes at individual field level with before/after values
- **Query by Entity**: Fetch audit history for specific entity classes or properties
- **Query by ID**: Get complete change history for individual accounts
- **Web Interface**: Clean UI to browse audit trails and change history
- **Zero Configuration**: Just add one annotation to enable auditing

## Tech Stack

- **Java 17**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **Javers 7.8.4** - Audit framework
- **H2 Database** - In-memory database
- **Thymeleaf** - Template engine
- **Materialize CSS** - UI framework
- **Maven** - Build tool

## Quick Start

1. **Clone the repository**
   ```bash
   git clone https://github.com/sharifrahim/javers-audit.git
   cd javers-audit
   ```

2. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Access the application**
   - Main app: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console

## How It Works

### Enable Auditing
Simply add `@JaversSpringDataAuditable` to your repository:

```java
@Repository
@JaversSpringDataAuditable
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByEmail(String email);
}
```

### Configuration
Minimal configuration required:

```java
@Configuration
public class JaversConfig {
    @Bean
    public AuthorProvider authorProvider() {
        return () -> "system"; // Replace with SecurityContext for real user tracking
    }
}
```

### Query Audit Data
```java
// Get all changes for Account class
List<Change> changes = javers.findChanges(QueryBuilder.byClass(Account.class).build());

// Get changes for specific account
List<Change> accountChanges = javers.findChanges(
    QueryBuilder.byInstanceId(accountId, Account.class).build()
);

// Get changes by property
List<Change> emailChanges = javers.findChanges(
    QueryBuilder.byClass(Account.class).withChangedProperty("email").build()
);
```

## API Endpoints

- `GET /` - Account management page
- `GET /accounts/new` - Create new account form
- `POST /accounts` - Save account
- `GET /accounts/{id}/edit` - Edit account form
- `POST /accounts/{id}` - Update account
- `GET /audit` - Audit history page
- `GET /audit/email-changes` - View all email modifications
- `GET /audit/history/{email}` - Get audit history for specific email

## Screenshots

### Account Management
Create and manage accounts with automatic audit trail capture.

### Audit History
View detailed change history with before/after comparisons:
- Change type (INITIAL, UPDATE, DELETE)
- Commit timestamps
- Field-level changes
- Author information

### Email Change Tracking
Specialized view to track email modifications across all accounts.

## Project Structure

```
src/
├── main/java/com/example/javersdemo/
│   ├── JaversDemoApplication.java          # Main application class
│   ├── config/JaversConfig.java            # Javers configuration
│   ├── controller/
│   │   ├── AccountController.java          # Account CRUD operations
│   │   └── AuditController.java            # Audit query endpoints
│   ├── model/Account.java                  # Account entity
│   ├── repository/AccountRepository.java   # Data access layer
│   └── service/AccountService.java         # Business logic
├── main/resources/
│   ├── templates/                          # Thymeleaf templates
│   │   ├── accounts.html                   # Account management UI
│   │   └── audit.html                      # Audit history UI
│   └── application.properties              # Configuration
└── test/                                   # Unit tests
```

## Use Cases

- **Compliance**: Meet regulatory requirements for data change tracking
- **Security**: Monitor unauthorized data modifications
- **Debugging**: Trace data corruption or unexpected changes
- **Business Intelligence**: Analyze user behavior and data patterns
- **Audit Trails**: Maintain complete history for financial or legal requirements

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.