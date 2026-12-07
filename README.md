 # Notification Service

## Overview
The Notification Service is a microservice responsible for handling all types of notifications in the MDT Labs platform. It provides capabilities for sending emails, SMS, and other types of notifications through various channels including Twilio, AWS SNS, and Digimiles. The service is designed to be scalable, reliable, and supports multiple notification providers.

## Technologies Used
- Java 21
- Spring Boot 3.2.0
- Spring Cloud 2023.0.0
- PostgreSQL
- Redis
- Thymeleaf (for email templates)
- Twilio SDK 7.1.0
- AWS SDK
- Spring WebSocket
- Spring Messaging
- ShedLock (for distributed scheduling)
- SpringDoc OpenAPI (Swagger)
- JUnit 5
- JaCoCo (Code Coverage)

## Prerequisites
- Java 21 or higher
- Maven 3.6.x or higher
- PostgreSQL database
- Redis server
- SMTP server for email notifications
- Twilio account (for SMS via Twilio)
- AWS account (for SMS via SNS)
- Digimiles account (for SMS via Digimiles)

## Project Structure
```
notification-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mdtlabs/coreplatform/notificationservice/
│   │   │       ├── controller/     # REST API endpoints
│   │   │       │   ├── EmailController.java
│   │   │       │   ├── SmsController.java
│   │   │       │   └── NotificationController.java
│   │   │       ├── service/        # Business logic
│   │   │       ├── repository/     # Data access layer
│   │   │       ├── message/        # Message handling
│   │   │       ├── scheduler/      # Scheduled tasks
│   │   │       ├── NotificationServiceMain.java
│   │   │       └── SecurityConfiguration.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── error_messages.properties
│   │       ├── success_messages.properties
│   │       ├── logback-spring.xml
│   │       └── keys/
│   └── test/                       # Test cases
└── pom.xml
```

## Setup & Build Instructions

1. Clone the repository
2. Navigate to the notification-service directory
3. Build the project:
```bash
mvn clean install
```

## Configuration
The service requires the following environment variables:

### Database
- DATABASE_URL
- DATABASE_USERNAME
- DATABASE_PASSWORD

### Redis
- REDIS_HOST
- REDIS_PORT

### Email Configuration
- MAIL_FROM
- MAIL_HOST
- MAIL_PORT
- MAIL_USER
- MAIL_PASSWORD
- MAIL_SEND

### SMS Configuration
#### Twilio
- TWILIO_ACCOUNT_SID
- TWILIO_AUTH_TOKEN
- TWILIO_FROM_PHONENO
- ENABLE_SMS_NOTIFICATION_TWILIO

#### AWS SNS
- AWS_ACCESS_KEY
- AWS_SECRET_KEY
- AWS_REGION
- ENABLE_SMS_NOTIFICATION_SNS

#### Digimiles
- DIGIMILES_SMS_URL
- DIGIMILES_SMS_USERNAME
- DIGIMILES_SMS_PASSWORD
- DIGIMILES_SMS_TYPE
- DIGIMILES_SMS_DLR
- DIGIMILES_SMS_SENDER
- ENABLE_SMS_NOTIFICATION_DIGIMILES

### Scheduler Configuration
- SHEDLOCK_SMS_START
- SHEDLOCK_SMS_STOP
- SHEDLOCK_EMAIL_START
- SHEDLOCK_EMAIL_STOP

## API Reference

### Email APIs
- POST /api/v1/email/send
  - Sends an email to specified recipients
  - Supports HTML content and attachments
  - Request body includes recipient, subject, content, and optional attachments

### SMS APIs
- POST /api/v1/sms/send
  - Sends SMS to specified phone numbers
  - Supports multiple SMS providers (Twilio, AWS SNS, Digimiles)
  - Request body includes phone number, message content, and provider preference

### Notification APIs
- POST /api/v1/notification
  - Generic notification endpoint
  - Supports multiple notification types
  - Handles both email and SMS notifications in a single request

## Integration Points
- PostgreSQL database for storing notification records
- Redis for caching and distributed locking
- SMTP server for email delivery
- Multiple SMS providers:
  - Twilio
  - AWS SNS
  - Digimiles
- WebSocket for real-time notifications
- Common Service for shared components

## Testing
The project uses JUnit 5 for testing and JaCoCo for code coverage.

To run tests:
```bash
mvn test
```

To generate code coverage report:
```bash
mvn verify
```

## Security
- JWT-based authentication
- Spring Security integration
- Role-based access control
- Secure key storage
- Public/Private key pair for encryption

## Scheduler Configuration
The service includes schedulers for:
- Email notifications (every 59 seconds)
- SMS notifications (every 30 seconds)
- Uses ShedLock for distributed scheduling to prevent duplicate processing

## Logging
- Logback configuration for structured logging
- Log rotation with max history of 30 days
- Total size cap of 3GB
- Separate console and file patterns
- Log file location: ./log/SpiceApplicationLog.log

## Contributing

Contributions are welcome. Please read [CONTRIBUTING.md](CONTRIBUTING.md) first; commits are signed off under the DCO.
1. Follow the existing code style
2. Write unit tests for new features
3. Update documentation as needed
4. Ensure all tests pass before submitting PR
5. Maintain code coverage standards

## License

Licensed under the Apache License, Version 2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).

## Training pipeline build test (UHIS-3553)
Test-only note added directly on uhis-training to exercise the feature/hotfix build path of the training pipeline (MODE=build: build, push training-<sha7>-<ts>, auto-deploy). No code change.
