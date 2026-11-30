# Full Stack Java Developer Interview Questions

273 questions. Original question IDs and priority markers are retained from the PDF.

## Core Java

- **J01** \*\* What are the OOP principles and where do they help
- **J02** \*\* Overloading versus overriding and static method hiding
- **J03** Interface versus abstract class
- **J04** \*\* Explain equals and hashCode together
- **J05** \*\* Why is String immutable and what is the string pool
- **J06** \*\* How do you make a class immutable
- **J07** \*\* Checked and unchecked exceptions and exception design
- **J08** \*\* Explain try with resources and suppressed exceptions
- **J09** final versus finally versus finalize
- **J10** Is Java pass by reference
- **J11** \*\* Explain SOLID using a service example
- **J12** Which design patterns are most relevant here
- **J13** \*\* How would you implement a singleton safely
- **J14** Serialization and Externalizable
- **J15** BigDecimal versus double for money
- **J16** Dates time zones and daylight saving
- **J17** Java 8 features and later additions
- **J18** Class loading reflection and annotations

## Collections generics and streams

- **C01** \*\* How does HashMap work internally
- **C02** \*\* HashMap versus ConcurrentHashMap
- **C03** \*\* ArrayList versus LinkedList
- **C04** Set implementations and sorted collections
- **C05** \*\* Comparable versus Comparator
- **C06** \*\* Fail fast versus snapshot versus weakly consistent iteration
- **C07** When should you use CopyOnWriteArrayList
- **C08** Generics type erasure and PECS
- **C09** \*\* Stream versus collection and lazy evaluation
- **C10** \*\* map versus flatMap
- **C11** reduce versus collect
- **C12** \*\* groupingBy and toMap with duplicate keys
- **C13** Optional and common misuse
- **C14** \*\* When can parallelStream hurt
- **C15** PriorityQueue and top K
- **C16** How do you select a collection under load

## Concurrency and thread safety

- **T01** \*\* Process thread and thread lifecycle
- **T02** \*\* Race condition visibility atomicity and happens before
- **T03** \*\* volatile versus synchronized versus AtomicInteger
- **T04** \*\* What does synchronized lock
- **T05** ReentrantLock versus synchronized
- **T06** \*\* wait notify sleep and condition loops
- **T07** \*\* Diagnose and prevent deadlock
- **T08** Thread confinement immutability and safe publication
- **T09** \*\* How does a thread pool work and how do you size it
- **T10** \*\* execute versus submit and executor shutdown
- **T11** Rejection backpressure and bounded queues
- **T12** \*\* CompletableFuture composition and failure handling
- **T13** Cancellation interruption and lost interrupts
- **T14** CountDownLatch CyclicBarrier and Semaphore
- **T15** BlockingQueue producer consumer
- **T16** Atomic operations CAS and LongAdder
- **T17** ThreadLocal and context propagation
- **T18** Virtual threads and platform threads
- **T19** Concurrent collections do not make a workflow atomic
- **T20** How do you test concurrent code

## JVM memory and performance

- **M01** \*\* Explain JVM memory areas
- **M02** How does garbage collection decide what is live
- **M03** \*\* Compare garbage collectors and GC tuning
- **M04** \*\* How do you investigate a memory leak
- **M05** \*\* High CPU versus low CPU with slow requests
- **M06** Heap dump versus thread dump versus JFR
- **M07** OutOfMemoryError versus StackOverflowError
- **M08** Strong weak soft and phantom references
- **M09** JIT warmup escape analysis and benchmarking
- **M10** How do you tune an API systematically
- **M11** Useful diagnostic commands
- **M12** Cache stampedes allocation and performance traps

## Spring Framework and Spring Boot

- **B01** \*\* Spring versus Spring Boot
- **B02** \*\* How does dependency injection work and why constructor injection
- **B03** \*\* What does SpringBootApplication do
- **B04** Bean lifecycle scopes and singleton safety
- **B05** Component Service Repository and Bean
- **B06** Circular dependencies and configuration problems
- **B07** \*\* How does Transactional work and why can it do nothing
- **B08** \*\* Rollback rules propagation and isolation
- **B09** Read only transactions and transaction boundaries
- **B10** \*\* Describe the Spring MVC request lifecycle
- **B11** Validation DTOs and global exception handling
- **B12** Configuration profiles and secrets
- **B13** \*\* Actuator health readiness and metrics
- **B14** AOP proxy types and common limitations
- **B15** Async scheduling and context
- **B16** Spring MVC versus WebFlux
- **B17** Spring caching and cache correctness
- **B18** How do you organize and test a Boot service

## REST APIs and application security

- **A01** \*\* What makes an API RESTful
- **A02** \*\* GET POST PUT PATCH DELETE and idempotency
- **A03** Status codes and error contracts
- **A04** Pagination filtering sorting and versioning
- **A05** \*\* How do you implement an idempotent create API
- **A06** Optimistic concurrency with ETag and If Match
- **A07** API timeouts retries and cancellation
- **A08** Authentication versus authorization OAuth and OIDC
- **A09** JWT advantages limits and validation
- **A10** \*\* How do you secure a Spring Boot REST API
- **A11** CORS versus CSRF
- **A12** SQL injection XSS SSRF and mass assignment
- **A13** Rate limiting and abuse protection
- **A14** File upload API security
- **A15** Service to service security
- **A16** API documentation compatibility and testing

## Microservices and distributed systems

- **E01** \*\* Monolith versus microservices
- **E02** \*\* How do you choose microservice boundaries
- **E03** \*\* Synchronous versus asynchronous communication
- **E04** \*\* Circuit breaker retry timeout and bulkhead
- **E05** Distributed transactions and sagas
- **E06** \*\* What problem does the transactional outbox solve
- **E07** Consumer idempotency and the inbox pattern
- **E08** Ordering and versioned events
- **E09** Event schema evolution and event versus command
- **E10** CAP and consistency in practical terms
- **E11** Discovery gateways and backend for frontend
- **E12** Distributed tracing and correlation
- **E13** Caching and consistency across services
- **E14** Deployment compatibility and strangler migration
- **E15** Design for failures beyond the happy path

## AWS S3 IAM and KMS

- **W01** \*\* What is S3 and how would a Java service use it
- **W02** S3 consistency versioning lifecycle and deletion
- **W03** \*\* IAM user role policy and least privilege
- **W04** Identity policy versus bucket policy and explicit deny
- **W05** S3 resource ARNs and policy conditions
- **W06** \*\* SSE S3 versus SSE KMS and envelope encryption
- **W07** KMS key policy grants rotation and region
- **W08** \*\* What is a presigned URL and what can go wrong
- **W09** JD A service gets S3 AccessDenied with SSE KMS how do you debug it
- **W10** Public access object ownership and ACLs
- **W11** Multipart upload checksums and large files
- **W12** Cross account S3 and KMS access
- **W13** VPC endpoints and private AWS access
- **W14** S3 events duplicates and recursive workflows
- **W15** Secure storage architecture checklist as an interview answer

## AWS Lambda and the Java SDK

- **L01** \*\* When would you choose Lambda over a container service
- **L02** \*\* What causes a cold start and how do you reduce it
- **L03** Java handler lifecycle and reusable state
- **L04** \*\* Reserved versus provisioned concurrency
- **L05** Invocation modes and retry ownership
- **L06** Lambda networking and database connections
- **L07** Memory timeout packaging and cost tuning
- **L08** \*\* AWS SDK credentials and client reuse
- **L09** \*\* SDK timeouts retries and exception handling
- **L10** Sync versus async SDK and streaming
- **L11** Lambda security and operational visibility
- **L12** JD How do you make a Java Lambda production ready

## SQS SNS and event processing

- **Q01** \*\* SQS versus SNS and when to combine them
- **Q02** \*\* Standard versus FIFO queues
- **Q03** \*\* What is visibility timeout
- **Q04** Long polling batching and receipt handles
- **Q05** \*\* How do you prevent duplicate business processing
- **Q06** Dead letter queues redrive and poison messages
- **Q07** SNS filters permissions and delivery failures
- **Q08** \*\* One record in a Lambda SQS batch fails what happens
- **Q09** JD How should Lambda SQS visibility and concurrency be configured
- **Q10** Queue backlog capacity and scaling
- **Q11** Retry backoff and delayed work
- **Q12** Ordering with message groups and poison records
- **Q13** EventBridge Kafka and SQS conceptual comparison
- **Q14** Message contracts and sensitive payloads

## Databases SQL and persistence

- **D01** \*\* Relational versus NoSQL database choice
- **D02** \*\* How does an index help and when can it hurt
- **D03** \*\* How do you investigate a slow query
- **D04** \*\* ACID and isolation anomalies
- **D05** \*\* Optimistic versus pessimistic locking
- **D06** \*\* What causes the Hibernate N plus one problem
- **D07** Persistence context dirty checking and lazy loading
- **D08** Connection pool sizing and leaks
- **D09** Joins WHERE HAVING and NULL
- **D10** ROW NUMBER RANK DENSE RANK and ties
- **D11** Transactions with unique constraints and upserts
- **D12** DynamoDB keys indexes and consistency
- **D13** Normalization denormalization and data ownership
- **D14** Safe schema migrations and operational queries

## JavaScript TypeScript HTML and CSS

- **F01** \*\* var let const scope and closures
- **F02** \*\* Event loop promises and async await
- **F03** Equality truthiness and object identity
- **F04** \*\* Promise all allSettled race and any
- **F05** \*\* Debounce versus throttle
- **F06** TypeScript types interfaces unions and generics
- **F07** Shallow copy deep copy and immutable updates
- **F08** Semantic HTML accessibility and forms
- **F09** CSS box model flex grid and responsive layout
- **F10** Browser storage cookies and front-end security

## React in depth

- **R01** \*\* Components JSX props and state
- **R02** \*\* Rendering reconciliation and keys
- **R03** \*\* How do state updates and batching work
- **R04** \*\* When should you use useEffect
- **R05** \*\* What are stale closures and how do you fix them
- **R06** Why does an Effect run twice in development
- **R07** useRef versus useState
- **R08** \*\* Controlled versus uncontrolled inputs
- **R09** \*\* useMemo useCallback and memo
- **R10** Context reducer Redux and server state
- **R11** \*\* Fetching data without stale response bugs
- **R12** \*\* Custom Hooks and the rules of Hooks
- **R13** Error boundaries and asynchronous errors
- **R14** Routing lazy loading and Suspense
- **R15** Performance of large tables and lists
- **R16** Optimistic updates and failure recovery
- **R17** React security token handling and protected data
- **R18** Testing React behavior
- **R19** Server rendering hydration and server components
- **R20** \*\* How would you structure a React enterprise application

## Angular comparison for a React focused interview

- **G01** Angular versus React and AngularJS
- **G02** Components templates dependency injection and standalone structure
- **G03** Observables promises and HTTP cancellation
- **G04** Signals change detection and immutable updates
- **G05** Reactive forms interceptors and route guards

## Testing DevOps Docker and Kubernetes

- **V01** JD Unit integration contract and end to end tests
- **V02** JUnit Mockito and meaningful mocking
- **V03** JD How do you test a Spring service and REST endpoint
- **V04** Testcontainers and cloud test doubles
- **V05** Load stress soak and resilience tests
- **V06** JD Describe a CI CD pipeline for this application
- **V07** Docker image and JVM container practices
- **V08** Kubernetes Deployment Service ConfigMap and Secret
- **V09** JD Liveness readiness startup probes and graceful shutdown
- **V10** Autoscaling resource limits and bottlenecks
- **V11** Git branching conflicts and release hygiene
- **V12** Agile estimation and definition of done

## Production incident scenarios

- **P01** JD A service suddenly returns many errors what do you do first
- **P02** \*\* API latency rises but CPU is low how do you investigate
- **P03** \*\* CPU is near maximum with frequent GC what do you do
- **P04** JD A pod is OOMKilled while heap charts look normal
- **P05** JD SQS backlog grows but workers appear healthy
- **P06** JD The same payment is processed twice
- **P07** JD Lambda suddenly gets AccessDenied after a deployment
- **P08** JD A database connection pool is exhausted
- **P09** JD A React search page shows results for the wrong query
- **P10** CloudWatch logs metrics and traces in one investigation
- **P11** Root cause analysis versus blame or symptoms
- **P12** On call tradeoffs and safe mitigation

## System design questions

- **S01** JD Design a secure document upload and processing platform
- **S02** \*\* Design an order workflow with inventory and payment
- **S03** JD Design asynchronous report generation
- **S04** \*\* Design a notification system with email SMS and push
- **S05** JD Design a React dashboard with a Spring aggregation API
- **S06** JD Design a safe account transfer service

## Coding questions

- **K01** \*\* Find the first nonrepeating character
- **K02** \*\* Find two indices whose values sum to a target
- **K03** \*\* Longest substring without repeated characters
- **K04** \*\* Sort employees deduplicate group and find second salary
- **K05** \*\* Build an immutable class containing Date and List
- **K06** \*\* Merge overlapping intervals
- **K07** Validate balanced brackets
- **K08** \*\* Detect a linked list cycle and reverse a list
- **K09** Find the first target occurrence in a sorted array
- **K10** \*\* Implement an LRU cache
- **K11** Return the top K most frequent integers
- **K12** \*\* Implement a bounded producer consumer pipeline
- **K13** \*\* Transfer money between two in memory accounts without deadlock
- **K14** \*\* Call two independent services concurrently with a timeout
- **K15** JD Implement a thread safe token bucket
- **K16** \*\* Write SQL for third distinct salary and top salaries per department
- **K17** \*\* Select the latest event for each order
- **K18** \*\* Aggregate paid sales while keeping customers with no orders
- **K19** JD Implement a validated idempotent Spring Boot create endpoint
- **K20** JD Use AWS SDK v2 for encrypted S3 upload and presigning
- **K21** JD Implement Lambda SQS partial batch failure handling
- **K22** \*\* Build React search with debounce and stale response protection
- **K23** \*\* Implement debounce in JavaScript
- **K24** \*\* Build a controlled order form with safe retry behavior
- **K25** \*\* Predict these Java outputs and explain the traps
- **K26** JD Prevent overselling and write an event atomically in SQL
- **K27** Traverse a binary tree level by level
- **K28** \*\* Find the longest palindromic substring
- **K29** Find the minimum number of coins for an amount
- **K30** Order tasks with dependencies and detect a cycle

## Project and final round questions

- **H01** \*\* Tell me about yourself
- **H02** \*\* Walk me through your current architecture
- **H03** \*\* Describe a difficult production incident
- **H04** Why CGI and this role
- **H05** A design disagreement with a teammate
- **H06** Ownership under an unrealistic deadline
- **H07** What if you do not know an answer
- **H08** What questions should you ask the interviewer
