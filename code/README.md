# Interview practice code

The guide contains the full questions, approaches, assumptions, complexity and edge cases. This folder supplies source files so you can practice without copying from the PDF.

## Runnable core exercises

With an installed JDK, compile `InterviewSolutions.java` and `OutputQuestions.java`, then run their main methods:

```sh
javac InterviewSolutions.java OutputQuestions.java
java InterviewSolutions
java OutputQuestions
```

The source uses Java 8-compatible syntax and APIs. It was compiled using source/target 8 settings and run on JDK 21; a Java 8 runtime itself was not available for verification. The core suite passed 73 explicit checks, including concurrent transfers and deadline behavior. This demonstrates those examples, not a proof that arbitrary concurrent systems are race-free.

With Node.js supporting ECMAScript modules:

```sh
node debounce.test.mjs
```

`SqlExercises.sql` has self-contained sample tables and K16-K18 queries. Those result semantics were checked with SQLite window functions. Use a fresh practice database; the file creates named tables. PostgreSQL performance and transaction semantics require PostgreSQL validation.

## Integration templates

`OrderApi.java`, `SecurityConfig.java`, and `order_schema_postgres.sql` form a Java 17 / Spring Boot 3 teaching example. Add a Boot application class in package `interview`, configure PostgreSQL, issuer and audience, and use your team's supported dependency BOM. Required starters include web, validation, JDBC, security and OAuth2 resource server, plus the PostgreSQL driver. These files are not a complete deployed application. The order GET endpoint and outbox relay are design exercises, not implemented endpoints.

The idempotency SQL is PostgreSQL-specific. It relies on READ COMMITTED and one transaction containing claim, business data, response and outbox. Configure lock/statement deadlines and appropriate business authorization, catalog validation, retention and migrations before production use. Request hashing is canonical only for the deliberately small validated request shape shown.

`AwsUploadSupport.java` requires AWS SDK for Java v2 `s3`, managed through an approved SDK BOM. Reuse it as an application-level component, then close it at shutdown. Use a workload role with correct S3 and KMS permissions. Authorize the tenant before invoking it. Presigned headers must be honored; the browser supplies restricted headers such as Host itself. It does not perform document scanning or full workflow management.

`QueueBatchHandler.java` requires `aws-lambda-java-core` and `aws-lambda-java-events`. A deployment wrapper or dependency-injection runtime must construct it with a real transactional Processor. Configure ReportBatchItemFailures on the event source mapping. No no-argument handler is supplied that silently claims to complete business work. The standard and FIFO failure behaviors are selected explicitly.

`ProductSearch.tsx` and `OrderForm.tsx` require a React/TypeScript application with DOM typings. ProductSearch assumes a same-origin authenticated API or BFF. OrderForm illustrates an in-memory access token supplied by an identity integration and matches the bearer-token order API template. They intentionally illustrate different authentication integration points. Never hard-code a real access token. A production order UI must persist or recover the idempotency key across reloads and distinguish a deliberate new order from retrying an uncertain old one.

`inventory_postgres.sql` uses named parameter placeholders for a JDBC template or similar binding layer. It prevents overselling in one conditional update but needs an idempotency guard for repeated business requests. Do not run it in an unrelated or production schema.

The Spring, AWS, PostgreSQL-specific transaction and React templates were reviewed as teaching code but were not compiled or run against their real dependencies or cloud services in this environment. No AWS resources were created and no cloud operations were executed.
