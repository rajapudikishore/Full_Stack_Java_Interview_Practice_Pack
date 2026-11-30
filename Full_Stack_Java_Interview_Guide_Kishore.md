# Full Stack Java Developer Interview Guide

Prepared for Kishore Chandra Rajapudi

CGI role preparation with React emphasis

Interview date December 7 2026

Research checked November 29 2026 Central time

This guide covers the supplied job description: Java, Spring Boot, REST, microservices, AWS storage and security, Lambda, SQS and SNS, databases, React, production support, testing, design, and coding. Use it to explain decisions and solve follow-up problems, rather than memorize scripts. No finite guide can contain every question an interviewer might invent; this is a broad question bank organized around the role and its likely follow-up paths.

The technical examples are teaching examples, not claims about systems you personally built. Replace example outcomes with your real experience. Java algorithm solutions use Java 8-compatible syntax unless labeled otherwise. Framework examples use Java 17 and Spring Boot 3 conventions with AWS SDK for Java v2. These are explicit teaching baselines, not an assertion about CGI's actual versions or the newest releases. Confirm the client's versions before discussing migration details. React examples use function components and Hooks. Angular receives a shorter comparison section because you selected React.

## How to use this guide

Literal ** before a question means a high-priority question from a topic that recurred across at least two independent interview-preparation or candidate-report websites reviewed. It is a qualitative study signal, not a measured probability or verified CGI question bank. The research matrix in the references explains the source families. JD beside a question marks an additional priority because the job explicitly emphasizes it; it does not claim web frequency. Unmarked questions build depth and follow-up readiness.

For each question, first give a 30 to 60 second answer. Then add the mechanism, a concrete example, and a tradeoff. For scenarios, state what you would measure before proposing a fix. For code, clarify inputs, describe an approach, implement it, test edge cases, and state time and space complexity. For design, clarify scale, contracts, state ownership, failure behavior, security, and observability before naming services.

Question identifiers are stable: J Java, C collections, T threads, M JVM, B Spring Boot, A APIs, E distributed systems, W AWS security and storage, L Lambda and SDK, Q queues, D data, F browser fundamentals, R React, G Angular, V verification and delivery, P production, S system design, K coding, H experience. Use PDF bookmarks and the contents page to navigate.

## Your preparation schedule

Assumption: about three focused hours daily, November 30 through December 6. If you have less time, do the starred questions, the scenario named each day, and one coding problem. Spend roughly half your time answering aloud or coding without looking at the solution.

| Date | Main study work | Practice deliverable |
| --- | --- | --- |
| Mon Nov 30 | J and C; equals, immutability, maps, streams | K01 to K05; two minute introduction |
| Tue Dec 1 | T and M; executors, races, deadlocks, leaks | K12 to K15; explain P02 and P03 aloud |
| Wed Dec 2 | B and A; proxies, transactions, API security | K19; trace a request through your own service |
| Thu Dec 3 | W, L, Q; IAM, S3, KMS, Lambda retries | K20 and K21; draw S01 without notes |
| Fri Dec 4 | E and D; outbox, sagas, indexing, SQL | K16 to K18; defend S02 and S03 |
| Sat Dec 5 | F and R; effects, state, async UI, rendering | K22 to K24; one complete technical mock |
| Sun Dec 6 | P, V, H; weak areas and final review | Final-round mock; rehearse three true project stories |
| Mon Dec 7 | 30 minute recall only | Verify time, office instructions, ID and connection setup |

Your supplied JD says the final interview is virtual but must be attended from the local CGI office. Confirm which round is on December 7, the office address, check-in instructions, and whether CGI supplies the workstation. This guide does not assume an interview time or a change to the stated process.

## Questions to master first

Start with C01 and C02; T02, T03, T07, T09 and T12; M04 and M05; B02, B07 and B08; A02, A05 and A10; E02, E04 and E06; W03, W06 and W09; L02, L04 and L08; Q01, Q03, Q05 and Q08; D02 and D05; R02, R04, R05 and R11; P01 through P05; S01 and S02. Solve K02, K04, K06, K10, K12, K16, K19, K20, K21 and K22 from a blank editor.

## Coverage and priorities

| JD requirement | Main chapters | Highest value demonstrations |
| --- | --- | --- |
| Core Java and concurrency | J, C, T, M | Mutable map key, race fix, bounded executor, heap investigation |
| Spring and REST | B, A | Transaction proxy, idempotent API, validation, authorization |
| Microservices and events | E, Q, S | Service boundaries, outbox, duplicate handling, partial failure |
| S3 IAM KMS | W, K20, S01 | Least privilege, presigning, layered access checks |
| Lambda and SDK | L, K21 | Client reuse, timeouts, batch failures, concurrency limits |
| React full stack | F, R, K22 to K24 | Abort stale fetches, controlled form, accessible states |
| Database performance | D, K16 to K18 | Index rationale, execution plan, safe concurrent writes |
| Production support | M, P | Evidence-led diagnosis, mitigation, root cause, prevention |
| Delivery and testing | V | Meaningful tests, safe migrations, rollback, probes |

## Mock interview formats

Technical mock, 75 minutes: five minute introduction; 15 minutes on C01, T02 and B07; 15 minutes on W09 and Q08; 20 minutes implementing K06 or K12; 15 minutes on React R04 and production P02; five minutes for your questions. Treat these timings as practice design, not a prediction of CGI's schedule.

Final-round mock, 60 minutes: ten minute project walkthrough; 25 minutes designing S01; ten minutes investigating P05; ten minutes discussing H03 and H06; five minutes for questions. Ask the mock interviewer to interrupt with a duplicate delivery, network timeout, authorization failure, or tenfold traffic increase.

Score each answer from zero to three: zero cannot explain; one definition only; two correct mechanism and example; three handles failures, tradeoffs and follow-ups. Revisit low-scoring starred and JD questions first. A design answer that says only which AWS services to use is not complete.


## Core Java

### J01 ** What are the OOP principles and where do they help

Encapsulation protects invariants, abstraction exposes a useful contract, inheritance models a valid subtype, and polymorphism lets callers use that contract without knowing the implementation. A PaymentProcessor interface can have card and bank-transfer implementations; the caller requests a payment without knowing each protocol. Encapsulation means an Account validates withdrawals instead of exposing a mutable balance. Prefer composition when behavior can vary independently. Inheritance is appropriate only when the subtype can honor the parent's contract. Follow-up: replacing an implementation should not force callers to handle new illegal states or surprising exceptions.

### J02 ** Overloading versus overriding and static method hiding

Overloading uses the same method name with different parameter lists; the compiler chooses an overload using declared types. Overriding supplies subclass behavior for an inherited instance method; runtime dispatch uses the object's actual type. A static method is hidden, not dynamically overridden. Return type alone cannot distinguish overloads. An override may return a covariant reference type and cannot broaden checked exceptions. Example: Animal a = new Dog(); a.speak() invokes Dog's override, but an overloaded print(Animal) is chosen from a's declared type unless a more specific declared argument is supplied.

### J03 Interface versus abstract class

Use an interface for a capability or contract that unrelated types can implement. Use an abstract class when a closely related family needs shared state, construction rules, or partial implementation. Interfaces can have default and static methods, and newer Java versions also support private helper methods; they do not provide per-instance fields. A class can implement multiple interfaces but extend only one class. Example: RetryPolicy is a small interface; a shared audited entity base class may be reasonable, but avoid putting unrelated service logic into a large inheritance tree.

### J04 ** Explain equals and hashCode together

equals defines logical equality and must be reflexive, symmetric, transitive, consistent, and false for null. Equal objects must produce equal hash codes; unequal objects may collide. Hash-based collections first select a bucket by hash and then distinguish keys by equality. Override both together using stable identity fields. Example: two CustomerId objects with the same tenant and customer number should be equal. Avoid mutable keys: changing a field used by hashCode after insertion can make lookups fail. Entity equality needs care with generated IDs, subclasses and persistence proxies; do not blindly include every field.

### J05 ** Why is String immutable and what is the string pool

A String's character sequence cannot change after construction. Immutability makes sharing safe, supports stable map keys, and avoids callers changing values after validation. String literals and intern() use a canonical pool; new String("x") creates a separate object even though its value equals the literal. Use equals for content and == for identity. Repeated concatenation in a loop can create many intermediates; StringBuilder is normally appropriate for one-thread construction. Do not claim all concatenation is slow: compilers and runtimes optimize ordinary expressions.

### J06 ** How do you make a class immutable

Prevent externally visible mutation: use private final fields, validate constructor inputs, prevent unsafe subclassing, and defensively copy mutable inputs and outputs. final protects a reference from reassignment, not the object it points to. An unmodifiable view still reflects mutations to its backing collection; copy the collection first, and copy mutable elements when deep immutability is required. Prefer immutable elements such as Instant over Date. K05 implements this pattern. A record is concise for a data carrier on newer Java, but a record containing a mutable List is only shallowly immutable.

### J07 ** Checked and unchecked exceptions and exception design

Checked exceptions require catching or declaration; unchecked exceptions extend RuntimeException and often indicate invalid arguments or violated program assumptions. The choice should reflect whether callers can meaningfully recover and the API's conventions, not whether an error is serious. Translate infrastructure exceptions at a boundary while retaining the cause. A REST layer maps a known missing entity to 404 and an unexpected failure to a generic 500 with a trace ID. Do not catch Exception merely to log and continue with corrupted state. Catch the narrowest useful type.

### J08 ** Explain try with resources and suppressed exceptions

try with resources closes AutoCloseable resources when the block exits, including exceptional exits. Multiple resources close in reverse creation order. If the body throws and close also throws, the body's exception remains primary and the closing exception is suppressed; inspect getSuppressed when diagnosing. This is safer than a hand-written finally that accidentally masks the original error. Example: opening a file stream and buffered reader in the resource header ensures both are released. It manages resource lifetime, not transaction business semantics or successful remote completion.

### J09 final versus finally versus finalize

final restricts assignment, overriding or inheritance depending on where it appears. finally is cleanup control flow after a try block; abrupt process termination can prevent it from running. finalize was a GC-related cleanup mechanism with unpredictable execution and is deprecated for removal in modern Java. Use AutoCloseable and try with resources for deterministic cleanup. A return from finally can override an earlier return or exception, so avoid it. A final collection reference does not make the collection immutable or thread-safe.

### J10 Is Java pass by reference

Java always passes values. For an object argument, that value is a reference. A method can mutate the referenced object but assigning the parameter to a new object does not reassign the caller's variable. Example: addToList(list) can append an element, while list = new ArrayList<>() inside that method affects only its local parameter. This distinction explains defensive copies and why a swap method accepting two object references cannot swap the caller's variables. Primitive values are copied directly.

### J11 ** Explain SOLID using a service example

Single responsibility gives a class one coherent reason to change. Open/closed supports extension through stable contracts. Liskov substitution preserves the behavioral contract of subtypes. Interface segregation keeps clients from depending on unused operations. Dependency inversion makes core policy depend on abstractions rather than concrete infrastructure. For an invoice service, separate tax policy, persistence and delivery; inject their interfaces. Do not create an interface for every class automatically. The goal is understandable change boundaries, and small cohesive modules can satisfy these principles without elaborate frameworks.

### J12 Which design patterns are most relevant here

Strategy selects a pricing or retry policy. Factory chooses construction details. Builder creates objects with many optional parameters. Adapter wraps a third-party API behind your interface. Decorator adds metrics or caching around behavior. Observer supports in-process notification, while distributed events additionally need durability and delivery semantics. A singleton controls instance count; it does not make mutable state thread-safe. Explain one pattern's actual problem, implementation and cost. For example, a notification Strategy helps add email and SMS without a switch statement spreading through business code.

### J13 ** How would you implement a singleton safely

An enum singleton is concise and resists ordinary serialization duplication. An initialization-on-demand holder provides lazy initialization through JVM class initialization. Double-checked locking requires a volatile instance reference and correct synchronization; do not casually reproduce a broken version. In Spring, singleton normally means one bean instance per container and definition, not one object across all JVMs. Multiple service replicas each have their own instance. If the requirement is one execution across a cluster, use database coordination, a lease or an appropriate scheduler rather than a Java singleton.

### J14 Serialization and Externalizable

Java native serialization writes object state for Serializable classes; transient excludes a field from its default serialized form. serialVersionUID participates in compatibility checks. Externalizable gives the class explicit read/write control and has construction requirements such as a public no-argument constructor. Native deserialization of untrusted data can be dangerous and tightly couples consumers to classes. Prefer explicit interoperable formats and validated schemas for APIs and events. A JSON representation still needs size limits and validation; changing the format alone does not make arbitrary input trustworthy.

### J15 BigDecimal versus double for money

Binary floating point cannot represent many decimal fractions exactly. Use BigDecimal with a documented scale and rounding policy for decimal financial calculations. Construct it from a decimal string or BigDecimal.valueOf, not new BigDecimal(0.1) when you intend exactly one tenth. compareTo compares numerical magnitude, whereas equals also considers scale, so 1.0 and 1.00 differ under equals. Define whether rounding occurs per line or after aggregation. Currency and amount should travel together; converting everything to long cents works only when the currency's precision and limits are handled.

### J16 Dates time zones and daylight saving

Use Instant for an event on the global timeline, LocalDate for a business date, and ZonedDateTime when a regional time zone matters. A LocalDateTime without a zone may be ambiguous during a daylight-saving transition. Persist UTC instants for technical timestamps and retain the relevant business zone where needed. Use java.time rather than sharing mutable SimpleDateFormat across threads. Inject Clock to make time-dependent tests repeatable. Example: a daily report for America/Chicago should use that zone's calendar boundary, not a hard-coded UTC offset.

### J17 Java 8 features and later additions

Java 8 introduced lambdas, functional interfaces, streams, Optional, default interface methods and java.time. Later releases add features such as local variable type inference, switch expressions, records, sealed classes and virtual threads, with distinct version requirements. Explain improvements you actually used and name the version. A Java 8 client cannot compile record declarations or use Stream.toList. When migrating, assess dependencies, removed APIs, module access, runtime behavior and load tests; a successful compilation is only one checkpoint. This guide labels newer syntax where used.

### J18 Class loading reflection and annotations

Class loaders find classes; linking verifies and prepares them, and initialization executes static initialization when required. A class's identity includes its defining class loader, which explains some plugin and application-server casting problems. Reflection inspects or invokes members at runtime; frameworks use it with annotations and generated proxies. An annotation is metadata, not behavior by itself: code must interpret it, and retention controls availability. Reflective access can be restricted by modules and access rules. Avoid reflection in ordinary business logic when a normal interface is clearer.


## Collections generics and streams

### C01 ** How does HashMap work internally

A hash selects a bucket; equality identifies the key within that bucket. Collisions may be represented by a list or, under implementation-specific thresholds, a balanced tree in modern OpenJDK implementations. Inserting past a capacity threshold triggers resizing and redistribution. Expected get and put are O(1) with good hashing, not a universal guarantee. HashMap permits a null key and values, has no ordering guarantee, and is not safe for unsynchronized concurrent mutation. A good answer connects these internals to immutable keys, capacity planning and choosing ConcurrentHashMap for concurrent access. Reference [O01].

### C02 ** HashMap versus ConcurrentHashMap

ConcurrentHashMap supports concurrent operations and offers atomic per-key methods such as putIfAbsent, compute and merge. It rejects null keys and values. Ordinary get followed by put is still a compound race even if each call is thread-safe; use merge(key, 1, Integer::sum) for a frequency count. Atomicity on one key is not a transaction spanning several keys. Modern implementations do not use the old fixed segment design. Iteration is weakly consistent rather than a snapshot and may reflect changes during traversal. Reference [O02].

### C03 ** ArrayList versus LinkedList

ArrayList offers O(1) indexed reads and amortized O(1) appends, but middle insertion shifts elements. LinkedList offers O(1) linking at an already-known node through an iterator, yet finding an index is O(n). Its nodes also cost memory and have weaker locality. For most read-heavy application lists, ArrayList is a sensible default. For a queue or stack, ArrayDeque often fits better than either list. Do not claim LinkedList is always faster for insertions: finding the insertion position may dominate the work.

### C04 Set implementations and sorted collections

HashSet provides expected constant-time membership with no ordering guarantee. LinkedHashSet preserves insertion order. TreeSet orders elements using natural ordering or a Comparator and generally costs O(log n) per operation. A comparator returning zero determines uniqueness in a TreeSet, so comparing employees only by salary can silently drop different employees with the same salary. Add a stable tie-breaker when distinct identities matter. Consistency between comparator equality and equals avoids surprising behavior across collection types.

### C05 ** Comparable versus Comparator

Comparable defines a type's natural order through compareTo. Comparator supplies an external ordering, allowing several views of the same type. Sort employees by salary, then name, then ID for deterministic results. Use Comparator.comparing and thenComparing, with a stated null policy if needed. Avoid subtracting integers in a comparator because overflow can reverse the ordering. A comparator must be transitive and consistent during the sort; mutating fields while sorting breaks that assumption. K04 includes a worked employee sorting and deduplication exercise.

### C06 ** Fail fast versus snapshot versus weakly consistent iteration

Many ordinary collection iterators detect structural changes and throw ConcurrentModificationException on a best-effort basis. This is bug detection, not synchronization, and it can happen in a single thread that edits the collection directly. CopyOnWriteArrayList iterators traverse a snapshot. ConcurrentHashMap iterators are weakly consistent and do not copy the whole map. The informal term fail-safe hides this distinction. Use an iterator's supported remove operation, removeIf, a snapshot or the appropriate concurrent collection based on requirements. References [O01, O02].

### C07 When should you use CopyOnWriteArrayList

It copies its backing array on writes, allowing readers and iterators to see a stable array without coordinating with each mutation. It fits small, read-heavy lists such as registered listeners. It performs poorly for frequent writes or large lists because copying increases allocation and memory traffic. Iterators do not reflect subsequent updates and do not support mutation through remove. The elements themselves are not made immutable; sharing mutable listener state still needs a concurrency design.

### C08 Generics type erasure and PECS

Generics improve compile-time type safety; most generic type parameters are erased at runtime. List<String> and List<Integer> are not different runtime classes, and arrays of parameterized types are restricted. PECS means producer extends, consumer super: a source List<? extends Number> can produce Numbers, while a destination List<? super Integer> can accept Integers. You generally cannot add an arbitrary Number to the producer because its actual type could be List<Double>. Avoid raw types and unchecked casts that defeat these guarantees.

### C09 ** Stream versus collection and lazy evaluation

A collection stores elements; a stream describes a computation over a source. Intermediate operations such as filter and map are lazy until a terminal operation runs, and a stream is generally single-use. Laziness enables short-circuiting with findFirst or anyMatch. Keep transformations stateless and avoid side effects such as updating a shared list from parallel forEach. A stream is not automatically faster than a loop. Choose the form that communicates intent, then measure hot code if performance matters.

### C10 ** map versus flatMap

map transforms each element into one result. flatMap transforms each element into a stream and flattens those streams. For orders containing line items, orders.stream().map(Order::getLines) produces a stream of lists; flatMap(order -> order.getLines().stream()) produces individual lines. Decide how empty and null collections are handled at the data boundary. Similar names exist on Optional and asynchronous APIs, but their container and sequencing semantics differ. Be ready to describe the result type, not only the method name.

### C11 reduce versus collect

reduce combines values using an associative operation and a valid identity, such as summing integers. collect performs mutable reduction using a supplier, accumulator and combiner, such as building a list or grouped map. A shared mutable identity inside reduce often breaks parallel execution. Non-associative operations such as subtraction can give different parallel results. Even floating-point addition can vary because rounding depends on grouping. Use standard collectors where possible and explain how partial results combine.

### C12 ** groupingBy and toMap with duplicate keys

groupingBy collects multiple values under a derived key. toMap expects unique keys unless a merge function is supplied; duplicate keys otherwise cause an exception. Define the business rule explicitly: retain the latest version, sum amounts, or reject duplicates. A merge function that silently picks any value can hide a data-quality issue. Use a map supplier if iteration order matters. For a stream of transactions, grouping by account and summing amounts is different from choosing one transaction per account.

### C13 Optional and common misuse

Optional expresses that a returned value may be absent. Prefer map, flatMap and orElseGet to unchecked get. orElse evaluates its argument eagerly; orElseGet calls its supplier only when needed. Do not replace all fields, arguments or persistence properties with Optional automatically. Empty is a legitimate absence, not a substitute for an exception describing a failed database call. Example: findCustomer may return empty when not found; a network failure should remain distinguishable.

### C14 ** When can parallelStream hurt

Parallel streams add partitioning and coordination overhead and often use the common ForkJoinPool. Blocking remote calls, shared state, small workloads and ordering constraints can erase gains or hurt unrelated tasks using the same pool. Parallelism is not a substitute for bounded downstream concurrency. Use it for measured CPU-bound, independent work with enough data and an appropriate execution context. For external I/O, use explicit executors or version-appropriate concurrency tools with timeouts and capacity controls.

### C15 PriorityQueue and top K

A PriorityQueue exposes the smallest element under its comparator at the head; iteration does not produce fully sorted order. For top K largest values, maintain a min-heap of size K and evict the smallest when the size exceeds K. This costs O(n log K) time and O(K) additional space, useful when n is much larger than K. Define handling of ties and duplicates. Do not mutate an element's priority in place and expect the heap to reorder automatically; remove and reinsert or use a different structure.

### C16 How do you select a collection under load

Start from operations, ordering, concurrency, size and lifecycle. A request-local ArrayList may be ideal; a shared unbounded HashMap cache may cause a leak. If access is read-mostly, compare immutable snapshots with concurrent maps. For caches, add explicit capacity, eviction and expiration rather than confusing a Map with a cache. Estimate object overhead, not just payload bytes. A million boxed integers and map entries can occupy far more memory than a primitive array. Measure representative data before tuning implementation details.


## Concurrency and thread safety

### T01 ** Process thread and thread lifecycle

A process has an independent address space; threads within a JVM share heap objects but have their own execution stacks. Java thread states include NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING and TERMINATED. RUNNABLE covers more than actively executing on a CPU. BLOCKED specifically describes monitor acquisition; waiting on many concurrency utilities appears as WAITING or TIMED_WAITING. Calling run directly executes on the current thread; start schedules a new thread. Use state plus stack traces and CPU evidence when diagnosing, not state names alone.

### T02 ** Race condition visibility atomicity and happens before

A race arises when correctness depends on uncontrolled interleaving. Visibility concerns seeing another thread's writes; atomicity concerns an operation appearing indivisible; ordering constrains which observations are allowed. count++ is read, increment and write, so two threads can lose an update. Synchronization or an atomic operation fixes that update. Happens-before is the Java memory-model relation that establishes visibility and ordering, such as monitor unlock before a subsequent lock of the same monitor. It is not simply wall-clock order. Reference [O03].

### T03 ** volatile versus synchronized versus AtomicInteger

volatile makes reads and writes participate in visibility and ordering rules but does not turn count++ into one atomic action. synchronized provides mutual exclusion and visibility for a critical section. AtomicInteger offers atomic operations such as incrementAndGet and compareAndSet for a single value. A volatile shutdown flag is reasonable; a balance-plus-ledger invariant needs a broader transaction or lock. Choose the smallest mechanism that protects the actual invariant, not merely the field that happened to exhibit the race.

### T04 ** What does synchronized lock

An instance synchronized method locks that instance's monitor. A static synchronized method locks the Class object's monitor. A synchronized block locks the specified object. These locks differ, so two methods using different monitors do not protect shared state together. Monitors are reentrant and released on normal or exceptional exit. Avoid locking public interned strings or exposing a lock to callers. Hold a lock only as long as needed, especially avoiding slow network calls inside a shared critical section.

### T05 ReentrantLock versus synchronized

ReentrantLock adds features such as timed or interruptible acquisition, multiple Conditions and optional fairness. synchronized is simpler and handles release automatically. With ReentrantLock, acquire before the try and unlock in finally after successful acquisition. Fairness can reduce starvation in some workloads but may reduce throughput and is not an end-to-end scheduling guarantee. Use a lock because its semantics fit the problem, not because it is always faster. Benchmark on the actual JVM and workload if lock performance is material.

### T06 ** wait notify sleep and condition loops

wait releases the monitor and waits for notification or another permitted wake-up; the caller must own that monitor. sleep delays the thread without releasing held monitors. notify selects one waiter, while notifyAll wakes all waiters to contend again. Always test the condition in a while loop because of spurious wake-ups and changed conditions before reacquisition. Prefer BlockingQueue or higher-level utilities for ordinary producer-consumer work. Notifications do not store a business event for a future waiter; the protected state is the source of truth.

### T07 ** Diagnose and prevent deadlock

Deadlock involves threads permanently waiting on resources held in a cycle. Take several thread dumps and identify the lock owner and wait chain. Prevent cycles using a consistent lock order, smaller critical sections, or tryLock with a bounded retry policy. Releasing a lock must be safe even when acquisition of a second lock fails. A timeout on an HTTP caller does not break a JVM deadlock. Livelock means threads remain active without progress; starvation means one thread repeatedly misses access. Each requires different evidence and remediation.

### T08 Thread confinement immutability and safe publication

Thread confinement keeps mutable state owned by one thread, often avoiding locks. Immutable objects simplify sharing if constructed and published safely. Safe publication can use final-field construction guarantees without leaking this, a volatile reference, synchronization or concurrent collections. Returning a mutable request object into a global cache breaks confinement. Spring singleton services are shared among requests; use local variables for request state. A ThreadLocal is not equivalent to request scope when work moves between threads or reuses pooled threads.

### T09 ** How does a thread pool work and how do you size it

An executor separates task submission from execution and typically manages workers and a work queue. CPU-bound work is limited by available cores; blocking work may benefit from more threads, but database and HTTP pools impose downstream limits. Choose explicit maximum workers, queue capacity and rejection behavior. Estimate concurrency from arrival rate times average duration, then load test tail latency and saturation. An unbounded queue can turn overload into excessive memory and latency. More threads can worsen context switching and downstream contention.

### T10 ** execute versus submit and executor shutdown

execute accepts a Runnable without a result Future. submit returns a Future and stores task failures in it, so ignoring that Future can hide failures from the caller. shutdown stops new submissions while queued tasks may finish; shutdownNow attempts interruption and returns queued tasks that never started. Neither guarantees that arbitrary work stops immediately. Use awaitTermination with an operational deadline and make tasks interruption-aware. Record failures and rejected tasks. An executor created per request is usually a resource-management mistake.

### T11 Rejection backpressure and bounded queues

Backpressure ensures producers cannot overwhelm consumers indefinitely. A bounded executor can reject work, apply caller-runs behavior, or route requests to a durable queue. Caller-runs slows submission but may block an HTTP or event-loop thread; choose deliberately. For a service API, reject excess load with an appropriate response and retry guidance rather than accepting work you cannot finish. Monitor queue wait time separately from execution time. Retries without admission control amplify overload instead of solving it.

### T12 ** CompletableFuture composition and failure handling

thenApply transforms a completed value; thenCompose flattens a dependent asynchronous operation; thenCombine joins independent results. exceptionally maps an error to a fallback, while handle receives success or failure. Use an explicit executor for workload isolation, and define deadlines on underlying I/O. A timeout of the future does not necessarily cancel the remote operation. allOf waits for completion but does not itself return all typed results. Java 9 adds orTimeout; a Java 8 implementation needs other deadline coordination. K14 demonstrates bounded independent calls.

### T13 Cancellation interruption and lost interrupts

Interruption is a cooperative cancellation signal, not forced termination. Interruptible waits commonly throw InterruptedException and clear the flag. If you cannot propagate the exception, restore the flag with Thread.currentThread().interrupt() and stop or return appropriately. Do not catch interruption and continue an endless loop. Future.cancel(true) requests interruption but cannot guarantee stopping a noncooperative operation. Configure socket and query deadlines so cancellation has an effect beyond the Java thread waiting for a result.

### T14 CountDownLatch CyclicBarrier and Semaphore

A CountDownLatch lets threads wait until a count reaches zero and is one-shot. A CyclicBarrier lets a fixed group rendezvous repeatedly. A Semaphore limits concurrent access to a resource, such as at most 20 external requests. Acquire and release permits with correct exceptional handling and do not release a permit you never acquired. A semaphore bounds concurrency, not requests per second; a rate limiter governs traffic over time. A bounded resource pool may already provide the required limit, so avoid redundant layers without a reason.

### T15 BlockingQueue producer consumer

A bounded BlockingQueue provides thread-safe handoff and can block or time out when empty or full. Define shutdown explicitly through interruption, cancellation or one poison item per consumer. If a consumer fails, ensure the producer cannot wait forever; supervision matters as much as the queue. In-memory queues lose data on process failure and do not replace SQS for durable work. K12 shows a small bounded example; production code also needs metrics, failure propagation and a policy for tasks left during shutdown.

### T16 Atomic operations CAS and LongAdder

Compare-and-set changes a value only if its current value matches the expected value, retrying on contention. It helps implement nonblocking algorithms but does not make complex logic automatically correct. ABA is a concern when a value changes away and back while an algorithm needs to distinguish the history; stamped or versioned state can help. LongAdder spreads updates to reduce contention for counters, but sum is not an atomic snapshot under concurrent updates. Use AtomicLong or stronger coordination for a strict sequencing or limit invariant.

### T17 ThreadLocal and context propagation

ThreadLocal binds a value to a thread, not a logical request. Pool threads are reused, so failing to remove request data can leak memory or expose stale tenant/security context. Use try/finally cleanup and framework-supported context propagation when work crosses executors. Logging MDC often requires explicit capture and restoration. A virtual-thread-per-task model changes lifetime economics but does not justify storing large cached objects per thread. Never assume an HTTP request's transaction or security context automatically appears in an asynchronously started thread.

### T18 Virtual threads and platform threads

Virtual threads, final in Java 21, help scale many blocking I/O tasks by using fewer carrier platform threads. They do not make CPU-bound code execute faster or eliminate database connection limits. Do not pool virtual threads merely to reuse them; bound scarce resources separately. Pinning behavior is version-sensitive: blocking inside synchronized can pin on Java 21, while JDK 24 changed that behavior substantially. Native interactions still need attention. Diagnose on the deployed version rather than repeating a blanket rule. References [O04, O05].

### T19 Concurrent collections do not make a workflow atomic

if (!map.containsKey(k)) map.put(k, v) races despite a concurrent map. putIfAbsent or computeIfAbsent handles a per-key creation atomically, but avoid slow or recursive mapping functions and do not treat this as a durable distributed lock. Moving money across two accounts or updating a balance and event involves multiple pieces of state and requires a shared lock or database transaction. If values inside a concurrent map are mutable lists, the lists require their own safety policy.

### T20 How do you test concurrent code

Use latches and barriers to coordinate meaningful interleavings instead of arbitrary sleeps. Assert invariants such as total transferred money, bounded capacity and no duplicate successful claim. Apply timeouts to prevent hanging builds and always shut down executors. Stress tests can reveal races but cannot prove their absence; memory-model reasoning and specialized tools may be needed. A test that happens to pass 100 times is not proof. Keep production observability for contention and saturation because test scheduling and hardware differ.


## JVM memory and performance

![Conceptual JVM process memory](diagrams/jvm.png)

This is a conceptual HotSpot memory map, not a diagram of allocation proportions. Container memory budgets include more than the Java heap.

### M01 ** Explain JVM memory areas

The heap stores most objects. Each thread has stack frames with local variables and execution state. HotSpot metaspace holds class metadata outside the Java heap; native memory also includes thread stacks, direct buffers, code cache and runtime structures. The program counter and method execution machinery support interpretation and compiled code. Do not equate process memory or container RSS with -Xmx. A JVM can be killed by a container memory limit while heap use appears acceptable because native memory also consumes the process budget.

### M02 How does garbage collection decide what is live

The collector traces reachability from roots such as live thread stacks, static references and JNI references. Objects still reachable through these paths remain live even if the application no longer needs them. Cycles alone are not a leak because unreachable cycles can be collected. Allocation rate, live-set size and object lifetime influence GC cost. Object destruction is not deterministic; use explicit resource management for files and connections. Weak references have specialized caching uses but are not a general fix for poor lifecycle design.

### M03 ** Compare garbage collectors and GC tuning

Collector choice trades throughput, pause behavior, footprint and CPU overhead. G1 is a general-purpose regional collector; low-pause collectors such as ZGC target different latency needs, subject to JDK support and configuration. Start with supported defaults, record GC logs and measure allocation, pauses and post-GC occupancy. A pause goal is not a strict guarantee. Reduce unnecessary allocation and retained objects before inventing flags. Increasing heap may reduce collection frequency while increasing footprint or recovery cost; validate with realistic load and container limits.

### M04 ** How do you investigate a memory leak

Establish whether the retained live set grows across comparable workload cycles after GC. Capture trends, allocation samples and a heap dump when operationally safe. Use dominator trees, retained size and paths to GC roots to locate the owner, not merely the most numerous object class. Common causes include unbounded caches, listener registrations, ThreadLocal values and accumulated request data. Reproduce the growth, fix lifecycle or bounds, then rerun a sustained load test. A larger heap delays a retention leak; it does not repair ownership. Reference [O06].

### M05 ** High CPU versus low CPU with slow requests

High CPU may come from hot loops, allocation/GC, expensive serialization or contention. Use a profiler or JFR and correlate hot threads with stack samples. Low CPU with high latency often indicates waiting: downstream HTTP, database locks, exhausted pools or queued work. Inspect traces and pool metrics before adding CPU. Percentiles matter because averages hide a minority of very slow calls. Compare changes in traffic and deployments against the incident start. P02 and P03 develop these investigations step by step.

### M06 Heap dump versus thread dump versus JFR

A heap dump answers what objects are retained and who retains them. A thread dump shows stacks, lock relationships and states at an instant. JFR records events over time, including samples and configurable allocation or contention information. Several thread dumps can distinguish persistent blockage from normal transient waiting. Heap dumps can pause the process, require disk space and contain credentials or customer data; use an approved restricted destination. Diagnostic commands depend on JDK availability and permissions. Reference [O07].

### M07 OutOfMemoryError versus StackOverflowError

OutOfMemoryError has several causes: Java heap exhaustion, metaspace pressure, direct buffer limits or inability to create native threads. Read the specific message and inspect process and container metrics. StackOverflowError typically indicates deep or unbounded recursion, not an exhausted heap. A container OOM kill can terminate the process without a Java exception or heap dump. Do not catch either error broadly and continue as if the request merely failed validation. Stabilize the service and identify the exhausted resource.

### M08 Strong weak soft and phantom references

A strong reference normally keeps an object reachable. Weak references allow collection when no strong path remains and suit specialized lookup structures. Soft references are cleared at collector discretion under memory pressure and make unpredictable application cache policies. Phantom references support post-mortem cleanup coordination with reference queues and require careful design. Prefer explicit cache capacity and TTL for normal services. Garbage collection of a wrapper does not guarantee timely cleanup of an external connection, file or subscription.

### M09 JIT warmup escape analysis and benchmarking

HotSpot initially interprets or compiles methods at different optimization levels and profiles behavior over time. Hot code can improve after warmup; optimization can also be invalidated. Escape analysis may allow allocation-related optimizations, so naive microbenchmarks can measure code that was optimized away. Use JMH for microbenchmarks with warmup, forks and consumed results, and use load tests for whole-system behavior. A faster isolated method does not prove a faster API when database waiting dominates end-to-end latency.

### M10 How do you tune an API systematically

Define throughput, p95/p99 latency, error rate and resource targets at a specified workload. Break latency into queueing, application CPU, database, remote calls and serialization. Optimize the dominant segment: remove N+1 queries, add a justified index, reduce payloads, cache safe data or parallelize independent work within limits. Change one important variable at a time and compare equivalent test conditions. Watch for shifted bottlenecks and correctness regressions. A lower average latency with worse p99 may not meet the actual objective.

### M11 Useful diagnostic commands

On a compatible JDK and with appropriate process permissions, begin with jcmd PID help, then Thread.print -l for stacks and locks, GC.heap_info for heap information, and a bounded JFR recording. Enable native memory tracking at startup before using VM.native_memory summaries. A heap histogram or dump may have more impact than passive metrics. Record timestamps, PID, deployment version and command output. The command workbook includes illustrative examples and impact notes; do not paste placeholders into production. Reference [O07].

### M12 Cache stampedes allocation and performance traps

If many requests miss the same cache key simultaneously, they can overwhelm the database. Mitigate with per-key request coalescing, bounded refresh concurrency, TTL jitter and stale data only where acceptable. Large JSON graphs, repeated string construction, boxing and loading entire S3 objects can create allocation pressure. Stream large payloads and bound batches. Avoid changing correctness semantics merely to reduce latency: cached permissions, stale balances and skipped validation need explicit business rules. Every cache needs an invalidation, capacity and observability strategy.


## Spring Framework and Spring Boot

### B01 ** Spring versus Spring Boot

Spring provides the container, dependency injection, transaction abstractions, web framework and other infrastructure. Spring Boot assembles applications with opinionated defaults, dependency management, starters, auto-configuration and operational features. Boot does not replace Spring or make an application a microservice by itself. A modular monolith can also use Boot. Example: adding a web starter and configuration can create a runnable HTTP service without hand-wiring an embedded server. Explain which defaults you accept and which you override for security, database access and observability.

### B02 ** How does dependency injection work and why constructor injection

The container creates objects and supplies dependencies according to bean definitions and resolution rules. Constructor injection makes required dependencies explicit, supports final fields and allows plain unit tests without starting Spring. Setter injection may fit optional collaborators. Field injection hides dependencies and makes direct construction awkward. Dependency injection is not merely the @Autowired annotation; @Bean factory methods and constructors also express it. If a service requires many collaborators, consider whether it has too many responsibilities rather than hiding the list behind field injection.

### B03 ** What does SpringBootApplication do

It combines Boot configuration, auto-configuration enablement and component scanning. Auto-configuration evaluates conditions such as classpath contents, configuration properties and existing beans; it often backs off when you provide a suitable bean. Component scanning finds your annotated components, which is different from selecting auto-configurations. Put the application class in a sensible root package. Use the condition evaluation report to explain unexpected beans instead of guessing. A starter is a dependency convenience, while auto-configuration is runtime configuration logic. Reference [O08].

### B04 Bean lifecycle scopes and singleton safety

A bean is instantiated, receives dependencies, is processed by container hooks and may be wrapped by a proxy. Initialization callbacks run after dependency population; destruction callbacks run for container-managed lifecycles. Singleton is the usual scope, with request, session and prototype serving other needs. A singleton service is shared among requests and must avoid mutable request fields. Injecting a prototype directly into a singleton does not create a fresh instance on every call; use a provider or another scope-aware mechanism when that is the requirement.

### B05 Component Service Repository and Bean

Component is a general stereotype, Service expresses business-layer intent, and Repository identifies persistence components and can participate in exception translation when configured. Bean declares an object through a factory method and is useful for third-party clients. Qualifier chooses among compatible candidates; Primary supplies a default candidate. The annotations communicate roles but do not automatically enforce architecture. Example: define an S3Client as a managed reusable bean and inject it into a storage adapter, not directly into every controller.

### B06 Circular dependencies and configuration problems

A constructor cycle such as A needs B and B needs A prevents clean construction and often reveals mixed responsibilities. Extract the shared policy, introduce an orchestration service, or publish a suitable event rather than forcing the cycle through lazy injection. Lazy initialization can defer a problem without fixing the design. For missing beans, check package scanning, profile conditions, qualifiers and conditional configuration. For property problems, prefer validated ConfigurationProperties objects over many unrelated string values scattered across classes.

### B07 ** How does Transactional work and why can it do nothing

In the common proxy mode, Spring intercepts a call through a managed proxy, begins or joins a transaction, invokes the target and commits or rolls back. A direct call from one method to another on the same instance bypasses that proxy, so the second annotation may not take effect. Private methods are not a suitable proxy interception boundary; method visibility support otherwise depends on proxy type and framework version. Use a separate injected service or TransactionTemplate when appropriate. A new asynchronous thread does not inherit an ordinary thread-bound transaction. Reference [O09].

![Transaction proxy and self invocation](diagrams/spring_proxy.png)

### B08 ** Rollback rules propagation and isolation

By default, Spring's declarative transactions roll back for unchecked exceptions and Errors, not all checked exceptions; configure explicit rules when business behavior requires it. REQUIRED joins an existing transaction or creates one. REQUIRES_NEW uses an independent transaction and can consume an extra connection while the outer one is suspended. NESTED relies on savepoint support and is not universally available. Isolation controls permitted concurrent observations at the database level. Catching an exception can change what the interceptor observes, and an already rollback-only transaction can still fail at commit. Reference [O09].

### B09 Read only transactions and transaction boundaries

readOnly is a hint used by transaction managers and providers; do not treat it as a universal write authorization barrier. Keep database transactions short and centered on one business consistency boundary. Avoid holding a connection and locks while making slow external calls. A database transaction cannot atomically include an arbitrary REST request or SQS publish. Use an outbox or workflow pattern when coordinating them. Explicitly identify where a transaction commits because acknowledgement and event publication depend on that boundary.

### B10 ** Describe the Spring MVC request lifecycle

A servlet request passes through configured filters, including security filters, before DispatcherServlet selects a handler. Argument resolvers and message converters bind path, query and body values; validation can reject input. The controller calls application logic, and the result is converted to the response body. Exception resolvers or ControllerAdvice map failures. Interceptors can observe MVC execution, while filters operate at the servlet boundary. Keep business transactions and domain decisions in services so web concerns do not become inseparable from application logic.

### B11 Validation DTOs and global exception handling

Use request DTOs with constraints, apply validation at the boundary, and validate business invariants in the service or domain layer. Required syntax and business eligibility are different checks. ControllerAdvice maps known exceptions to stable error representations, ideally including an error code, safe message, field errors and trace ID. Do not return stack traces, SQL or internal credentials. Avoid exposing persistence entities directly: lazy loading, recursive associations and unwanted writable fields can leak into the API contract. K19 demonstrates a validated endpoint.

### B12 Configuration profiles and secrets

Externalize environment-specific settings and bind related values into typed configuration with startup validation. Profiles select intended configuration variants; they are not a secure secret store. Inject secrets through the approved platform mechanism, such as a secrets manager and workload role, and support rotation without logging the values. Understand property precedence when an environment variable overrides a file. A common production failure is an unexpected profile or wrong endpoint, so expose safe effective configuration metadata and deployment version information.

### B13 ** Actuator health readiness and metrics

Actuator exposes operational information such as health and metrics when configured. Expose only necessary endpoints and restrict sensitive access. Liveness asks whether the process should be restarted; readiness asks whether it should receive traffic. A shared database outage should not automatically cause every instance to fail liveness and restart repeatedly. Metrics need useful tags with bounded cardinality: route templates are better than raw customer IDs. Health endpoints are operational contracts, not a replacement for an end-to-end availability measurement.

### B14 AOP proxy types and common limitations

Spring AOP commonly uses JDK interface proxies or class-based proxies. Interception depends on the proxy boundary; self-invocation is a recurring pitfall for transactions, caching and async behavior. Final methods cannot be overridden by class-based proxies. Aspect order matters if retry wraps a transaction or vice versa. Prefer explicit composition for core domain behavior and use AOP for cross-cutting concerns such as metrics. Explain the actual proxy behavior rather than suggesting annotations rewrite every call in the JVM.

### B15 Async scheduling and context

An Async method normally needs a call through the managed proxy and an appropriate executor. Specify pool bounds, rejection policy and exception handling. Returning a CompletableFuture allows the caller to observe completion; void asynchronous failures need another reporting path. Scheduled work executes per application instance unless coordinated, so scaling from one to five replicas can create five scheduled executions. Use leases or external scheduling for singleton jobs, and make the business action idempotent even with coordination. Propagate trace context deliberately.

### B16 Spring MVC versus WebFlux

MVC commonly uses blocking request handling; WebFlux supports nonblocking reactive pipelines. WebFlux helps when the whole I/O path can remain nonblocking and the team can operate it correctly. Blocking JDBC or SDK calls on an event-loop thread can stall many requests. Offloading blocking work needs bounded capacity and does not magically remove that work. Modern JVM concurrency options also affect the comparison. Choose based on dependencies, workload, operational skill and measurement rather than assuming reactive always means faster.

### B17 Spring caching and cache correctness

Cacheable can skip method execution when a cache entry exists; CachePut updates a cache while executing; CacheEvict removes entries according to configuration. Proxy boundaries still matter. Define the key with tenant and authorization context where needed, or one user's response can be served to another. Decide eviction timing relative to transaction commit and how multi-instance caches synchronize. A local cache on one replica does not invalidate others. Avoid caching failed or partially constructed results accidentally.

### B18 How do you organize and test a Boot service

Separate HTTP adapters, application use cases, domain rules and infrastructure adapters, using package boundaries that reflect business capabilities. Test pure logic directly, MVC binding and validation with a web slice, persistence against the real database engine where semantics matter, and a small number of complete flows with the application context. Inject clocks and clients so tests are deterministic. Do not start a full Spring context for every arithmetic or mapping test. Keep configuration and migration tests because startup wiring is part of correctness.


## REST APIs and application security

### A01 ** What makes an API RESTful

Model resources with stable identifiers, use HTTP methods and representations consistently, and keep request processing stateless with respect to server-side conversational context. GET /orders/123 retrieves a representation; POST /orders creates through the collection. Stateless does not mean no database or no authentication. Resource design should express business operations clearly rather than disguising every action as CRUD. Document errors, pagination and concurrency behavior. HTTP and REST are related but not identical; a JSON-over-HTTP RPC API can still be useful without claiming full REST constraints.

### A02 ** GET POST PUT PATCH DELETE and idempotency

GET is safe and idempotent. PUT targets a known resource and expresses replacement semantics; DELETE is idempotent in intended effect even if repeated responses differ. POST is not inherently idempotent. PATCH describes a partial update whose idempotency depends on the operation: set status is different from increment balance. Safe means the client did not request a state-changing action, not that the server performs no logging. Use conditional requests or business idempotency keys when concurrent or retried operations need protection. Reference [O10].

### A03 Status codes and error contracts

Use 200 for a successful response with content, 201 for resource creation with a location when appropriate, 202 for accepted but incomplete work, and 204 for success without a body. 400 denotes invalid request syntax or validation conventions; 401 requires authentication, while 403 indicates denied access. 404 can hide resource existence where policy requires it. 409 fits state conflicts, 412 a failed precondition, 429 throttling, and 503 temporary unavailability. Document stable machine-readable codes and do not expose internal exception names as your public API.

### A04 Pagination filtering sorting and versioning

Offset pagination is easy but can become slow for deep pages and unstable under concurrent inserts. Cursor or keyset pagination uses a deterministic ordered key, often a timestamp plus ID, and an opaque cursor. Bound page size and whitelist sortable fields. Define filters and authorization before pagination to avoid leaking records. Version APIs for breaking contract changes, while additive optional fields can often remain compatible. Include a deprecation policy and contract tests. Returning every record to the browser is not a pagination strategy.

### A05 ** How do you implement an idempotent create API

Accept a client-generated idempotency key scoped to the authenticated tenant and operation. Store a normalized request hash, processing state and final response under a unique constraint. The same key and same payload returns the saved result; a different payload conflicts. Claim and business mutation must be coordinated so concurrent requests cannot both execute. Define behavior for an in-progress or abandoned claim and a retention period matching retry expectations. For remote effects, propagate the key or reconcile uncertain outcomes; an in-memory set does not survive process failure. See S02 and K19.

### A06 Optimistic concurrency with ETag and If Match

Return a version or ETag representing the resource. Require If-Match on an update and apply a conditional database write against the corresponding version. If another client changed the object, reject the stale update with a precondition failure instead of silently overwriting it. An ETag is an HTTP validator, not automatically a database lock; the implementation must enforce the version atomically. This suits an edit screen where two users change the same record and the UI can offer refresh or explicit merge.

### A07 API timeouts retries and cancellation

Give every outbound call a connection timeout, read or response timeout and overall deadline appropriate to the client library. The total request budget must include queueing and retries. Retry only transient errors when the operation is safe or idempotent, using capped exponential backoff and jitter. A caller timeout does not prove the server rolled back; the operation may have committed. Propagate cancellation where supported and query by idempotency key when the result is uncertain. Do not retry all 4xx errors or nest uncontrolled retries at every layer.

### A08 Authentication versus authorization OAuth and OIDC

Authentication establishes who the caller is; authorization decides what that caller may do to a resource. OAuth 2.0 supports delegated authorization using access tokens; OpenID Connect adds identity authentication conventions. A resource server validates access tokens and enforces permissions. A browser login commonly uses authorization code flow with PKCE or a backend-for-frontend architecture. An ID token is intended for the client and is not a general substitute for an API access token. Avoid implementing a custom password and token protocol when a maintained identity provider fits.

### A09 JWT advantages limits and validation

A signed JWT can be verified without a database lookup for every request, but it is normally readable and not automatically encrypted. Validate signature using approved algorithms, issuer, audience, expiration and applicable time constraints. Handle signing-key rotation and clock skew deliberately. Short lifetimes reduce exposure; immediate revocation requires additional state or other mechanisms. Never trust a token just because it decodes successfully. Do not put secrets or unnecessarily sensitive customer details in claims. Reference [O11].

### A10 ** How do you secure a Spring Boot REST API

Use Spring Security's supported resource-server facilities, configure issuer and audience checks, and map trusted claims to permissions. Enforce object-level and tenant-level access in the service or data query, not only URL role checks. Separate public health information from administrative endpoints. Validate input, use parameterized queries, protect secrets, apply TLS and bound request sizes. Record authorization outcomes without logging tokens. A test must show that user A cannot read user B's order even when the order ID is guessed. Reference [O11].

### A11 CORS versus CSRF

CORS is a browser-enforced cross-origin access policy; it is not authentication and does not stop a server-side attacker from calling the API. CSRF exploits credentials the browser sends automatically, commonly cookies. Cookie-authenticated applications need suitable CSRF protections and cookie settings. A bearer-only API with no automatically attached browser credentials has a different CSRF risk profile; disable protection only after understanding the actual authentication path. Credentialed CORS requires an explicit permitted origin, not an unrestricted wildcard. XSS can undermine both token and cookie-based designs.

### A12 SQL injection XSS SSRF and mass assignment

Parameterized queries separate SQL code from values; escaping alone is fragile. React escapes text by default, but rendering untrusted HTML or unsafe URLs still needs controls. SSRF occurs when attacker-influenced server requests reach unintended endpoints; validate destinations and enforce network egress policy. Mass assignment lets clients set fields they should not control, such as role or ownerId. Use explicit request DTOs and derive ownership from authenticated context. Input validation, output handling and authorization solve different problems and should not be collapsed into one generic sanitize step.

### A13 Rate limiting and abuse protection

Choose the limiting identity, such as authenticated tenant or API key, and the resource cost being protected. Token buckets allow controlled bursts; fixed windows can double effective bursts at boundaries; sliding approaches smooth traffic at more state cost. Distributed limits need atomic shared state or a documented approximation. Return retry guidance and monitor false positives. IP-only limits can punish many users behind one gateway. A rate limit controls arrivals, while concurrency limits protect in-flight resources; use both where necessary.

### A14 File upload API security

Authorize the upload intent, generate an object key server-side, set short-lived upload permission and keep new content quarantined until validation completes. Check size, actual file type, checksum and malware according to requirements. A client Content-Type header is not proof of contents. Avoid buffering huge files in application heap. Do not serve untrusted HTML from a privileged application origin. An upload-complete callback from the browser is a claim to verify against storage metadata, not proof that a safe file exists. S01 gives the complete design.

### A15 Service to service security

Use workload identities and short-lived credentials, with mTLS or signed access tokens where appropriate to the platform. Authenticate the calling service and authorize the business action; network location alone is insufficient. Propagate user identity only through a deliberate trusted mechanism and avoid allowing an untrusted header to impersonate a user. Rotate credentials and record the actor and originating user separately when needed. For AWS service calls, use IAM roles and signed SDK requests instead of embedding long-lived keys.

### A16 API documentation compatibility and testing

An API contract should specify payloads, validation, status codes, authorization, idempotency, rate limits and asynchronous status transitions. OpenAPI describes HTTP contracts; consumer-driven contract tests can expose incompatible changes before deployment. Validate unknown and missing fields according to a documented compatibility policy. Keep request identifiers and trace propagation stable. A contract that says only response 200 is incomplete for production. Test malformed inputs, duplicate requests, unauthorized object access, downstream timeouts and pagination boundaries as well as the happy path.


## Microservices and distributed systems

### E01 ** Monolith versus microservices

A monolith deploys major capabilities together, while microservices allow independently deployed services organized around business boundaries. Microservices add network failures, data consistency problems, operational overhead and contract coordination. A modular monolith may be simpler when one team owns a tightly related domain. Choose services for independent change, scale, ownership or isolation rather than splitting every controller into a deployment. Explain the cost of the choice and the migration path. More services do not automatically mean better scalability or clearer boundaries.

### E02 ** How do you choose microservice boundaries

Start with business capabilities, vocabulary, invariants and data ownership. Orders, inventory and notifications have different responsibilities, but an invariant that must commit atomically may belong in one boundary. Look at change frequency, team ownership and runtime dependencies. Avoid services that constantly join one another's tables or require synchronous calls for every trivial field. Database-per-service means private ownership, not necessarily a separate physical server for every service. Publish explicit APIs and events instead of sharing internal schemas.

### E03 ** Synchronous versus asynchronous communication

Use synchronous requests when the caller needs an immediate answer and can tolerate the dependency's latency and availability. Use asynchronous events or commands to decouple completion, absorb bursts and isolate failures, accepting eventual consistency and operational complexity. An order can synchronously validate a request and asynchronously generate its report. A queue is not a reason to return success for unaccepted work: persist the job and provide a status resource. State the delivery, ordering and duplicate-handling contract at every asynchronous boundary.

### E04 ** Circuit breaker retry timeout and bulkhead

A timeout bounds waiting. A retry repeats a potentially transient operation. A circuit breaker stops calls temporarily after observed failures and probes recovery in half-open state. A bulkhead limits the damage one dependency can cause through separate capacity. These controls solve different problems. Choose a total deadline, retryable errors and idempotency before configuring a breaker. A fallback must be semantically valid; a fabricated account balance is not an acceptable fallback. Monitor open circuits and rejected work, since hidden failure can otherwise appear as success.

### E05 Distributed transactions and sagas

A saga coordinates local transactions and compensating business actions across services. Orchestration uses a coordinator; choreography uses events and local reactions. A compensation is a new business action, such as releasing a reservation, not a universal rollback of history. Some steps, such as sending an email or settling a payment, cannot be undone exactly. Persist workflow state, use idempotent commands, handle timeouts and support reconciliation or human intervention. Explain ordering and compensation failure instead of merely listing the saga pattern.

### E06 ** What problem does the transactional outbox solve

Writing an order and publishing an event as separate operations creates a failure window: one can succeed without the other. Write the business change and an outbox record in one database transaction. A relay later publishes the event and marks it dispatched or advances its cursor. A crash after publication but before marking causes a duplicate, so consumers still need idempotency. Monitor the oldest pending outbox record and relay failures. The pattern gives reliable eventual publication, not a single atomic transaction spanning your database and SQS. Reference [O12].

![Transactional outbox flow](diagrams/outbox.png)

### E07 Consumer idempotency and the inbox pattern

Store a unique processed-event identifier in the same local database transaction as the consumer's state change. A repeated identifier becomes a no-op only after the original effect committed. Inserting a processed flag before the effect without an atomic transaction can lose work on a crash. For an external side effect, use a downstream idempotency key or a persistent state machine with reconciliation. Deduplication storage must outlive expected replay windows. A queue message ID alone may not identify the same business event after republishing.

### E08 Ordering and versioned events

Define whether ordering is global, per account or unnecessary. Global ordering reduces concurrency and is often more than the business needs. Include event ID, aggregate ID, schema version, event time and aggregate version. A consumer may ignore an older state projection event, but it cannot blindly discard a missing financial delta. Detect gaps and recover from an authoritative source or ordered log. Time stamps alone are unreliable ordering keys across machines. Document how replay and late arrival interact with downstream state.

### E09 Event schema evolution and event versus command

An event states something that happened, such as OrderAccepted; a command requests an action, such as ReserveInventory. Give each a clear owner and semantics. Evolve schemas with additive optional fields and tolerant consumers where possible. Removing fields or changing meaning requires coordinated versions and migration. Do not expose internal entity serialization as the event contract. Include correlation and causation identifiers for debugging. Consumers should not depend on undocumented producer implementation details or field order in JSON.

### E10 CAP and consistency in practical terms

During a network partition, a distributed system cannot guarantee both availability for every request and a single linearizable view of the affected data. This is not a requirement to choose one permanent label for the entire application. Different operations can make different tradeoffs: stale product descriptions may be acceptable, while overspending an account may not. Specify the invariant and failure behavior. Eventual consistency needs a convergence mechanism and observable lag; it does not mean data will somehow repair itself without a design.

### E11 Discovery gateways and backend for frontend

Service discovery resolves logical service names to healthy endpoints through DNS, platform routing or a registry. An API gateway centralizes concerns such as routing and edge authentication, but business authorization must still be enforced downstream. A backend for frontend can aggregate data and manage browser session concerns for a specific UI. Avoid creating one gateway that becomes a huge business monolith or a single unbounded fanout point. Set deadlines and partial-response rules for every aggregate request.

### E12 Distributed tracing and correlation

A trace connects spans across services, while structured logs carry trace and request identifiers for detailed evidence. Propagate trace context through HTTP and message attributes, and create consumer spans when processing asynchronous work. A correlation ID groups a business workflow and may outlive one trace. Record service version, dependency, duration and outcome without personal data or unbounded tags. Sampling can omit rare cases, so critical business audit records should not depend solely on sampled traces.

### E13 Caching and consistency across services

Cache-aside loads missing values and updates or invalidates them on writes, but concurrent updates can still create stale windows. Choose TTL, versioned values or event-driven invalidation based on acceptable staleness. Prevent cache stampedes and cache penetration with bounded strategies, being careful about caching not-found results. A distributed cache is another dependency and needs a failure policy. Never use a cache as the only durable record of a payment or idempotency decision unless it has deliberately engineered persistence and guarantees.

### E14 Deployment compatibility and strangler migration

Use backward-compatible contracts so old and new service versions can coexist during rolling deployment. For schema changes, expand first, migrate or backfill, switch readers and writers safely, then contract after old versions are gone. A strangler migration routes selected capabilities from the old system to new services gradually. Define authoritative data ownership during transition and reconcile dual writes if they cannot be avoided. Rollback needs compatible data and messages, not just a previous container image.

### E15 Design for failures beyond the happy path

List each operation's uncertain states: request sent but response lost, DB committed but acknowledgement lost, event duplicated, dependency slow, worker terminated, and deployment interrupted. Assign a recovery mechanism: idempotency lookup, conditional update, outbox replay, bounded retry, DLQ or reconciliation. Make the user-facing status truthful, such as pending rather than completed. A senior design answer should identify at least one failure after every important commit or external call and explain how the system recovers without silent loss or duplication.


## AWS S3 IAM and KMS

### W01 ** What is S3 and how would a Java service use it

S3 stores objects addressed by bucket and key, with metadata and optional versions. It is not a conventional filesystem or relational database. Store large documents or generated reports in S3 and searchable business metadata in a database. A key prefix can express a naming convention but is not inherently an authorization boundary. Use SDK streaming or multipart transfer for large content and presigned access when suitable. General-purpose S3 buckets provide strong read-after-write consistency for object operations; asynchronous notifications and replication have different behavior. Reference [O13].

### W02 S3 consistency versioning lifecycle and deletion

Strong object consistency does not make several object writes one atomic transaction or synchronize an external database. Versioning retains object versions and helps recover overwrites; deleting without a version ID commonly creates a delete marker in a versioned bucket. Lifecycle policies can transition or expire objects and old versions. Object Lock supports retention requirements with specific configuration and modes. Define cleanup for abandoned multipart uploads and quarantined files. A successful object deletion does not automatically remove database metadata, cached URLs or replicated copies under every configuration.

### W03 ** IAM user role policy and least privilege

An IAM user is a persistent identity; a role is assumed to obtain temporary credentials; a policy describes permitted or denied actions and conditions. Use workload roles for applications and narrowly scope actions, resources and relevant conditions. A role trust policy says who may assume it; its permission policies say what the assumed role may do. Permission boundaries and organization policies constrain grants rather than automatically granting access. Avoid attaching administrator permissions to solve an unexplained access error. Trace the actual principal and request context first.

### W04 Identity policy versus bucket policy and explicit deny

Identity policies attach to principals; bucket policies are resource policies attached to buckets. Effective access depends on account relationships, principal type, policy grants and limiting policies. Explicit denies override applicable allows. Do not reduce every case to both policies must allow: same-account behavior can involve a grant from either, while cross-account access commonly needs permission on both sides. Boundaries, session policies, organization controls and endpoint policies can matter. KMS authorization is a separate check for encrypted data. Reference [O14].

### W05 S3 resource ARNs and policy conditions

Bucket operations such as ListBucket use the bucket ARN. Object operations such as GetObject and PutObject use object ARNs including the key path. A policy allowing access to a bucket ARN alone does not grant object reads. Prefix conditions can constrain listing, while object resource patterns constrain object access. Enforce TLS with an appropriately scoped deny and use service-principal exceptions where required by the environment. Test policies against the exact action and principal rather than assuming a visually similar ARN is sufficient.

### W06 ** SSE S3 versus SSE KMS and envelope encryption

SSE-S3 uses S3-managed encryption keys. SSE-KMS integrates KMS keys, access policy and audit controls, at additional cost and with KMS request considerations. Envelope encryption uses a data key for object data and a KMS key to protect the data key; applications do not need KMS to encrypt every byte individually. For S3 SSE-KMS, PutObject needs GenerateDataKey permission and reading needs Decrypt; multipart upload can need both. Encryption at rest does not grant or replace object authorization. Reference [O15].

### W07 KMS key policy grants rotation and region

A KMS key policy is central to key access, with IAM policies and grants operating under applicable rules. A broad IAM allow is insufficient if the key policy does not permit that path. Separate administrators from data users, and plan for disabled keys, scheduled deletion and cross-account usage. Rotation changes key material according to the key's supported configuration; it does not automatically re-encrypt every existing S3 object. S3 SSE-KMS requires a key in the bucket's Region. References [O15, O16].

### W08 ** What is a presigned URL and what can go wrong

A presigned URL authorizes a specific signed operation using the signer's credentials for a limited time. It is a bearer capability, not a one-time token, and can be reused until expiration or earlier credential/policy invalidation. A temporary role session can expire before the requested URL lifetime. Generate keys server-side, authorize the requester, restrict method and relevant signed headers, and avoid logging URLs. A presigned PUT to an existing key can overwrite it unless additional controls prevent that. Reference [O17].

### W09 JD A service gets S3 AccessDenied with SSE KMS how do you debug it

Capture request ID, operation, bucket, key, Region and the actual role identity without exposing credentials. Verify the resource ARN and role policy, bucket policy, organization and boundary constraints, endpoint policy and object ownership settings. Then inspect the exact KMS key, key policy, grants and action permissions. Check whether the SDK is unexpectedly using local or environment credentials instead of the workload role. For cross-account access, inspect both accounts' grants. Do not make the bucket public; resolve the specific failed authorization layer and add a regression check.

### W10 Public access object ownership and ACLs

Keep public access blocked for private application data and prefer policies with modern object-ownership settings over unnecessary ACL management. Object ownership settings affect ACL behavior and cross-account uploads. Public access blocking is a protective control, not a substitute for checking every private principal's permissions. A browser can still access a private object with a valid presigned URL. For a public static site, design the public delivery path deliberately, often through a CDN with restricted origin access, instead of exposing a mixed-content application bucket.

### W11 Multipart upload checksums and large files

Multipart upload divides a large object into parts that can be uploaded and retried independently before completion. Track upload IDs, parts and completion state, and abort abandoned uploads. Use checksums supported by your SDK and chosen transfer mode. Do not assume every S3 ETag is an MD5 of the whole object, particularly for multipart and encryption cases. Validate size and checksum at the appropriate point and avoid reading an entire multi-gigabyte object into a byte array. S3 success still needs reconciliation with application metadata.

### W12 Cross account S3 and KMS access

Identify the source role and destination bucket owner, then configure the relevant identity and resource permissions. For KMS-encrypted data, use a suitable customer-managed key and authorize the external principal through the key policy and its identity permissions. Check Region, ownership, endpoint policy and organization restrictions. AssumeRole can provide a clearer access model when the target account owns an explicit role. Test read and write separately because their S3 and KMS requirements differ. Do not assume an AWS-managed key supports arbitrary cross-account sharing.

### W13 VPC endpoints and private AWS access

A workload in private subnets needs a valid route to required AWS APIs or other external services. VPC endpoints can provide private access for supported services, with endpoint policies adding an authorization layer. NAT provides a different egress path and cost profile. Putting Lambda in a public subnet does not automatically give it public internet connectivity. Inspect DNS, route tables, security groups, network ACLs and endpoint policy when SDK calls time out. An authorization failure and a network timeout require different investigations.

### W14 S3 events duplicates and recursive workflows

Treat S3 notifications as asynchronous events that can be duplicated or arrive out of order. Use stable object identity including a version ID when versioning is enabled, and design the processor to be idempotent. Separate input and output prefixes or buckets and filters to prevent writing a result from retriggering the same pipeline indefinitely. Mark processing completion in a durable store and reconcile objects that never reached a terminal state. Strong S3 object consistency does not imply exactly-once ordered notifications.

### W15 Secure storage architecture checklist as an interview answer

Start with authenticated upload intent and tenant authorization. Use a workload role, private bucket, enforced transport security and an appropriate encryption key. Generate a unique key and short-lived upload permission, quarantine new objects, validate and scan, then expose only approved objects through authorized downloads. Store status and audit metadata, configure retention, alarms and lifecycle cleanup, and test denial paths. Discuss operational recovery when KMS is disabled, scanning fails or notifications duplicate. This connects the JD's individual AWS services into one defensible design.


## AWS Lambda and the Java SDK

### L01 ** When would you choose Lambda over a container service

Lambda fits event-triggered, bounded-duration work with variable traffic and managed execution infrastructure. Containers can fit long-running processes, specialized runtime control, persistent connections or consistently loaded services where economics and operational needs favor them. Compare latency, startup, execution limits, packaging, networking, concurrency and cost for the actual workload. A Spring Boot application can run in several environments; moving it unchanged into a function does not guarantee a good serverless design. Split event processing from request serving when their lifecycles differ.

### L02 ** What causes a cold start and how do you reduce it

A new execution environment must initialize the runtime and application before handling work. Java initialization can include class loading, dependency injection and client setup. Reduce unnecessary dependencies, defer nonessential work, reuse safe clients and measure initialization separately from business execution. Provisioned concurrency can prepare environments, while SnapStart has runtime and feature constraints that must be checked for the deployed configuration. More memory can improve CPU-dependent startup but changes cost. Warm execution is an optimization opportunity, not a guarantee for correctness.

### L03 Java handler lifecycle and reusable state

A handler receives an event and context and returns a result or fails. RequestHandler offers typed mapping; RequestStreamHandler gives stream-level control. Initialize reusable SDK clients outside the per-event handler when appropriate. Treat local files and static fields as opportunistic execution-environment reuse, never as the sole durable business state. Do not retain one user's sensitive data for another invocation. A handler should finish or coordinate its work before returning; background threads are not a reliable continuation mechanism. Reference [O18].

### L04 ** Reserved versus provisioned concurrency

Reserved concurrency sets aside capacity for a function and also caps that function's concurrent executions. Provisioned concurrency initializes execution environments ahead of demand to reduce initialization latency; it has a separate cost and configuration behavior. Neither makes a database infinitely scalable. For synchronous requests, average concurrency is roughly arrival rate times average duration: 200 requests per second at 0.25 seconds averages 50 concurrent executions before burst and tail considerations. For queue batches, include batch duration and size in the model. Reference [O19].

### L05 Invocation modes and retry ownership

Synchronous invocation generally leaves retries and response handling to the caller. Asynchronous invocation has service-managed queuing and retry behavior with configurable failure destinations. Poll-based event sources such as SQS use event source mappings and the queue's visibility and redrive mechanisms. Do not apply one mode's retry or DLQ rules to all triggers. Identify who retries, which unit is retried, how long work can remain pending and where failures end up. Business idempotency is necessary wherever an event may be delivered again.

### L06 Lambda networking and database connections

A VPC-connected function needs appropriate subnets, routing, DNS and security groups to reach private resources and external APIs. Rapid concurrency growth can create too many database connections. Use connection reuse carefully, cap concurrency and consider a managed database proxy where appropriate. A proxy helps with connection management but does not remove database CPU, locking or transaction limits. Monitor connection acquisition and query latency separately. Keep transactions short and protect downstream services from the function's ability to scale faster than they can.

### L07 Memory timeout packaging and cost tuning

Memory configuration also affects available compute resources, so higher memory may reduce duration enough to improve or offset cost. Measure cost per successful business operation, including retries, KMS, logs, network and downstream calls. Configure a timeout based on an explicit deadline and leave time for failure reporting. Keep packages focused and avoid loading entire documents into heap. Quotas and supported runtime features change; check current service documentation for the selected deployment instead of treating remembered limits as architecture guarantees.

### L08 ** AWS SDK credentials and client reuse

Use AWS SDK for Java v2 with the default credentials provider chain when it matches the environment. It can resolve credentials from sources such as system settings, environment, profiles, web identity and workload roles; precedence matters when a stray local setting overrides the intended role. Reuse thread-safe service clients to share connection pools, configure the Region explicitly or through the supported provider, and close clients at application shutdown. Do not create a client and fetch credentials for every HTTP request. References [O20, O21].

### L09 ** SDK timeouts retries and exception handling

Set an overall API-call timeout and a per-attempt timeout along with HTTP connection, acquisition and socket-related limits supported by the chosen client. The overall budget must include retries. Service exceptions describe responses such as AccessDenied or throttling; client exceptions can indicate local or networking failures. Preserve AWS request IDs for diagnosis. Avoid stacking application retries on top of SDK retries without a total budget. Never log secret keys, authorization headers or full presigned URLs when reporting failures. Reference [O22].

### L10 Sync versus async SDK and streaming

A synchronous client blocks the caller while waiting; an asynchronous client returns completion stages and uses an asynchronous HTTP implementation. Nonblocking network I/O is useful only if application callbacks do not block the event loop and the downstream workload remains bounded. Stream large objects instead of calling a convenience method that loads all bytes into memory. Ensure response streams are closed so connections can be reused. Choose sync or async based on application concurrency and team familiarity, not because one is universally superior.

### L11 Lambda security and operational visibility

Grant the execution role only required actions and resources. Control who can invoke the function separately from what the function can access. Emit structured logs with event and trace IDs, safe outcome codes and durations. Monitor errors, throttles, concurrency, duration, initialization and downstream health. Do not put high-cardinality identifiers into metric dimensions. Configure log retention and failure destinations appropriate to the invocation type. An alarm on invocation success alone misses a handler that swallowed errors and returned success for failed business work.

### L12 JD How do you make a Java Lambda production ready

Define input validation, idempotency, timeouts, bounded downstream concurrency and trigger-specific retry behavior. Reuse safe clients, externalize configuration and secure the role. Include partial batch handling for SQS, a DLQ where appropriate, alarms on old work and a controlled redrive process. Test cold initialization, duplicates, partial failures and permission errors. Deploy immutable versions with an appropriate traffic-shift and rollback strategy. State how a stuck business job is found and repaired; serverless infrastructure does not remove application operations.


## SQS SNS and event processing

### Q01 ** SQS versus SNS and when to combine them

SQS is a queue whose consumers poll and compete for work. SNS publishes to subscribers and supports fanout. Combine an SNS topic with a separate SQS queue for each independent consumer so billing, analytics and notifications can process at their own pace. Putting all three consumers on one queue distributes messages among them rather than giving each one a copy. Configure subscription filters, queue permissions and failure paths. Durable buffering belongs at the appropriate queue boundary. Reference [O23].

![Independent subscriber queues](diagrams/fanout.png)

### Q02 ** Standard versus FIFO queues

Standard queues provide high-throughput distributed delivery with possible duplicates and best-effort ordering. FIFO queues support ordering within a message group and producer deduplication under defined rules. MessageGroupId determines the ordered stream; using one group for all work can serialize the workload. MessageDeduplicationId identifies repeated sends within the service's deduplication interval. FIFO does not make an external database write and queue acknowledgement one transaction, so consumers still require business idempotency. References [O24, O25].

### Q03 ** What is visibility timeout

Receiving a message hides it temporarily from other consumers. Successful processing must be followed by deletion or trigger-managed acknowledgement. If processing exceeds visibility or the worker fails, the message can become available again. Set visibility for realistic processing and retry behavior, and extend it for appropriate long-running work. Too short increases concurrent duplicates; too long delays recovery. Visibility is not an exclusive distributed transaction lock. For Lambda integration, follow its additional visibility guidance rather than choosing only the average per-record duration.

### Q04 Long polling batching and receipt handles

Long polling waits for messages and reduces empty receives. Batch operations improve efficiency, but each entry can succeed or fail independently, so inspect every result. A receipt handle identifies a particular receipt of a message and is used for deletion or visibility changes; it is not the same as the stable message ID. Use the current handle. A successful batch API response does not prove every entry succeeded. Monitor empty receives, processing duration and batch failures to understand throughput and cost.

### Q05 ** How do you prevent duplicate business processing

Assume duplicates and make the state transition idempotent. Use a stable business event ID, a unique processed-event constraint and the business mutation in one database transaction. Commit before acknowledging. If the commit succeeds but acknowledgement fails, the next delivery detects the committed event and safely acknowledges it. For external payments, send a stable idempotency key and reconcile uncertain outcomes. Deleting before processing risks data loss, while marking processed in a separate earlier transaction also risks skipping unfinished work.

### Q06 Dead letter queues redrive and poison messages

After the configured receive threshold, a source queue can move a repeatedly failing message to a DLQ. Alarm on arrival and inspect the error, event version, age and dependencies. Fix the cause before controlled redrive, preserve idempotency and avoid replaying an entire backlog at unlimited concurrency. A poison message may be permanently invalid rather than transiently failing. Ensure retention is long enough for investigation. Moving FIFO messages to a DLQ can disrupt business ordering, so decide how that affects the workflow. Reference [O26].

### Q07 SNS filters permissions and delivery failures

SNS subscription filters let consumers receive relevant events using supported attribute or payload filtering. Queue resource policies must allow the intended topic to send, preferably constrained by source ARN and applicable account conditions. Raw delivery changes the payload shape compared with an SNS envelope, so the consumer must match the configuration. An SNS subscription DLQ concerns delivery from SNS to the endpoint; an SQS consumer DLQ concerns processing from that queue. These are different failure stages and can require separate alarms.

### Q08 ** One record in a Lambda SQS batch fails what happens

Without partial batch reporting, failure of the invocation can cause the whole batch to be retried after visibility expires, including records already processed. Enable ReportBatchItemFailures on the event source mapping and return identifiers only for failed records. If the handler throws instead, the entire batch is treated as failed. For FIFO, stop after the first failure and report failed plus unprocessed records to preserve ordering in the documented approach. Keep processing idempotent because partial responses do not eliminate all duplicates. Reference [O27].

### Q09 JD How should Lambda SQS visibility and concurrency be configured

AWS recommends queue visibility of at least six times the function timeout, with the batch window accounted for where configured. The function timeout must not exceed queue visibility. For a 30 second timeout and 5 second batching window, a practical starting calculation is 185 seconds, then validate against actual behavior. Bound event-source concurrency and function concurrency to protect downstream capacity, and coordinate multiple mappings. This is Lambda integration guidance, not a universal SQS formula. Reference [O28].

### Q10 Queue backlog capacity and scaling

Measure incoming rate, completion rate, oldest-message age, visible and in-flight counts, error rate and downstream saturation. If each worker handles five messages per second, 20 effective workers provide roughly 100 messages per second before overhead. A backlog grows when arrivals exceed sustained completions. Scaling only helps if downstream systems have headroom and ordering does not serialize work. Use age and business deadlines as scaling and alert signals; a count of 10,000 tiny events means something different from 10,000 hour-long jobs.

### Q11 Retry backoff and delayed work

Use bounded exponential backoff with jitter for transient failures and a terminal policy for persistent ones. Immediate repeated receives can burn attempts and overwhelm a dependency. Distinguish transport retry from business retry, and avoid nested amplification across producer, queue and SDK layers. SQS delay and visibility features have constraints; long scheduling needs may suit a scheduler or workflow service. Preserve event identity across retries. A new random ID on every retry can defeat deduplication and hide the relationship between attempts.

### Q12 Ordering with message groups and poison records

Choose a message group that matches the required ordering scope, such as an account or order, so unrelated groups can progress independently. A stuck record can block later work in its group. Decide whether to repair it in place, quarantine the business aggregate, or compensate; simply skipping it can violate invariants. Version checks help detect late events but may require replay or gap recovery. Explain the tradeoff between per-aggregate correctness and available parallelism before selecting FIFO.

### Q13 EventBridge Kafka and SQS conceptual comparison

SQS suits queued work with acknowledgement and consumer scaling. SNS suits push fanout. EventBridge adds event routing and integrations with its own delivery and feature model. Kafka is an ordered partitioned log with consumer offsets and replay, requiring different operational and data-retention decisions. These are not interchangeable names for messaging. Choose based on replay, ordering, routing, consumer model, throughput and operations. For this JD, explain SQS/SNS deeply first; mention another service only when it solves a stated requirement.

### Q14 Message contracts and sensitive payloads

Keep a stable event ID, type, schema version, aggregate identity and correlation information. Include only the data consumers need and avoid secrets. Large payloads can be stored in S3 with a reference and authorization model; then address object retention, encryption and the case where the reference outlives the object. Validate schema and bound payload processing. Encrypting the queue does not prevent an authorized consumer from mishandling data in logs. Retention, replay and deletion requirements should cover both message and referenced object.


## Databases SQL and persistence

### D01 ** Relational versus NoSQL database choice

Choose a relational database when joins, constraints and multi-row transactions match the domain. Choose a suitable NoSQL model when access patterns, partitioning or scale requirements justify its tradeoffs. NoSQL does not mean no schema, no transactions or automatic speed. For orders and payments, explicit relational invariants often help; a high-volume key-based projection may suit DynamoDB. State access patterns, consistency, write contention, retention and operational needs. Polyglot persistence adds integration and support costs, so use it for a concrete reason.

### D02 ** How does an index help and when can it hurt

An index narrows data access and may support ordering or covering reads, but it consumes storage and adds work to writes. A composite index should match real predicates and ordering; leading columns and selectivity matter, with database-specific optimizer behavior. For tenant-scoped recent orders, an index on tenant_id, created_at and id can support a deterministic query. Indexes do not guarantee use. Functions on indexed columns, broad ranges, stale statistics or fetching most rows can change the best plan. Explain the query before proposing the index.

### D03 ** How do you investigate a slow query

Capture the actual SQL, parameter characteristics, execution frequency and wait time. Read its execution plan for estimated versus actual rows, scans, join strategies, sort spills and repeated loops. Check locks, I/O and connection wait separately from execution. EXPLAIN ANALYZE executes the statement, so use care with modifying statements and production load. Fix the dominant cause, then test representative data distributions. An index that helps one parameter may not help a different highly skewed tenant. Reference [O29].

### D04 ** ACID and isolation anomalies

Atomicity groups changes, consistency preserves defined invariants, isolation constrains concurrent observations, and durability preserves committed data under the database's guarantees. Dirty reads see uncommitted changes; nonrepeatable reads see a changed row; phantoms concern changed matching row sets. Lost updates and write skew require attention beyond memorizing those names. Isolation implementations differ across databases. For example, PostgreSQL's repeatable read prevents phantom reads but can still permit serialization anomalies. Choose isolation and retry behavior based on the invariant. Reference [O30].

### D05 ** Optimistic versus pessimistic locking

Optimistic locking checks a version during an update and rejects stale writes; JPA often uses Version for this. It fits low-contention editing with retry or conflict resolution. Pessimistic locking acquires database locks before acting and can serialize a hot resource, but adds blocking and deadlock risk. Neither is a substitute for a transaction. A conditional update such as decrement where stock is sufficient can enforce a simple invariant efficiently. Ensure every write path follows the same concurrency protocol.

### D06 ** What causes the Hibernate N plus one problem

An initial query loads N parent records, then accessing each lazy association triggers another query. The result can be N+1 queries or more. Use a deliberate fetch join, entity graph, batch fetching or DTO projection according to the use case. Eager fetching everywhere often creates different performance problems. Be careful paginating a collection fetch join because joined rows do not map cleanly to parent-page limits. Measure generated SQL and query counts. A small development dataset can hide this issue until production.

### D07 Persistence context dirty checking and lazy loading

A persistence context tracks managed entities and can flush detected changes at appropriate points. flush sends changes to the database but is not necessarily commit. Detached entities are no longer automatically tracked. Lazy associations need an appropriate active persistence context; accessing one after it closes can fail. Map required data into DTOs inside an intentional service transaction. Keeping a session open through the web view can hide accidental queries and inconsistent data access rather than solve the boundary design.

### D08 Connection pool sizing and leaks

A connection pool bounds reusable database connections. More application threads than connections create acquisition wait; more connections than the database can handle create database contention. Size using measured active work and total replicas, not a large number per instance in isolation. Keep transactions short, close resources and inspect leak detection evidence carefully because a long legitimate transaction can look like a leak. Monitor active, idle, pending and acquisition time. Thread-pool growth and autoscaling can multiply database pressure unexpectedly.

### D09 Joins WHERE HAVING and NULL

INNER JOIN returns matching rows; LEFT JOIN preserves rows from the left even without matches. A predicate on the right table in WHERE can accidentally turn a left join into inner-join behavior; place it in ON when unmatched rows must remain. WHERE filters rows before grouping, while HAVING filters groups. SQL NULL uses three-valued logic, so use IS NULL rather than equals NULL. COUNT(*) counts rows; COUNT(column) ignores nulls. Explain these differences with a customer who has no qualifying orders.

### D10 ROW NUMBER RANK DENSE RANK and ties

ROW_NUMBER assigns a unique sequence within a partition, using a deterministic order if reproducibility matters. RANK gives tied values the same rank and leaves gaps; DENSE_RANK gives the same rank without gaps. For the third distinct salary use DENSE_RANK, not necessarily the third row. For one latest event per entity use ROW_NUMBER ordered by event timestamp and a stable tie-breaker. Window functions retain rows rather than collapsing them like GROUP BY. K16 and K17 include sample datasets and expected results.

### D11 Transactions with unique constraints and upserts

Use database constraints as the final enforcement of uniqueness. Checking for an existing row and then inserting is a race. An upsert or insert-on-conflict operation can express the intended behavior atomically, with database-specific syntax. Do not catch a duplicate exception inside a transaction and assume the transaction remains usable; some databases mark it failed until rollback. For idempotency, compare the original request hash as well as the key. A duplicate key with different business intent is a conflict, not automatic success.

### D12 DynamoDB keys indexes and consistency

Design partition and sort keys around known access patterns and avoid hot partitions caused by uneven traffic. Conditional writes can enforce version or uniqueness checks, and transactions support defined multi-item operations. Tables and local secondary indexes can support strong reads; global secondary indexes and streams use eventual reads. TTL deletion is asynchronous, so an expired idempotency record may still physically exist and must be handled by business logic. A scan is not a substitute for a well-designed keyed access pattern. Reference [O31].

### D13 Normalization denormalization and data ownership

Normalization reduces redundant facts and update anomalies; denormalization can improve reads at the cost of synchronization and repair logic. Store the authoritative value in a clear place and define how projections catch up and rebuild. A report projection may duplicate customer display names, while a payment ledger should preserve the historical facts required for audit. Do not join another service's private database because it is convenient. Publish a contract or build an owned projection and accept its explicit freshness model.

### D14 Safe schema migrations and operational queries

Use versioned migrations and review locks, backfill volume and mixed-version compatibility. Add nullable or default-compatible fields first, backfill in bounded batches, switch application behavior, then remove old fields after all consumers migrate. Index creation can have online or concurrent options with database-specific limitations. Test rollback or forward repair on realistic data. Production data changes need an identified scope, verification and recovery plan. Automatic ORM schema update is not a substitute for controlled production migrations.


## JavaScript TypeScript HTML and CSS

### F01 ** var let const scope and closures

var is function-scoped and behaves differently from block-scoped let and const. const prevents reassignment of the binding, not mutation of an object. A closure retains access to its lexical environment after the outer function returns. Closures power callbacks and Hooks but can capture an older render's values. In a loop, let creates per-iteration bindings where var can leave callbacks sharing one variable. Explain which value is captured and when the callback executes instead of saying closures merely remember everything.

### F02 ** Event loop promises and async await

JavaScript executes a task on its call stack, then processes queued microtasks such as promise continuations before taking later tasks according to the host's scheduling model. A long synchronous loop blocks interaction and rendering. async functions return promises; await suspends that function's continuation without blocking the thread as a Java sleep would. It does not make CPU-heavy work run in parallel. Use workers for suitable heavy computation. Browser and Node event-loop details differ, so state the environment. Reference [O32].

### F03 Equality truthiness and object identity

Strict equality avoids many coercions performed by loose equality. Objects compare by identity, so two object literals with the same fields are not strictly equal. Truthiness is convenient but can confuse zero or an empty string with absence. Use nullish coalescing when only null and undefined should trigger a default. React dependency comparisons use Object.is, whose edge cases differ from strict equality. A deep comparison is not automatically the right fix for unstable objects; often the better design is stable inputs or derived primitive values.

### F04 ** Promise all allSettled race and any

Promise.all fulfills when all inputs fulfill and rejects on the first observed rejection; it does not cancel the other operations. allSettled reports every outcome. race settles with the first settled promise, while any fulfills with the first fulfillment and rejects if all reject. Choose based on whether partial results are useful. Add explicit cancellation for cancellable requests and a total deadline where needed. Calling three awaits sequentially is different from starting independent requests together and awaiting their combined result.

### F05 ** Debounce versus throttle

Debounce waits until activity pauses before acting, useful for search input. Throttle limits action frequency during sustained activity, useful for scroll or resize handling. Define leading and trailing behavior and cancel pending work when a component unmounts. Debouncing requests does not prevent stale responses from arriving out of order; use cancellation or request-generation checks too. A debounced function recreated every render can defeat the intended timer behavior. K22 and K23 show the distinction in code.

### F06 TypeScript types interfaces unions and generics

TypeScript checks types during development; its ordinary type annotations disappear at runtime. Interfaces describe structural contracts, type aliases can express unions and other combinations, and generics preserve relationships between inputs and outputs. A discriminated union is useful for loading, success and failure states because each variant has the appropriate fields. unknown forces validation before use, while any disables checking. Typing a fetch response as Order does not validate external JSON; use runtime checks at trust boundaries.

### F07 Shallow copy deep copy and immutable updates

Object spread and array spread copy only one level. Updating a nested address requires copying the relevant nested object too if the old state must remain unchanged. JSON serialization is not a general deep-cloning solution because it loses or changes several value types and fails on cycles. Prefer small normalized state and targeted immutable updates. Structural sharing lets unchanged branches retain identity, which helps reason about React rendering and memoization. Mutating a prop is especially harmful because its owner may rely on the previous value.

### F08 Semantic HTML accessibility and forms

Use native buttons for actions, anchors for navigation and associated labels for inputs. Preserve keyboard navigation, visible focus, appropriate heading order and meaningful error messages. Announce asynchronous status when needed and move focus deliberately after dialogs or validation failures. ARIA supplements semantics but does not make a clickable div behave like a button automatically. Test with the keyboard and accessible queries. Accessibility is part of functional correctness for an enterprise UI, not a separate decoration after the component works.

### F09 CSS box model flex grid and responsive layout

The box model includes content, padding, border and margin; box-sizing: border-box makes declared dimensions include padding and border. Flexbox suits one-dimensional alignment, while Grid suits two-dimensional layout. Use responsive constraints and meaningful breakpoints instead of absolute positioning every element. Explain specificity and inheritance when styles conflict, avoiding escalating important rules. Test long text, narrow screens and browser zoom because enterprise data rarely matches short design placeholders. A loading state should not cause unnecessary layout jumps.

### F10 Browser storage cookies and front-end security

localStorage persists and is readable by JavaScript, so XSS can expose stored tokens. HttpOnly cookies prevent JavaScript reads but require correct CSRF and cookie handling. There is no universally safe token-storage choice independent of architecture. A backend-for-frontend can keep tokens server-side and expose a hardened session cookie. Keep secrets out of bundled code; build-time environment variables often become public JavaScript. Enforce authorization on the server even when the UI hides an action.


## React in depth

### R01 ** Components JSX props and state

A component describes UI for its inputs and current state. JSX is syntax compiled to React element creation, not an HTML string. Props come from the parent and should be treated as read-only. State belongs to a component position and changing it schedules rendering. Keep render logic pure: do not send requests or mutate external state during render. Split components around coherent UI responsibilities and data ownership, not every div. A reusable table should have a clear data and interaction contract rather than depend on hidden global state.

### R02 ** Rendering reconciliation and keys

Rendering computes the desired UI; committing applies the necessary host changes. A render does not mean every DOM node changes. React associates state with component type and position, with keys helping identify children. Use stable business IDs for reorderable lists; index keys can attach input state to the wrong row after insertion or sorting. Changing a key can intentionally reset state. Random keys force remounting and lose state. Keys are meaningful among siblings and are not a substitute for authorization or globally unique database design. Reference [O33].

### R03 ** How do state updates and batching work

Each render observes a snapshot of state. Calling setCount(count + 1) repeatedly in one handler can enqueue the same replacement value. Use setCount(c => c + 1) for an update derived from the previous value. React can batch updates to reduce work; do not depend on an immediate read of a state variable after setting it. Update objects immutably and avoid synchronizing duplicate state unnecessarily. The functional updater should be pure because development checks and scheduling may evaluate work more than once. Reference [O34].

### R04 ** When should you use useEffect

Use an Effect to synchronize with an external system after commit, such as a subscription or browser API. Specify all reactive dependencies used by the setup. Cleanup reverses the previous synchronization before a changed setup and on unmount. An empty dependency array is not a license to ignore changing inputs. Compute ordinary derived values during render and handle user-triggered mutations in event handlers. Effects are not a general replacement for data-flow design. K22 shows fetching with cleanup. References [O35, O36].

### R05 ** What are stale closures and how do you fix them

A callback captures values from the render in which it was created. An interval created once can keep using an old count. Use functional state updates when deriving from previous state, include reactive dependencies when the synchronization should change, or use a ref for a mutable latest value when that is the intended semantics. Do not suppress the dependency linter to make a warning disappear. Explain why the callback should or should not resubscribe. A ref avoids rendering, so it cannot replace state for values shown on screen.

### R06 Why does an Effect run twice in development

Strict Mode can run an extra setup-and-cleanup cycle in development to reveal missing cleanup and impure behavior. Production does not simply repeat all Effects in the same way. Make subscriptions reversible and make the application tolerate interrupted or repeated work. A ref that merely suppresses a second setup can hide a leak instead of fixing it. Avoid putting irreversible user actions such as submitting a payment into a mount Effect. Treat development behavior as a diagnostic signal, not a reason to disable Strict Mode by default. Reference [O35].

### R07 useRef versus useState

State changes schedule rendering and are appropriate for visible UI data. A ref retains a mutable value across renders without triggering rendering, useful for a DOM reference, timeout handle or request generation. Do not read and write mutable refs during render in ways that make output unpredictable. Example: use state for search text and a ref for an imperative focus target. If a displayed counter changes only in a ref, the UI will not automatically refresh. A ref also does not synchronize access to a server resource.

### R08 ** Controlled versus uncontrolled inputs

A controlled input receives its value from React state and reports changes through an event handler. It makes validation, derived UI and resetting explicit. An uncontrolled input holds its current value in the DOM and can be read through a ref or form APIs. Choose based on the form's requirements, avoiding accidental switches between controlled and uncontrolled modes. Associate labels, show field-level errors and preserve user input after recoverable failures. File inputs have browser security restrictions and need their own handling. See K24.

### R09 ** useMemo useCallback and memo

useMemo caches a calculation result; useCallback caches a function reference; memo can skip a component render when props are considered unchanged. These are performance tools, not correctness guarantees. A newly created object prop can defeat memoization, while a custom comparator that ignores a function prop can preserve a stale closure. Measure with the profiler before adding complexity. Projects using React Compiler may need less manual memoization, but do not assume it is enabled. Dependencies and semantic correctness still matter. References [O37, O38, O39].

### R10 Context reducer Redux and server state

Context distributes a value through the tree; it is not automatically a complete state-management solution. A reducer expresses state transitions and is useful for related updates. A store can help with complex shared client state and debugging. Server state has separate concerns: freshness, caching, deduplication, retries and invalidation, which a query library or framework data layer can manage. Keep local UI state local. Putting every keystroke into a large context can rerender many consumers and make ownership harder to understand.

### R11 ** Fetching data without stale response bugs

Represent loading, success, empty and error states. On input change, cancel the previous request with AbortController and guard against obsolete completion before updating state. Check response.ok because fetch does not reject merely for an HTTP 404 or 500. Prevent older results from being displayed for a newer query. Debounce typing separately from response ordering. A cache or framework data layer can add request deduplication and freshness policies, but does not remove authorization requirements. K22 includes a complete component with these behaviors.

### R12 ** Custom Hooks and the rules of Hooks

Custom Hooks extract reusable stateful logic, not shared state by default: two callers normally get independent state instances. Call ordinary Hooks at the top level of function components or custom Hooks, not conditionally or in loops. Stable call order lets React associate Hook state with calls. A Hook should expose a small meaningful API, such as status, data and refresh, instead of every internal setter. Avoid an overly generic useEverything hook that hides unrelated effects and makes dependencies impossible to reason about.

### R13 Error boundaries and asynchronous errors

An error boundary renders a fallback for errors in its descendant rendering lifecycle according to React's boundary behavior. It does not generally catch every error from event handlers, arbitrary asynchronous callbacks or server rendering. Handle expected request failures in application state and event-handler promises. Place boundaries where the rest of the page can still be useful and provide a meaningful retry or reset path. Log a safe component context and trace identifier. A blank fallback that hides all failures is poor operational behavior. Reference [O40].

### R14 Routing lazy loading and Suspense

A router maps URLs to views and should preserve meaningful navigation, refresh and deep-link behavior. Lazy-load route code when it reduces initial work, with a useful loading fallback. Suspense coordinates loading for supported lazy components and data integrations; an arbitrary fetch in an Effect does not automatically activate it. Handle authorization on the server even if a route guard hides a page. Avoid loading a large application shell just to show a small login or error page. Measure bundle and network performance before splitting every component.

### R15 Performance of large tables and lists

Start with pagination or virtualization when the DOM would otherwise contain thousands of rows. Use stable keys, keep expensive transformations out of repeated hot paths, and avoid rerendering unrelated rows because a broad state value changes. Profile actual commits and browser layout. Virtualization has accessibility, variable-height and keyboard-navigation considerations. Server-side filtering may be more efficient than downloading all data and filtering in the browser. Memoization cannot compensate for an API returning a huge unnecessary payload.

### R16 Optimistic updates and failure recovery

An optimistic update shows a predicted result before the server confirms it. Use it when the action is likely to succeed and can be reconciled safely. Retain enough previous state or mutation metadata to roll back, invalidate or refetch after failure. Concurrent mutations make naive snapshot rollback risky because it can erase a later successful update. Use stable request IDs, server versions and ordered reconciliation. For a payment or irreversible action, show pending confirmation rather than confidently displaying completion based only on a local prediction.

### R17 React security token handling and protected data

Rendering text normally escapes it, but dangerous HTML insertion and unvalidated navigation targets create risk. Never put service credentials in a front-end bundle. Treat client-side roles as presentation hints; the API enforces ownership and permissions. Choose a session or token architecture deliberately, including XSS, CSRF and logout behavior. Avoid sensitive data in URLs, analytics and error logs. On tenant or user change, clear or correctly key cached server data so one identity does not see another identity's previous results.

### R18 Testing React behavior

Render the component, interact as a user through accessible labels or roles, and assert visible outcomes. Mock the network boundary for predictable response, error and delay cases. Test loading, no data, failure, retry, keyboard behavior and stale-response protection. Avoid asserting internal Hook counts or implementation details that do not affect behavior. Use a few end-to-end flows for routing and authentication integration. For debounced UI, control timers carefully and flush asynchronous work according to the testing framework's supported APIs.

### R19 Server rendering hydration and server components

Server rendering generates initial HTML; hydration attaches client behavior to compatible rendered output. A mismatch can occur when server and client initial output differ, such as rendering random or local-time-dependent text without coordination. Server Components are a separate architecture concept that runs selected component work on the server under a supporting framework; they are not simply ordinary client components with useEffect removed. Keep browser APIs in client-compatible code. For this JD, master client React first, then describe these concepts without claiming the client uses them.

### R20 ** How would you structure a React enterprise application

Organize by business feature with shared UI and API infrastructure where genuinely reusable. Keep typed API models, validation and server-state management distinct from local form and navigation state. Provide consistent loading, error and permission states. Use a small design system, accessible components, route-level code splitting and clear test boundaries. Centralize authentication integration without making a global context own every feature. Walk through one complete flow from form input to API validation, transaction, event processing and user-visible status; that demonstrates full-stack understanding.


## Angular comparison for a React focused interview

### G01 Angular versus React and AngularJS

React focuses on composing UI with a broader ecosystem of libraries. Angular supplies a more integrated framework with dependency injection, templates, routing and forms. AngularJS is the older, distinct 1.x framework; its digest-cycle explanations should not be presented as modern Angular internals. Choose based on team and application needs rather than declaring one universally better. In this interview, explain your strongest React experience and give an honest account of Angular familiarity instead of implying equal hands-on depth.

### G02 Components templates dependency injection and standalone structure

Angular components combine a class, template and metadata. Inputs and outputs define parent-child communication, and injected services share capabilities according to provider scope. Standalone component patterns reduce reliance on NgModule-centric composition in modern applications, while older projects may still use modules. Understand the actual project version. Keep business rules in appropriately scoped services and avoid mutable global state masquerading as dependency injection. A service's provider placement can change whether components share an instance.

### G03 Observables promises and HTTP cancellation

A promise represents one eventual result; an Observable can represent a stream and supports operators and unsubscription. Angular HttpClient returns Observables, and each subscription can issue a new request. For search, debounce and switchMap can switch to the newest request, while an async pipe or lifecycle-aware cleanup avoids abandoned subscriptions. Cancellation stops client observation and may abort transport, but does not guarantee a server-side mutation is undone. Handle errors inside the intended stream boundary so one failure does not permanently terminate future searches. Reference [O41].

### G04 Signals change detection and immutable updates

Signals track values and notify consumers when they change; computed values express derivation. They complement rather than universally replace asynchronous streams. Change-detection behavior depends on Angular version and configuration, including OnPush or zoneless approaches. Use immutable updates and stable identities where required by the chosen state model. Do not describe every modern Angular app as relying on the old AngularJS digest cycle. Explain which component consumes a value and what event causes its view to update. Reference [O42].

### G05 Reactive forms interceptors and route guards

Reactive forms model form state and validators explicitly, useful for dynamic enterprise forms. Interceptors can attach intended authentication information, trace context or shared error handling to HTTP calls. A route guard controls navigation but is not server authorization. Keep retry policies safe for each method and avoid a global interceptor retrying non-idempotent writes blindly. Handle loading, invalid, submitting and failed states accessibly. These same design concerns map to React even though framework APIs differ.


## Testing DevOps Docker and Kubernetes

### V01 JD Unit integration contract and end to end tests

Unit tests validate small logic quickly with controlled dependencies. Integration tests verify real boundaries such as persistence, serialization or a Spring context. Contract tests check producer-consumer assumptions. End-to-end tests exercise critical flows through deployed components. Balance them by risk and speed, not a universal percentage. A mocked repository cannot prove an index, lock or transaction works. A slow full-stack test for every branch makes feedback expensive. Identify the smallest test that can expose each important failure.

### V02 JUnit Mockito and meaningful mocking

Use arrange, act and assert with descriptive cases and deterministic fixtures. Mock a boundary when controlling its behavior isolates the logic under test; do not mock every object. Verify observable results and essential interactions, such as publishing only after a successful business decision. Overly specific call-order checks make harmless refactoring fail. Test exceptions and empty inputs alongside success. Use parameterized tests for genuine input families and assert causes or domain codes when they are part of the contract.

### V03 JD How do you test a Spring service and REST endpoint

Test business logic without Spring when possible. Use a web slice for routing, validation, JSON and security behavior; use persistence tests against the intended database engine for query and constraint semantics. A full context test validates wiring and a small number of complete paths. Be aware that transactional tests that roll back can hide commit-time behavior and lazy-loading mistakes. Test the actual proxy when verifying Transactional or Async behavior. K19 lists concrete request and concurrency test cases.

### V04 Testcontainers and cloud test doubles

Containers can provide realistic databases or brokers with reproducible versions. Local AWS emulators are useful for development but may not fully reproduce IAM, KMS, service quotas and integration behavior. Use fakes for pure business logic and a small controlled real-cloud test suite for critical policy and delivery semantics. Separate credentials and resources from production. Avoid tests that depend on shared mutable queues and random timing. Document which guarantees were verified locally and which require an integration environment.

### V05 Load stress soak and resilience tests

A load test measures behavior at expected demand; stress testing explores overload; soak testing reveals long-term resource growth. Resilience tests inject delays, failures and restarts to validate recovery. Define arrival pattern, realistic payloads, data distribution and pass criteria before running. Measure p95/p99, errors, saturation, queue age and business correctness. A closed-loop generator can understate latency under overload, so understand the load model. Confirm retries and caches behave realistically rather than giving the system an artificial easy path.

### V06 JD Describe a CI CD pipeline for this application

Build reproducibly, run unit and relevant integration tests, check static quality and dependencies, create a versioned artifact, and deploy through controlled environments. Include schema compatibility, configuration validation, smoke tests and a progressive rollout where justified. Keep secrets out of source and build output. Associate every deployment with commit, artifact digest and migration version. Rollback must consider data changes and event contracts. Do not rebuild different bytes for each environment when promoting the same release artifact is possible.

### V07 Docker image and JVM container practices

Use a trusted small runtime image, run as a non-root user where possible, copy only required artifacts and set an explicit entrypoint that handles signals correctly. Separate build tools from the runtime image using a multistage build. Account for heap and native memory within the container limit. Send logs to the platform's expected stream and avoid writing essential state to an ephemeral filesystem. Pin and maintain dependencies, scan images and test graceful termination. A container is not a VM with unlimited resources.

### V08 Kubernetes Deployment Service ConfigMap and Secret

A Deployment manages desired replicas and rollout of pods. A Service provides stable routing to selected pods. ConfigMaps provide configuration; Secrets are a sensitive-data mechanism whose protection still depends on cluster access and encryption controls. Pods are replaceable, so durable state belongs elsewhere or on deliberately managed storage. Requests guide scheduling and limits constrain resource use. A high limit does not guarantee dedicated capacity. Use workload identity integration for AWS access rather than distributing long-lived AWS keys into every pod.

### V09 JD Liveness readiness startup probes and graceful shutdown

A startup probe accommodates initialization. Readiness controls traffic eligibility, and liveness controls restart decisions. Keep their failure semantics distinct. On termination, stop accepting new work, allow or safely cancel in-flight work within the grace period, and close resources. Queue workers must avoid acknowledging unfinished messages. Bad liveness checks can create restart storms during a shared dependency outage. Validate drain behavior during a real rolling update, not only when stopping the process from an IDE.

### V10 Autoscaling resource limits and bottlenecks

Scale on signals connected to the workload, such as CPU, request concurrency or queue age, while respecting downstream capacity. More replicas multiply connection pools, caches and scheduled tasks. CPU throttling can increase latency even when application code is unchanged; memory-limit kills need native as well as heap accounting. Horizontal scaling cannot repair a serial lock or a single FIFO message group. Include stabilization and capacity margins for bursts, and validate the scaling loop rather than assuming the autoscaler responds instantly.

### V11 Git branching conflicts and release hygiene

Keep changes reviewable, write commits around coherent behavior and run appropriate checks before merging. Resolve conflicts by understanding both intended changes, not mechanically choosing one side. Avoid rewriting shared history without coordination. For an urgent fix, use the team's release path, verify the specific regression and ensure the fix reaches the main branch. Pull request descriptions should explain the problem, resulting behavior, validation and material risks. A green pipeline does not replace reviewing authorization, data migration or failure semantics.

### V12 Agile estimation and definition of done

Clarify acceptance criteria, dependencies and uncertainty before estimating. Break work by observable behavior, and use a time-boxed investigation when the unknown is material. A useful definition of done includes reviewed code, appropriate tests, operational readiness and documented contract changes. Raise blockers early with options and consequences. During production incidents, communicate impact and recovery work without hiding it to preserve sprint metrics. Senior engineers connect delivery commitments to technical evidence rather than promising a date without understanding the work.


## Production incident scenarios

### P01 JD A service suddenly returns many errors what do you do first

Establish severity, affected users, start time and whether writes or data correctness are at risk. Check recent deployments and dependency health, and appoint clear incident ownership and communication. Mitigate through a justified rollback, traffic reduction or feature disablement while preserving useful evidence. Compare error types, routes, versions and availability zones. Do not restart everything before checking whether that will erase evidence or amplify load. After stabilization, reconstruct the causal chain, fix the defect and add a targeted prevention or detection improvement.

### P02 ** API latency rises but CPU is low how do you investigate

Split latency into request queueing and service time, then inspect traces for slow downstream spans. Check servlet/executor queues, HTTP pool acquisition, database pool wait, database locks and DNS or network delays. Take repeated thread dumps and look for many requests waiting on the same resource. If a database query slowed after a release, roll back or constrain the affected path while validating its plan. Adding application threads may increase waiting. Confirm recovery with p95/p99 and completion rate, not CPU alone.

### P03 ** CPU is near maximum with frequent GC what do you do

Check traffic and deployment changes, GC pause and allocation rates, live-set size and hot code samples. High allocation with a stable post-GC live set differs from a growing retention leak. Look for oversized payloads, repeated transformations, excessive boxing or logging. Use a bounded JFR recording or profiler suitable for the environment. Mitigate overload while investigating. A larger heap can change GC behavior but may breach container memory limits; choose a fix based on evidence and verify it under sustained load.

### P04 JD A pod is OOMKilled while heap charts look normal

OOMKilled is a container-level observation. Compare the container limit with total process RSS, heap commitment, direct buffers, thread stacks, metaspace and other native memory. Check thread count and recent changes to buffer or networking libraries. Use native memory tracking if enabled and corroborate with operating-system and container metrics. JVM heap dumps may be unavailable because the kernel terminated the process. Adjust the total memory budget and fix the source of growth; do not set Xmx equal to the entire container limit.

### P05 JD SQS backlog grows but workers appear healthy

Compare arrival and completion rates, oldest-message age, visible and in-flight counts, retries and DLQ growth. Check whether each worker is waiting on database connections or a rate-limited API. Inspect event-source concurrency settings, function throttles and FIFO group distribution. A single hot group or poison record can limit progress despite spare compute. Increase concurrency only if dependencies can absorb it. Set a backlog-drain target and calculate required excess completion capacity, then watch correctness and retry amplification during recovery.

### P06 JD The same payment is processed twice

Stop the affected path or apply a safe guard if duplicate financial effects continue. Correlate business IDs, idempotency keys, queue deliveries, transaction commits and provider responses. Common causes include marking processed outside the effect transaction, using transport IDs instead of business IDs, or retrying an uncertain remote result with a new key. Repair customer impact through the approved process. Implement durable idempotency and provider reconciliation, then test the crash after commit but before acknowledgement. FIFO alone is not a sufficient fix.

### P07 JD Lambda suddenly gets AccessDenied after a deployment

Compare the deployed role ARN, environment configuration, bucket/key path, Region and KMS key with the last working version. Check whether a new operation requires a different action or resource ARN. Inspect IAM, bucket, key and endpoint policy layers and relevant audit events. Reproduce with the actual workload identity in a controlled environment. Restore the intended least-privilege permission or roll back the misconfiguration. Avoid broadening permissions until the error disappears, because that hides the cause and can create a lasting exposure.

### P08 JD A database connection pool is exhausted

Check active and pending connections, acquisition time, transaction duration and query waits. Determine whether connections are leaked, legitimate transactions are slow, or traffic exceeded capacity. Thread dumps may show many requests blocked acquiring a connection, while database views reveal locks or long-running statements. Mitigate through traffic control or a targeted rollback. Increasing pool size is justified only if the database has headroom and the original sizing was wrong. Count all application replicas and background workers before changing it.

### P09 JD A React search page shows results for the wrong query

Reproduce with network throttling: request A starts, request B starts, B returns, then A overwrites it. Inspect the Effect dependencies and whether the component cancels or ignores obsolete requests. Add AbortController and a request or query guard, and keep displayed data tied to the query that produced it. Debouncing reduces request count but does not guarantee response order. Test the reversed completion sequence. Also check that cache keys include tenant and filter parameters, since an incomplete cache key creates a similar symptom.

### P10 CloudWatch logs metrics and traces in one investigation

Use a metric to identify when and where behavior changed, a trace to locate the slow or failing dependency, and structured logs to explain the exact request or event. Query a narrow time range and relevant log groups. A Logs Insights query can group safe error codes or compute duration percentiles from numeric fields. CloudTrail concerns AWS API activity and audit, while CloudWatch is used for operational logs and metrics; their purposes overlap only in specific integrations. Reference [O43].

```text
fields @timestamp, route, durationMs, errorCode, traceId
| filter service = "orders"
| stats count(*) as requests,
    pct(durationMs, 95) as p95 by bin(5m), route
```

### P11 Root cause analysis versus blame or symptoms

A useful RCA records impact, timeline, detection, mitigation, contributing conditions and the mechanism that caused the failure. Five whys is a prompt, not a requirement to force a single linear cause. Distinguish trigger from vulnerability: a traffic spike may trigger an unbounded queue design defect. Assign corrective actions with owners, verification and due dates. Separate prevention, detection and mitigation improvements. Avoid claims such as human error fixed by being careful when the system allowed an unsafe change without useful feedback.

### P12 On call tradeoffs and safe mitigation

Choose the lowest-risk action that reduces current customer impact with the available evidence. A rollback can be unsafe after an incompatible schema change; a restart can temporarily clear a leak while losing queued in-memory work. State the uncertainty, expected effect and rollback path of the mitigation. Preserve essential diagnostics without delaying urgent recovery unnecessarily. Communicate concise updates with impact and next decision time. Afterward, verify business reconciliation, because a green dashboard does not prove all accepted jobs or payments completed correctly.


## Worked system design interviews

Use the same speaking sequence for each design: clarify requirements, estimate load, define APIs and state, draw the main flow, explain correctness under failure, then discuss security, operations and tradeoffs. The numerical workloads below are illustrative assumptions for practice, not facts about CGI or your projects.

### S01 JD Design a secure document upload and processing platform

Requirements and assumptions. Authenticated users upload files, see processing status and download approved results. Assume 10,000 uploads per day, a 20 MB average file, a 100 MB maximum and a burst of 20 upload starts per second. Average daily input is about 200 GB before versions, replicas and derived output. Ask about retention, malware scanning, accepted formats, tenant isolation and processing deadlines. A scanner must fit its compute and execution constraints; use container workers for jobs unsuitable for Lambda.

API and data. POST /documents accepts filename, declared size and checksum and returns a document ID plus short-lived upload instructions. GET /documents/{id} returns status. POST /documents/{id}/download creates authorized download access for a clean object. Metadata includes document_id, tenant_id, generated object key, object version, expected checksum, status, timestamps and a version counter. A client-supplied tenant ID never overrides authenticated tenant identity.

Flow. The React UI requests upload authorization. Spring Boot authorizes the tenant, creates a PENDING_UPLOAD record and presigns a private S3 upload to a unique key with the required encryption headers. The browser uploads directly, avoiding application-heap buffering. An S3 event reaches a queue; a worker verifies object metadata, scans or processes it, and conditionally changes status. The browser polls with backoff or receives an authorized update. Only CLEAN or READY objects can receive download permission.

![Secure document upload design](diagrams/upload.png)

Correctness. Treat notifications as duplicated and unordered. Identify work by document and object version, and conditionally claim a processing lease. Persist completion and its output identity; a restarted worker checks committed state before repeating. Handle the crash after writing output but before updating metadata with deterministic output keys or reconciliation. A scheduled reconciler finds old PENDING_UPLOAD and PROCESSING records and checks storage or lease state. Expire abandoned upload intents and abort unused multipart uploads.

Security. Keep buckets private with public access blocked, workload roles, TLS policy and an appropriate KMS key policy. Sign the required operation and headers, keep URL expiry short and never log it. Validate actual file type and size, not just browser declarations. Quarantine new files and serve untrusted content from an appropriate origin. For stronger upload-size enforcement, choose a supported policy-based upload mechanism or verify and reject oversized content after upload; a normal presigned PUT is not an arbitrary size-policy engine.

Scale and operations. Scale workers from queue age and downstream capacity, not only queue length. Track upload completion rate, oldest pending job, scan failure rate, KMS denials and DLQ count. Lifecycle rules control costs. A burst of 20 starts per second at 20 MB represents about 400 MB per second of incoming object traffic if sustained, so network and worker capacity assumptions must be explicit.

Follow-up answers. If the browser reports success but no event arrives, reconciliation recovers the orphaned state. If the same URL is used twice, it is not inherently one-time; unique keys, version checks and workflow rules control acceptance. If KMS is disabled, reads and writes can fail; alert and repair authorized key configuration rather than changing the bucket to public. If processing is too long for the chosen function mode, use a container or workflow execution with the same durable state machine.

### S02 ** Design an order workflow with inventory and payment

Requirements. Accept orders without duplicate charges, reserve stock, authorize payment, and report a truthful state. Clarify whether payment authorization or capture happens first, when reservations expire, and which actions can be compensated. Assume 100 new orders per second at peak with occasional traffic bursts. A 300 ms acceptance path implies around 30 average in-flight acceptance requests, but database and external-provider latency determine actual headroom.

API and state. POST /orders requires an Idempotency-Key; GET /orders/{id} returns PENDING, RESERVED, PAYMENT_AUTHORIZED, CONFIRMED, FAILED or a reconciliation state. Store the idempotency key scoped to tenant and operation with a request hash. Order creation and an outbox event commit together. Each service owns its data and consumes stable event or command IDs.

![Order saga with compensation](diagrams/orders.png)

Workflow. A persisted orchestrator requests an inventory reservation, then payment authorization, then confirmation. Each command is idempotent. If stock is unavailable, fail without charging. If authorization fails, release the reservation. If confirmation fails after authorization, retry safely or void authorization according to policy. Capture may be a later step. Persist the current step, version, deadlines and correlation IDs so a restart resumes from durable state.

Failure detail. A payment request timeout means unknown outcome, not definite failure. Query the provider using the same idempotency key before making a new charge or deciding compensation. If a worker crashes after a local commit but before acknowledgement, replay is safe through an inbox constraint. If publication succeeds before the outbox relay marks it sent, the duplicate is expected. Reservation expiry races require conditional version or state checks so an expired reservation cannot be confirmed silently.

Data and boundaries. Inventory atomically checks and reserves available quantity. Orders does not edit inventory tables directly. A provider payment identifier and immutable audit records support reconciliation. Keep a unique business payment intent even if transport attempts have different IDs. Use a state transition table rather than letting any event set any status.

Operations and security. Authorize tenant access, protect payment data through the provider's approved integration, and avoid sensitive payloads in messages. Monitor age by saga state, reservation expiration, duplicate suppression, compensation failure and provider reconciliation backlog. Retry budgets should respect the business deadline and provider limits. Provide an operator workflow for unresolved cases.

Follow-up answers. A distributed database transaction across all services is usually inappropriate for this independently deployed external-provider flow. FIFO can order events per order but does not solve unknown payment outcomes. Choreography can work for a small flow, while orchestration often makes a multi-step business workflow and its timeout logic easier to observe. The tradeoff is explicit coordinator ownership and availability, which must itself be durably designed.

### S03 JD Design asynchronous report generation

Requirements. A user submits a potentially expensive report, sees progress and later downloads it. Clarify maximum dataset size, allowed staleness, snapshot consistency, cancellation and retention. Assume 2,000 reports per day averaging 30 seconds, with a burst of 20 submissions per second. Sustained peak demand at that duration would require roughly 600 concurrent executions; the daily average does not justify provisioning or accepting that burst without a queuing policy.

Contract. POST /reports validates filters and permissions, stores a job and outbox event, and returns 202 with Location pointing to GET /reports/{id}. Status includes queued, running, succeeded, failed and cancellation requested, with safe error details. Store owner, immutable requested parameters, data snapshot or cutoff, progress, output key, attempt and lease expiration. The UI displays pending until the server confirms completion.

Workers and data. Publish accepted jobs to SQS and let bounded workers claim them. Stream database results in suitable pages and stream or multipart-write output to S3. Avoid holding one huge transaction and connection for an hour. If a consistent report is required, choose a snapshot, immutable source version or domain-specific cutoff with known semantics. Paginating changing data without such a rule can omit or repeat rows.

Correctness and cancellation. Stable job IDs make retries idempotent; attempt-specific temporary output can be promoted through a committed metadata pointer. Workers periodically renew leases and check cancellation at safe boundaries. Cancellation is cooperative and races with completion, so use conditional state transitions and define which terminal outcome wins. A failed worker must not leave a job permanently running. Reconciliation checks expired leases and incomplete outputs.

Scale and observability. Bound concurrency by database capacity and allocate fair per-tenant quotas. Alert on oldest queued job, processing percentiles, repeated failures and orphaned outputs. Separate small interactive reports from heavy batch reports if their service levels differ. Expire output objects and metadata according to policy, including versioned storage where applicable.

Follow-up answers. Email completion is a separate idempotent notification, not part of the report transaction. A client retry after a lost 202 response uses an idempotency key to discover the existing job. A user who loses access while a report is running must be reauthorized on download, with policy deciding whether the generated artifact remains available. Progress can be approximate but must not claim completion before the output is committed and accessible.

### S04 ** Design a notification system with email SMS and push

Requirements. Receive business notification intents and deliver through selected channels, respecting preferences, opt-outs and urgency. Clarify acceptable duplicate notifications, provider limits, scheduling, localization and audit retention. Use SNS with separate SQS queues or an explicit routing service so each channel has independent buffering and scaling. A single queue with competing email and SMS workers would send work to only one worker rather than both.

State model. A notification intent has a stable business ID, tenant, recipient reference, template version and allowed channels. Each channel delivery has its own unique key, attempt count, provider ID and state such as pending, sent, delivered or failed. Avoid storing unnecessary personal data in the event. Resolve approved contact details and preferences at the intended stage with a documented policy for late preference changes.

Workflow and failures. A worker claims a delivery, renders a versioned template and sends through a provider adapter. Use a provider idempotency key if available. If the provider accepted a request but the response was lost, reconcile using provider identifiers or accept a documented duplicate-risk policy; a local sent flag cannot atomically encompass an arbitrary external send. Webhooks may duplicate or arrive out of order, so validate their signature and use conditional state updates.

Capacity and fairness. Rate limit per provider, channel and tenant. A provider outage should not consume every application's worker thread or block unrelated channels. Apply backoff and circuit breaking, with a DLQ for persistent errors. Separate invalid recipient failures from temporary provider failures. A preference or template error should not be retried forever.

Operations. Measure accepted intents, delivery attempts, provider acceptance, confirmed delivery where supported, failure reason and queue age. These are different stages; provider acceptance is not necessarily human receipt. Controlled replay must preserve the original business identity and avoid sending obsolete urgent alerts days later.

Follow-up answers. For an emergency notification, give it an explicit priority path with a bounded capacity policy rather than assuming a queue is naturally priority ordered. For exactly once email delivery, explain the external uncertainty and provider-dependent guarantees instead of promising it. For user opt-out, define which mandatory transactional notices differ from optional communication and apply the actual product policy.

### S05 JD Design a React dashboard with a Spring aggregation API

Requirements. A user sees account summary, recent transactions and alerts. Some widgets may be temporarily unavailable, but permissions and balances must remain accurate. Clarify freshness and latency targets. Assume a 1 second API deadline and independent dependencies whose typical latencies are 100 to 300 ms. Sequentially calling all three consumes the sum; bounded parallel calls can approach the slowest plus overhead, subject to contention and actual tail latency.

API. GET /dashboard returns a versioned response with per-section status, freshness timestamp and data. A partial response explicitly identifies unavailable optional sections rather than filling them with misleading defaults. The backend derives tenant and identity from validated authentication and enforces each underlying permission. Use cursor pagination for recent transactions and avoid returning the full history in the initial payload.

Execution. The aggregation service gives dependencies sub-deadlines within the total budget, uses isolated bounded clients or executors, and cancels or stops waiting when the deadline expires. A circuit breaker can suppress calls to a failing optional service. Cache only data whose staleness and authorization scope permit it. A cached balance must not be silently presented as current if the business contract requires live data.

![Dashboard deadlines and partial results](diagrams/dashboard.png)

React. Keep widget loading, empty, stale, error and ready states explicit. Key cached queries by user, tenant and filters. Cancel obsolete requests during navigation and prevent an old completion overwriting a new selection. Use stable row keys and pagination or virtualization for large tables. Maintain keyboard navigation and accessible error/retry controls. Avoid one large context update rerendering every row on each keystroke.

Security and operations. A backend-for-frontend can manage browser session concerns and reduce token exposure, with CSRF protection appropriate to its cookies. Trace the dashboard request across downstream spans and record per-widget latency and error rates. Profile browser rendering separately from network waiting. Use contract and integration tests for partial response behavior and authorization.

Follow-up answers. If one dependency exceeds its budget, show a labeled unavailable optional widget; fail the whole operation only when its data is essential to correctness. Promise.all or CompletableFuture.allOf does not by itself implement this policy or cancel remote calls. If a user changes account quickly, tie results to the selected account and request generation. If dashboard traffic spikes, preserve downstream capacity through admission limits and semantically valid caching.

### S06 JD Design a safe account transfer service

Scope. Begin with transfers between accounts owned by one service in one relational database. If accounts live in separate ledgers or external institutions, this becomes a different workflow with settlement and reconciliation; do not silently extend a local ACID design to that case. Clarify currencies, overdraft rules, audit requirements, maximum amounts and duplicate-request behavior.

Contract and model. POST /transfers requires an idempotency key and contains source, destination, amount and currency. Store a transfer record, immutable balanced ledger entries and the idempotency outcome. A request hash prevents reuse of one key for a different transfer. Money uses exact decimal or validated minor units. Authenticate the actor and authorize the source account; destination existence alone does not establish permission to debit.

Transaction. Acquire account rows in a consistent ID order or use a correctly designed serializable/conditional update approach. Validate currency and available funds, create balanced debit and credit entries, update any maintained balances, write the transfer and outbox record, and commit. On a deadlock or serialization failure, retry the entire transaction with a bound and the same business key. Never retry only half the transfer.

![Local transfer transaction](diagrams/transfer.png)

Invariants. Total value is conserved within the same currency except explicit fee entries. Each transfer has exactly one committed business identity. Balances and ledger entries cannot diverge across a partially committed operation. A unique constraint and transaction enforce these rules across all service replicas; synchronized on one JVM cannot. Reversals should be new traceable entries rather than editing historical ledger facts.

Failure and operations. A response lost after commit is handled by looking up the idempotency result. Publish downstream notifications via outbox after the local transaction. Reconciliation verifies balances against ledger sums and investigates discrepancies. Protect audit data and log references rather than unnecessary sensitive values. Monitor lock wait, conflicts, unknown outcomes and invariant checks.

Follow-up answers. Optimistic version checks suit lower contention but require a retry policy; deterministic row locking makes the critical sequence clearer when contention is known. For external transfers, maintain pending settlement states and use provider idempotency and reconciliation rather than keeping a local database transaction open during a network call. A user retry must return the committed result without performing another debit.


## Coding questions with worked solutions

The companion source bundle contains the complete files and executable checks. Try each problem from a blank editor before reading its solution. Core Java methods below belong to InterviewSolutions.java and use its standard Java imports. Framework examples are explicitly labeled integration templates. Complexity excludes network and database work unless stated. Expected hash-table complexity assumes reasonable hashing.

### K01 ** Find the first nonrepeating character

Contract. Return the first Unicode code point that occurs once, or an empty OptionalInt. Null is rejected. A code point is not always a complete user-perceived grapheme, so clarify the text requirement.

Approach. Count code points in insertion order, then return the first count of one. For swiss the result is w; for aabb there is no result. A frequency array is simpler only when the alphabet is explicitly bounded.

```java
public static OptionalInt firstUniqueCodePoint(String text) {
    Objects.requireNonNull(text, "text");
    Map<Integer, Integer> counts = new LinkedHashMap<>();
    text.codePoints().forEach(cp -> counts.merge(cp, 1, Integer::sum));
    for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
        if (e.getValue() == 1) return OptionalInt.of(e.getKey());
    }
    return OptionalInt.empty();
}
```

Cost and tests. O(n) expected time and O(u) space for u distinct code points. Test empty input, all duplicates, one character and supplementary Unicode characters. Follow-up: to find the first duplicate encountered while scanning, maintain a Set and return the first code point whose add returns false; that is a different question from first nonrepeating.

### K02 ** Find two indices whose values sum to a target

Contract. Return one pair of distinct indices, or an empty array if none exists. Values may repeat and may be negative. The target is long so a sum need not fit int.

Approach. Before adding each value to the map, look up its complement among earlier elements. This prevents using the same index twice. For [2,7,11,15] and 9, return [0,1]. Use long arithmetic to avoid a false match caused by integer overflow.

```java
public static int[] twoSum(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> seen = new HashMap<>();
    for (int i = 0; i < values.length; i++) {
        long needed = target - values[i];
        if (needed >= Integer.MIN_VALUE && needed <= Integer.MAX_VALUE) {
            Integer j = seen.get((int) needed);
            if (j != null) return new int[] {j, i};
        }
        seen.putIfAbsent(values[i], i);
    }
    return new int[0];
}
```

Cost and tests. O(n) expected time and O(n) space. Test [3,3] with target 6, empty input, no solution, negative values and Integer.MAX_VALUE plus 1. If input is sorted and only values are required, two pointers reduce extra space to O(1); sorting first changes time and original-index handling.

### K03 ** Longest substring without repeated characters

Approach. Maintain a sliding window and the latest index of every code point. When a duplicate appears inside the window, move the left edge past it. Never move left backward: abba exposes that bug. Return length in code points, not UTF-16 code units.

```java
public static int longestUniqueSubstring(String text) {
    Objects.requireNonNull(text, "text");
    int[] cps = text.codePoints().toArray();
    Map<Integer, Integer> last = new HashMap<>();
    int left = 0, best = 0;
    for (int right = 0; right < cps.length; right++) {
        Integer previous = last.put(cps[right], right);
        if (previous != null) left = Math.max(left, previous + 1);
        best = Math.max(best, right - left + 1);
    }
    return best;
}
```

Example. abcabcbb returns 3. For abba, the last a was before the current left edge, so the best remains 2. Time is O(n) expected. The shown code allocates the code-point array, so total extra space is O(n), even though the map itself is O(u). Test repeated characters, empty input and supplementary characters. Returning the actual substring additionally requires tracking the best window and translating code-point offsets appropriately.

### K04 ** Sort employees deduplicate group and find second salary

Requirements. Sort salary descending, then name ascending, then ID. Deduplicate by employee ID preserving the first record. Sum payroll by department. Find the second distinct numerical salary, treating 100.0 and 100.00 as the same amount. These are explicit business choices; ask whether the interviewer wants latest rather than first duplicate retention.

```java
public static final class Employee {
    final long id;
    final String name, department;
    final BigDecimal salary;
    public Employee(long id, String name, String department, String pay) {
        this.id = id;
        this.name = Objects.requireNonNull(name);
        this.department = Objects.requireNonNull(department);
        this.salary = new BigDecimal(pay);
    }
}
public static List<Employee> sortedEmployees(List<Employee> input) {
    return input.stream().sorted(
        Comparator.comparing((Employee e) -> e.salary).reversed()
            .thenComparing(e -> e.name).thenComparingLong(e -> e.id))
        .collect(Collectors.toList());
}
public static List<Employee> distinctEmployees(List<Employee> input) {
    Map<Long, Employee> byId = input.stream().collect(Collectors.toMap(
        e -> e.id, e -> e, (first, later) -> first, LinkedHashMap::new));
    return new ArrayList<>(byId.values());
}
public static Map<String, BigDecimal> payroll(List<Employee> input) {
    return input.stream().collect(Collectors.groupingBy(
        e -> e.department,
        Collectors.reducing(BigDecimal.ZERO, e -> e.salary,
                            BigDecimal::add)));
}
public static Optional<BigDecimal> secondDistinctSalary(
        List<Employee> input) {
    return input.stream().map(e -> e.salary.stripTrailingZeros())
        .distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
}
```

Explanation. Comparator chaining makes ties deterministic. toMap includes a merge function, so duplicate IDs do not throw. Payroll includes every input row; deduplicate first if repeated records should not count twice. stripTrailingZeros normalizes scale for distinct salary equality. Sorting costs O(n log n); deduplication and grouping are O(n) expected; the salary implementation also sorts and uses O(n) space. Test equal salaries, duplicate IDs with conflicting fields, one distinct salary and empty input. The model rejects null names and departments.

### K05 ** Build an immutable class containing Date and List

Approach. Copy the Date on input and output. Copy the list before wrapping it as unmodifiable. Strings are immutable, so copying their references is sufficient; mutable elements would require an element-level policy. final fields alone do not protect the original mutable objects.

```java
public static final class Profile {
    private final Date joined;
    private final List<String> tags;
    public Profile(Date joined, List<String> tags) {
        this.joined = new Date(Objects.requireNonNull(joined).getTime());
        this.tags = Collections.unmodifiableList(
            new ArrayList<>(Objects.requireNonNull(tags)));
    }
    public Date getJoined() { return new Date(joined.getTime()); }
    public List<String> getTags() { return tags; }
}
```

Cost and tests. Construction is O(n) for n tags; Date access is O(1). Mutate the original Date, mutate the returned Date, add to the original list and attempt to add through the getter. The profile should remain unchanged. In new code, prefer Instant over Date when that matches the semantics. A record would not remove the need to copy mutable components.

### K06 ** Merge overlapping intervals

Contract. Intervals are closed, start must not exceed end, and touching intervals merge: [1,3] with [3,5] becomes [1,5]. Preserve the caller's input.

Approach. Copy and sort by start, then either append a separate interval or extend the previous merged end. For [[8,10],[1,3],[2,6],[10,12]], return [[1,6],[8,12]].

```java
public static int[][] mergeIntervals(int[][] input) {
    Objects.requireNonNull(input, "input");
    int[][] sorted = new int[input.length][];
    for (int i = 0; i < input.length; i++) {
        if (input[i] == null || input[i].length != 2
                || input[i][0] > input[i][1]) {
            throw new IllegalArgumentException("Invalid interval");
        }
        sorted[i] = input[i].clone();
    }
    Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
    List<int[]> result = new ArrayList<>();
    for (int[] current : sorted) {
        if (result.isEmpty()
                || result.get(result.size() - 1)[1] < current[0]) {
            result.add(current);
        } else {
            int[] last = result.get(result.size() - 1);
            last[1] = Math.max(last[1], current[1]);
        }
    }
    return result.toArray(new int[result.size()][]);
}
```

Cost and tests. O(n log n) time and O(n) extra space for the copy and result. Test empty input, nested intervals, duplicates, touching endpoints and invalid ranges. If the domain uses half-open intervals, discuss whether adjacent intervals should remain separate and change the overlap condition accordingly. Do not subtract endpoints in the comparator because integer overflow can break ordering.

### K07 Validate balanced brackets

Contract. The input contains only parentheses, square brackets and braces. Any other character is rejected. An empty string is valid.

Approach. Push the expected closing character for each opener. Every closer must match the top of the stack, and the stack must be empty at the end. This checks nesting, which simply counting each bracket type cannot do.

```java
public static boolean validBrackets(String text) {
    Objects.requireNonNull(text, "text");
    Deque<Character> expected = new ArrayDeque<>();
    for (char c : text.toCharArray()) {
        if (c == '(') expected.push(')');
        else if (c == '[') expected.push(']');
        else if (c == '{') expected.push('}');
        else if (c == ')' || c == ']' || c == '}') {
            if (expected.isEmpty() || expected.pop() != c) return false;
        } else return false; // Contract: brackets only.
    }
    return expected.isEmpty();
}
```

Cost and tests. O(n) time and O(n) worst-case stack space. Test ([]{}), ([)], an unmatched closer, one opener and empty input. If the problem permits arbitrary text, define whether to ignore characters or parse quoted strings; ignoring everything can be wrong for a source-code parser.

### K08 ** Detect a linked list cycle and reverse a list

Approach. Floyd's slow and fast pointers detect a cycle without storing visited nodes. For reversal, preserve the next pointer before redirecting the current node toward the previous one. The shown reverse method first rejects cycles so it cannot loop indefinitely on a cyclic input.

```java
public static final class Node {
    final int value;
    Node next;
    Node(int value) { this.value = value; }
}
public static boolean hasCycle(Node head) {
    Node slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
public static Node reverse(Node head) {
    if (hasCycle(head)) throw new IllegalArgumentException("Cycle");
    Node previous = null;
    while (head != null) {
        Node next = head.next;
        head.next = previous;
        previous = head;
        head = next;
    }
    return previous;
}
```

Cost and tests. Both operations are O(n) time and O(1) extra space; the safety check adds another linear pass. Test empty, one node, a self-cycle, a cycle entering in the middle and an ordinary three-node list. Follow-up: after a cycle meeting point, move one pointer to the head and advance both one step to find the cycle entry. Explain the distance relation if asked rather than memorizing pointer movements.

### K09 Find the first target occurrence in a sorted array

Approach. Use lower-bound binary search on a half-open range [low, high). Find the first index whose value is at least the target, then verify equality. For [1,2,2,2,3] and 2, return 1. The input must already be sorted ascending; checking that would add O(n) time.

```java
public static int firstIndex(int[] sorted, int target) {
    Objects.requireNonNull(sorted, "sorted");
    int low = 0, high = sorted.length;
    while (low < high) {
        int mid = low + (high - low) / 2;
        if (sorted[mid] < target) low = mid + 1;
        else high = mid;
    }
    return low < sorted.length && sorted[low] == target ? low : -1;
}
```

Cost and tests. O(log n) time and O(1) extra space. Test empty input, target below or above all values, duplicates and a single-element array. low + (high-low)/2 avoids the overflow risk of adding both bounds directly. Keep the loop invariant explicit when explaining why the algorithm terminates.

### K10 ** Implement an LRU cache

Approach. An access-ordered LinkedHashMap tracks recently used entries. Evict the eldest when capacity is exceeded. get also changes access order, so both get and put need synchronization in this simple shared cache. Reject null keys and values for a clear Optional-based API.

```java
public static final class Lru<K, V> {
    private final Map<K, V> map;
    public Lru(final int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity");
        map = new LinkedHashMap<K, V>(16, 0.75f, true) {
            @Override protected boolean removeEldestEntry(
                    Map.Entry<K, V> eldest) {
                return size() > capacity;
            }
        };
    }
    public synchronized Optional<V> get(K key) {
        return Optional.ofNullable(map.get(Objects.requireNonNull(key)));
    }
    public synchronized void put(K key, V value) {
        map.put(Objects.requireNonNull(key), Objects.requireNonNull(value));
    }
    public synchronized int size() { return map.size(); }
}
```

Example. With capacity 2: put 1, put 2, get 1, put 3 evicts 2. Expected operation cost is O(1), with O(capacity) space, but one monitor serializes callers. If asked to avoid LinkedHashMap, use a HashMap from key to doubly linked node plus head and tail sentinels: get unlinks and moves the node to the recent end; put updates or inserts; overflow removes the least-recent node from both structures. TTL, loading, stampede protection and cluster consistency are separate features.

### K11 Return the top K most frequent integers

Contract. Return values ordered by descending frequency, breaking ties by smaller integer first. K zero returns empty; K larger than the distinct count returns all distinct values.

Approach. Count frequencies, maintain a min-heap of at most K values ordered with the least desirable at its head, then sort the retained values for the final output.

```java
public static List<Integer> topKFrequent(int[] values, int k) {
    Objects.requireNonNull(values, "values");
    if (k < 0) throw new IllegalArgumentException("k");
    if (k == 0) return Collections.emptyList();
    Map<Integer, Integer> count = new HashMap<>();
    for (int v : values) count.merge(v, 1, Integer::sum);
    Comparator<Integer> leastWanted = (a, b) -> {
        int c = Integer.compare(count.get(a), count.get(b));
        return c != 0 ? c : Integer.compare(b, a);
    };
    PriorityQueue<Integer> heap = new PriorityQueue<>(leastWanted);
    for (int v : count.keySet()) {
        heap.offer(v);
        if (heap.size() > k) heap.poll();
    }
    List<Integer> result = new ArrayList<>(heap);
    result.sort(leastWanted.reversed());
    return result;
}
```

Cost and tests. For u distinct values, O(n + u log(min(K,u)+1) + K' log K') time, where K'=min(K,u), and O(u + K') space. Test tied counts, negative numbers, empty data, K zero and oversized K. For [1,1,2,2,3] and K=1, return [1]. Heap iteration itself is not sorted, which is why the final sort is necessary.

### K12 ** Implement a bounded producer consumer pipeline

Requirement. Produce integers 0 through n-1 and sum them using one consumer. Use a bounded queue and stop both workers safely on failure or timeout. The sentinel is -1 because the declared data range is nonnegative; a generic system should use an explicit message type instead of a magic data value.

```java
public static long producerConsumerSum(int n, int capacity) throws Exception {
    if (n < 0 || capacity <= 0) throw new IllegalArgumentException();
    BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(capacity);
    final int end = -1; // Data are 0 through n-1.
    ExecutorService pool = Executors.newFixedThreadPool(2);
    Future<?> producer = null;
    Future<Long> consumer = null;
    try {
        producer = pool.submit(() -> {
            for (int i = 0; i < n; i++) queue.put(i);
            queue.put(end);
            return null;
        });
        consumer = pool.submit(() -> {
            long sum = 0;
            for (;;) {
                int value = queue.take();
                if (value == end) return sum;
                sum += value;
            }
        });
        // Small exercise deadline, not a production sizing recommendation.
        producer.get(5, TimeUnit.SECONDS);
        return consumer.get(5, TimeUnit.SECONDS);
    } finally {
        if (producer != null) producer.cancel(true);
        if (consumer != null) consumer.cancel(true);
        pool.shutdownNow();
    }
}
```

Explanation and tests. BlockingQueue handles synchronization and backpressure. The consumer returns on the sentinel, and the finally block cancels tasks and shuts down the executor. Test n=0, capacity=1 and enough work to exercise repeated blocking. This is O(n) work and O(capacity) queue memory. Multiple consumers require one termination signal per consumer or another coordinated shutdown protocol. A production pipeline also propagates consumer failure promptly and defines how unfinished work is recovered.

### K13 ** Transfer money between two in memory accounts without deadlock

Requirement. Transfer positive minor units, preserve total balance, reject insufficient funds and use a deterministic lock order. Account IDs must be unique. This protects only cooperating threads sharing these same objects in one JVM; use database transactions for a replicated service.

```java
public static final class Account {
    final long id;
    private long cents;
    Account(long id, long cents) {
        if (cents < 0) throw new IllegalArgumentException("balance");
        this.id = id;
        this.cents = cents;
    }
    public synchronized long balance() { return cents; }
}
public static void transfer(Account from, Account to, long amount) {
    Objects.requireNonNull(from);
    Objects.requireNonNull(to);
    if (from == to || from.id == to.id || amount <= 0) {
        throw new IllegalArgumentException("Distinct accounts, positive amount");
    }
    Account first = from.id < to.id ? from : to;
    Account second = from.id < to.id ? to : from;
    synchronized (first) {
        synchronized (second) {
            if (from.cents < amount) throw new IllegalStateException("Funds");
            long credited = Math.addExact(to.cents, amount);
            from.cents -= amount;
            to.cents = credited;
        }
    }
}
```

Explanation and tests. Order locks by immutable ID so opposite-direction transfers cannot form a cycle. Compute the credited balance with overflow checking before mutating either balance. Test simultaneous transfers in both directions, insufficient funds, same account, overflow and conservation after completion. Work is O(1) excluding lock wait; storage is O(1). The invariant requires all balance mutations to use the same protocol. Avoid external calls while holding these locks.

### K14 ** Call two independent services concurrently with a timeout

Approach. Start both operations on an injected executor and combine their results. The caller's get has a bounded wait after submission. The executor must have a deliberate queue and rejection policy; underlying network clients must have deadlines too.

```java
public static String combineWithin(
        java.util.function.Supplier<String> left,
        java.util.function.Supplier<String> right,
        Executor executor, long timeoutMillis) throws Exception {
    if (timeoutMillis <= 0) throw new IllegalArgumentException("timeout");
    CompletableFuture<String> a = CompletableFuture.supplyAsync(left, executor);
    CompletableFuture<String> b = null;
    try {
        b = CompletableFuture.supplyAsync(right, executor);
        return a.thenCombine(b, (x, y) -> x + "|" + y)
                .get(timeoutMillis, TimeUnit.MILLISECONDS);
    } finally {
        a.cancel(true);
        if (b != null) b.cancel(true);
        // CompletableFuture cancellation does NOT guarantee interruption.
        // Configure deadlines on the underlying HTTP/DB calls as well.
    }
}
```

Explanation. thenCombine joins independent values, while thenCompose would chain a dependent call. CompletableFuture cancellation does not guarantee interruption of the supplier or cancellation of the remote operation. For a strict end-to-end deadline, compute an absolute deadline before submission and pass remaining budgets to all work. Test successful results, an exception, executor rejection and a slow dependency. With two independent calls, elapsed work can approach the slower call plus overhead instead of the sum, but contention can change that. Java 9 and later offer additional timeout APIs; they still do not fix remote cancellation automatically.

### K15 JD Implement a thread safe token bucket

Requirement. Allow an initial burst up to capacity, refill at a specified rate, and reject a request when fewer than one token is available. Inject a monotonic clock so tests do not need sleep.

```java
public static final class TokenBucket {
    private final int capacity;
    private final double tokensPerSecond;
    private final LongSupplier nanoClock;
    private double tokens;
    private long last;
    public TokenBucket(int capacity, double tokensPerSecond,
                       LongSupplier nanoClock) {
        if (capacity <= 0 || tokensPerSecond <= 0
                || !Double.isFinite(tokensPerSecond)) {
            throw new IllegalArgumentException("limits");
        }
        this.capacity = capacity;
        this.tokensPerSecond = tokensPerSecond;
        this.nanoClock = Objects.requireNonNull(nanoClock);
        tokens = capacity;
        last = nanoClock.getAsLong();
    }
    public synchronized boolean allow() {
        long now = nanoClock.getAsLong();
        long elapsed = now - last;
        if (elapsed > 0) {
            tokens = Math.min(capacity,
                tokens + (elapsed / 1_000_000_000.0) * tokensPerSecond);
            last = now;
        }
        if (tokens < 1.0) return false;
        tokens -= 1.0;
        return true;
    }
}
```

Example and tests. Capacity 2 and one token per second allow two immediate requests, reject a third, and allow one more after one second. Test partial refill, long idle time capped at capacity, invalid rates and concurrent callers. Each decision is O(1), with O(1) state per bucket. This is process-local; multiple replicas each have independent capacity. A global per-tenant limit needs an atomic shared implementation or an explicit approximation, plus bounded cleanup of inactive tenant buckets.

### K16 ** Write SQL for third distinct salary and top salaries per department

Approach. Use DENSE_RANK when equal salary values share one rank and gaps are undesirable. Exclude NULL salary explicitly so database-specific null ordering does not change the question. Use ROW_NUMBER instead only when exactly N employees, with a defined tie-breaker, are required.

```sql
-- Third distinct non-null salary, not the third employee.
WITH ranked AS (
  SELECT salary, DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
  FROM employees WHERE salary IS NOT NULL
)
SELECT DISTINCT salary FROM ranked WHERE rnk = 3;

-- Top two distinct salary levels per department, including ties.
WITH ranked AS (
  SELECT id, name, dept, salary,
    DENSE_RANK() OVER (PARTITION BY dept ORDER BY salary DESC) AS rnk
  FROM employees WHERE salary IS NOT NULL
)
SELECT id, name, dept, salary FROM ranked
WHERE rnk <= 2 ORDER BY dept, salary DESC, id;
```

Expected results. The sample salaries 6000, 5000, 5000, 4000, 4000 and NULL yield third distinct salary 4000. Top two salary levels per department include all tied employees: IDs 1,2 for IT and 3,4,5 for Ops. The full sample schema is in SqlExercises.sql. A typical plan needs partitioning/sorting, often O(n log n), but actual work depends on indexes and the optimizer. Test ties, fewer than three levels, NULLs and empty departments.

### K17 ** Select the latest event for each order

Approach. Partition by order ID and order by event timestamp descending with a stable event-ID tie-breaker. Select row number one. A MAX(timestamp) join alone can return several rows when timestamps tie.

```sql
WITH ranked AS (
  SELECT event_id, order_id, status, occurred_at,
    ROW_NUMBER() OVER (
      PARTITION BY order_id ORDER BY occurred_at DESC, event_id DESC
    ) AS rn
  FROM order_events
)
SELECT order_id, status, event_id FROM ranked
WHERE rn = 1 ORDER BY order_id;
```

Expected results. The sample returns order 101 as PAID from event 2 and order 102 as FAILED from event 4. Consider an index beginning with order_id and the ordered columns, then inspect the plan. The timestamp tie-breaker is a deterministic selection rule, not proof of true business causality; use an aggregate version if event ordering requires it. Test identical timestamps and late-arriving events. Never delete the history merely to obtain the current projection.

### K18 ** Aggregate paid sales while keeping customers with no orders

Approach. Place the paid-status and date filters in the LEFT JOIN condition so customers with no matching sale remain. Count the right-side ID and coalesce a missing sum to zero. COUNT(*) would count the preserved customer row even without a sale.

```sql
SELECT c.id, c.name, COUNT(s.id) AS paid_orders,
       COALESCE(SUM(s.amount), 0) AS paid_total
FROM customers c
LEFT JOIN sales s ON s.customer_id = c.id
  AND s.status = 'PAID' AND s.created_at >= '2026-12-01'
GROUP BY c.id, c.name
ORDER BY c.id;
```

Expected results. Asha has 1 qualifying order totaling 100; Ben has 2 totaling 225; Chen has 0 totaling 0. The sample includes a cancelled order and an older paid order to verify filtering. Test all-null matches, multiple qualifying sales and a customer with only cancelled sales. Optimize using the actual filter selectivity and join plan. Do not mechanically claim every joined column needs a separate index.

### K19 JD Implement a validated idempotent Spring Boot create endpoint

Baseline. Java 17, Spring Boot 3, PostgreSQL and authenticated JWTs. The controller validates syntax and derives tenant identity from a validated token. SecurityConfig.java in the source bundle validates issuer and audience and requires the orders.write scope. Business catalog, pricing and inventory rules must still be added; this example focuses on request idempotency and transaction boundaries.

```java
@RestController
@RequestMapping("/orders")
public class OrderApi {
    private final OrderStore store;
    public OrderApi(OrderStore store) { this.store = store; }

    public record NewOrder(
        @NotBlank @Pattern(regexp = "[A-Z0-9_-]{1,64}") String productId,
        @Min(1) int quantity) {}
    public record OrderResult(UUID id, String status) {}

    @PostMapping
    public ResponseEntity<OrderResult> create(
        @RequestHeader("Idempotency-Key") String key,
        @Valid @RequestBody NewOrder body,
        @AuthenticationPrincipal Jwt jwt) {
        if (key.isBlank() || key.length() > 128) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid key");
        }
        String tenant = jwt == null ? null : jwt.getClaimAsString("tenant_id");
        if (tenant == null || tenant.isBlank()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        OrderResult result = store.create(tenant, key, body);
        return ResponseEntity.created(URI.create("/orders/" + result.id()))
                .body(result);
    }
}
```

Transaction answer. A PostgreSQL unique key claims the request inside the same READ COMMITTED transaction as the order, response and outbox. A competing insert waits for the first transaction. If it committed, the next statement reads the saved response; if it rolled back, the new insertion can proceed. The payload hash distinguishes retries from key reuse for a different request. The small validated payload has an explicit canonical hash representation.

```java
@Service
class OrderStore {
    private final JdbcTemplate jdbc;
    OrderStore(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public OrderApi.OrderResult create(String tenant, String key,
                                      OrderApi.NewOrder body) {
        String hash = sha256(body.productId() + "\n" + body.quantity());
        int inserted = jdbc.update("""
            INSERT INTO order_idempotency(tenant_id, idem_key, request_hash)
            VALUES (?, ?, ?) ON CONFLICT (tenant_id, idem_key) DO NOTHING
            """, tenant, key, hash);
        if (inserted == 0) {
            // PostgreSQL conflict waits for the competing transaction.
            // This subsequent READ COMMITTED statement sees its committed row.
            return jdbc.queryForObject("""
                SELECT request_hash, order_id, response_status
                FROM order_idempotency WHERE tenant_id=? AND idem_key=?
                """, (rs, row) -> {
                    if (!hash.equals(rs.getString("request_hash"))) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                                          "Key reused for different request");
                    }
                    return new OrderApi.OrderResult(
                        rs.getObject("order_id", UUID.class),
                        rs.getString("response_status"));
                }, tenant, key);
        }
        UUID orderId = UUID.randomUUID();
        jdbc.update("""
            INSERT INTO orders(id, tenant_id, product_id, quantity, status)
            VALUES (?, ?, ?, ?, 'PENDING')
            """, orderId, tenant, body.productId(), body.quantity());
        jdbc.update("""
            INSERT INTO outbox(event_id, aggregate_id, event_type, payload)
            VALUES (?, ?, 'OrderAccepted',
              jsonb_build_object('orderId', CAST(? AS text),
                                 'tenantId', CAST(? AS text)))
            """, UUID.randomUUID(), orderId, orderId.toString(), tenant);
        jdbc.update("""
            UPDATE order_idempotency SET order_id=?, response_status='PENDING'
            WHERE tenant_id=? AND idem_key=?
            """, orderId, tenant, key);
        return new OrderApi.OrderResult(orderId, "PENDING");
    }

    private static String sha256(String input) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(input.getBytes(StandardCharsets.UTF_8)));
        } catch (java.security.NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }
}
```

Tests and limits. Verify invalid product/quantity, missing scope, wrong tenant access, duplicate same payload, duplicate different payload and simultaneous identical keys. Simulate rollback before commit and a lost response after commit. Assert one order and one outbox record. Configure statement and lock deadlines and key retention. Database work is a constant number of indexed statements, not a universal O(1) latency claim. This integration template is not a complete production app; it requires the supplied schema, dependencies, an outbox relay and PostgreSQL integration tests.

### K20 JD Use AWS SDK v2 for encrypted S3 upload and presigning

Approach. Reuse clients, rely on the intended credential chain and workload role, set a Region and API budgets, and sign a generated object key with the required encryption headers. This Java 17 template returns the headers the uploading client must honor. Browsers supply restricted headers such as Host themselves; configure S3 CORS for the intended origin and permitted request headers.

```java
public final class AwsUploadSupport implements AutoCloseable {
    private final S3Client s3;
    private final S3Presigner presigner;
    private final String bucket, kmsKeyArn;
    public record Upload(String key, String url,
                         Map<String, List<String>> requiredSignedHeaders) {}

    public AwsUploadSupport(Region region, String bucket, String kmsKeyArn) {
        this.bucket = bucket;
        this.kmsKeyArn = kmsKeyArn;
        // Default credential chain; use a workload role in AWS.
        this.s3 = S3Client.builder().region(region)
            .overrideConfiguration(c -> c
                .apiCallTimeout(Duration.ofSeconds(30))
                .apiCallAttemptTimeout(Duration.ofSeconds(10))).build();
        this.presigner = S3Presigner.builder().region(region).build();
    }
    public Upload authorizePdfUpload(String authorizedTenant) {
        if (!authorizedTenant.matches("[A-Za-z0-9_-]{1,64}")) {
            throw new IllegalArgumentException("tenant identifier");
        }
        String key = "quarantine/" + authorizedTenant + "/" + UUID.randomUUID();
        PutObjectRequest request = PutObjectRequest.builder()
            .bucket(bucket).key(key).contentType("application/pdf")
            .serverSideEncryption(ServerSideEncryption.AWS_KMS)
            .ssekmsKeyId(kmsKeyArn).build();
        PresignedPutObjectRequest signed = presigner.presignPutObject(
            PutObjectPresignRequest.builder().putObjectRequest(request)
                .signatureDuration(Duration.ofMinutes(5)).build());
        return new Upload(key, signed.url().toString(), signed.signedHeaders());
    }
    public void uploadLocalPdf(String serverGeneratedKey, Path path) {
        s3.putObject(PutObjectRequest.builder().bucket(bucket)
            .key(serverGeneratedKey).contentType("application/pdf")
            .serverSideEncryption(ServerSideEncryption.AWS_KMS)
            .ssekmsKeyId(kmsKeyArn).build(), RequestBody.fromFile(path));
    }
    @Override public void close() {
        try { presigner.close(); } finally { s3.close(); }
    }
}
```

Tests and limits. Verify tenant authorization before calling this helper, correct bucket/key ARN permissions, GenerateDataKey and Decrypt where required, KMS policy, expiry and header mismatch behavior. Use a private test bucket for real integration tests. RequestBody.fromFile avoids loading a whole file into a byte array; transfer time is proportional to content size and network behavior. The helper does not validate actual PDF content, enforce a whole upload workflow or scan malware; S01 explains those required surrounding steps. Five minutes and the shown SDK timeouts are illustrative choices, not universal defaults.

### K21 JD Implement Lambda SQS partial batch failure handling

Approach. Process records independently for a standard queue and return failed message IDs. For FIFO, stop after the first failure and return it plus remaining unprocessed records. Enable ReportBatchItemFailures in the event source mapping; returning this object alone is insufficient. The processor contract requires a committed idempotent business effect before success.

```java
public final class QueueBatchHandler
        implements RequestHandler<SQSEvent, SQSBatchResponse> {
    public interface Processor {
        // Commit dedup record + business state atomically before returning.
        void applyAtomically(String body) throws Exception;
    }
    private final Processor processor;
    private final boolean fifo;
    public QueueBatchHandler(Processor processor, boolean fifo) {
        this.processor = java.util.Objects.requireNonNull(processor);
        this.fifo = fifo;
    }
    @Override public SQSBatchResponse handleRequest(SQSEvent event, Context ctx) {
        List<SQSBatchResponse.BatchItemFailure> failures = new ArrayList<>();
        boolean stop = false;
        for (SQSEvent.SQSMessage message : event.getRecords()) {
            if (!stop) {
                try {
                    processor.applyAtomically(message.getBody());
                    continue;
                } catch (Exception failure) {
                    // Use a safe error code in a real structured logger.
                    ctx.getLogger().log("Processing failed for messageId="
                                        + message.getMessageId());
                    stop = fifo;
                }
            }
            failures.add(new SQSBatchResponse.BatchItemFailure(
                message.getMessageId()));
        }
        return new SQSBatchResponse(failures);
    }
}
```

Tests and limits. Test all success, one failure, multiple failures, a repeated event and a failure after the database commit. For FIFO, verify later records are returned without processing after the first failure. A handler-level exception causes whole-batch failure. This is a composition template: a real deployment wrapper must construct it with a concrete transactional Processor; it deliberately does not include a fake processor that reports success. Complexity is O(batch size) plus processing and O(failures) response storage. Do not manually delete successful messages when using the ordinary event-source acknowledgement flow without a deliberate reason.

### K22 ** Build React search with debounce and stale response protection

Requirement. Search after a 300 ms typing pause, show loading/empty/error states, cancel obsolete requests and never display an old query's rows under a new query. Check HTTP status and validate the small expected JSON shape at runtime. Full supporting types and parser are included below.

```tsx
import { useEffect, useState } from "react";

type Product = { id: string; name: string };
type SearchState = {
  query: string;
  status: "idle" | "loading" | "ready" | "error";
  items: Product[];
  error?: string;
};
function parseProducts(value: unknown): Product[] {
  if (!Array.isArray(value) || !value.every(item =>
    typeof item === "object" && item !== null &&
    typeof item.id === "string" && typeof item.name === "string")) {
    throw new Error("Unexpected response format");
  }
  return value as Product[];
}
export default function ProductSearch() {
  const [text, setText] = useState("");
  const query = text.trim();
  const [state, setState] = useState<SearchState>({
    query: "", status: "idle", items: []
  });
  const [retry, setRetry] = useState(0);

  useEffect(() => {
    let active = true;
    const controller = new AbortController();
    if (!query) {
      setState({ query, status: "idle", items: [] });
      return () => { active = false; controller.abort(); };
    }
    setState({ query, status: "loading", items: [] });
    const timer = setTimeout(async () => {
      try {
        const response = await fetch(
          `/api/products?q=${encodeURIComponent(query)}`,
          { signal: controller.signal, credentials: "same-origin" }
        );
        if (!response.ok) throw new Error(`Request failed (${response.status})`);
        const items = parseProducts(await response.json());
        if (active) setState({ query, status: "ready", items });
      } catch (error) {
        if (active && !controller.signal.aborted) {
          setState({ query, status: "error", items: [],
            error: error instanceof Error ? error.message : "Request failed" });
        }
      }
    }, 300);
    return () => {
      active = false;
      clearTimeout(timer);
      controller.abort();
    };
  }, [query, retry]);

  // Never render the previous query's rows for newly typed input.
  const current = state.query === query;
  return <section>
    <label htmlFor="product-search">Search products</label>
    <input id="product-search" value={text}
      onChange={event => setText(event.target.value)} />
    <p role="status" aria-live="polite">
      {!query ? "Type to search" : !current || state.status === "loading"
        ? "Searching..." : current && state.status === "ready"
        ? `${state.items.length} results` : ""}
    </p>
    {current && state.status === "error" && <div role="alert">
      <p>{state.error}</p>
      <button onClick={() => setRetry(n => n + 1)}>Retry</button>
    </div>}
    {current && state.status === "ready" && <ul>
      {state.items.map(item => <li key={item.id}>{item.name}</li>)}
    </ul>}
  </section>;
}
```

Tests. Type A then B, resolve B before A, and confirm only B appears. Test unmount during fetch, empty query, 500 response, invalid JSON shape and retry. Verify input labeling and status announcements. The debounce reduces requests; the active flag and abort handle ordering and cleanup. Rendering costs O(n) for n results; paginate or virtualize large lists. The API must authorize and bound results. This example uses an Effect for teaching; a production query layer can manage caching, freshness and deduplication.

### K23 ** Implement debounce in JavaScript

Contract. Use trailing-edge behavior: call the function once after the latest invocation has been quiet for the configured delay. Preserve this and arguments, support cancel, and reject invalid configuration. Returning a promise or implementing leading-edge behavior is outside this small contract.

```javascript
export function debounce(fn, delayMs) {
  if (typeof fn !== "function" || !Number.isFinite(delayMs) || delayMs < 0) {
    throw new TypeError("A function and nonnegative delay are required");
  }
  let timer;
  function wrapped(...args) {
    const receiver = this;
    clearTimeout(timer);
    timer = setTimeout(() => {
      timer = undefined;
      fn.apply(receiver, args);
    }, delayMs);
  }
  wrapped.cancel = () => { clearTimeout(timer); timer = undefined; };
  return wrapped;
}
```

Tests and cost. Call twice quickly and verify only the last argument is delivered; verify the receiver, cancellation and reuse after cancellation. The provided Node test covers these cases. Each call has O(1) bookkeeping and retains the latest arguments until execution or cancellation; actual argument size contributes retained memory. In React, clean up a stable debounced function on unmount and avoid recreating it every render without preserving its intended lifetime.

### K24 ** Build a controlled order form with safe retry behavior

Requirement. Validate the product and quantity, avoid accidental simultaneous submits and reuse one idempotency key for an unchanged uncertain request. The token prop is supplied by a real authentication integration and kept out of logs; never hard-code a token. Server validation and authorization remain mandatory.

```tsx
import { useRef, useState, type FormEvent } from "react";
export default function OrderForm({ accessToken }: { accessToken: string }) {
  const [productId, setProductId] = useState("");
  const [quantity, setQuantity] = useState("1");
  const [pending, setPending] = useState(false);
  const [message, setMessage] = useState("");
  const inFlight = useRef(false);
  const attempt = useRef<{ payload: string; key: string } | null>(null);

  async function submit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (inFlight.current) return;
    const n = Number(quantity);
    if (!/^[A-Z0-9_-]{1,64}$/.test(productId) ||
        !Number.isSafeInteger(n) || n < 1 || n > 2147483647) {
      setMessage("Enter a valid product code and positive integer quantity.");
      return;
    }
    const payload = JSON.stringify({ productId, quantity: n });
    if (!attempt.current || attempt.current.payload !== payload) {
      attempt.current = { payload, key: crypto.randomUUID() };
    }
    const key = attempt.current.key;
    inFlight.current = true;
    setPending(true);
    setMessage("");
    try {
      const response = await fetch("/orders", {
        method: "POST",
        headers: { "Content-Type": "application/json",
          "Authorization": `Bearer ${accessToken}`,
          "Idempotency-Key": key },
        body: payload
      });
      if (!response.ok) throw new Error(`Order failed (${response.status})`);
      const result: unknown = await response.json();
      if (typeof result !== "object" || result === null ||
          !("id" in result) || typeof result.id !== "string") {
        throw new Error("Unexpected order response");
      }
      setMessage(`Order ${result.id} accepted for processing.`);
      attempt.current = null;
      setProductId("");
      setQuantity("1");
    } catch (error) {
      // Preserve the key: a lost response may follow a committed order.
      setMessage((error instanceof Error ? error.message : "Request failed") +
        ". Retry unchanged details to reuse the same request key.");
    } finally {
      inFlight.current = false;
      setPending(false);
    }
  }
  return <form onSubmit={submit}>
    <label htmlFor="product">Product code</label>
    <input id="product" value={productId} disabled={pending} required
      onChange={e => setProductId(e.target.value)} />
    <label htmlFor="quantity">Quantity</label>
    <input id="quantity" type="number" min="1" step="1"
      value={quantity} disabled={pending} required
      onChange={e => setQuantity(e.target.value)} />
    <button disabled={pending} type="submit">
      {pending ? "Submitting..." : "Place order"}
    </button>
    <p role="status" aria-live="polite">{message}</p>
  </form>;
}
```

Tests and limits. Test invalid quantity, rapid double click, server validation failure, lost network response and retry with unchanged versus changed data. Disabling a button improves UX but cannot provide server idempotency. This example retains the key only for the component lifetime. A production application must preserve or recover the pending request across reloads and warn before abandoning an uncertain request to create a new one. Accepted means queued or pending, not completed. Runtime response validation is intentionally small; a full API model should use an appropriate schema validator.

### K25 ** Predict these Java outputs and explain the traps

```java
public static void main(String[] args) {
    String a = "java";
    String b = new String("java");
    System.out.println(a == b);
    System.out.println(a.equals(b));
    System.out.println(a == b.intern());

    List<String> mutable = new ArrayList<>(Arrays.asList("A"));
    List<String> view = Collections.unmodifiableList(mutable);
    mutable.add("B");
    System.out.println(view.size());

    try {
        Arrays.asList("A", "A").stream().collect(
            Collectors.toMap(x -> x, x -> 1));
    } catch (IllegalStateException expected) {
        System.out.println("duplicate key");
    }
}
```

Answer. The lines are false, true, true, 2, and duplicate key. The constructed string has different identity but equal content; intern returns the canonical pooled reference. The unmodifiable list is a view of the original list, so it reflects the later addition. toMap without a merge function rejects repeated keys. Fixes depend on the requirement: compare strings by equals, make a defensive list copy for an immutable snapshot, and specify a duplicate policy instead of swallowing the collection exception.

### K26 JD Prevent overselling and write an event atomically in SQL

Requirement. Reduce available stock only when enough remains, and add an outbox event only when that update succeeds. Use bound parameters and validate positive quantity. The following PostgreSQL statement runs inside the application's transaction.

```sql
-- Schema for an isolated exercise.
CREATE TABLE inventory (
  sku TEXT PRIMARY KEY,
  available INTEGER NOT NULL CHECK (available >= 0)
);
CREATE TABLE inventory_outbox (
  event_id UUID PRIMARY KEY, payload JSONB NOT NULL
);

-- Execute inside the application's transaction.
-- :quantity is validated positive, and parameters are bound, not interpolated.
WITH changed AS (
  UPDATE inventory
  SET available = available - :quantity
  WHERE sku = :sku AND available >= :quantity
  RETURNING sku, available
)
INSERT INTO inventory_outbox(event_id, payload)
SELECT :event_id,
       jsonb_build_object('sku', sku, 'remaining', available)
FROM changed;
-- Require affected-row count 1 for success; 0 means missing/insufficient stock.
```

Explanation. The predicate and decrement are one database operation rather than a vulnerable read-then-write pair. The data-modifying CTE passes only updated rows to the outbox insert. An outbox failure rolls back the statement and, according to transaction handling, the unit of work. Inspect the affected row count. This prevents overselling but does not by itself prevent the same request reserving twice; wrap it with the idempotency guard from K19. Test two concurrent reservations that together exceed stock, missing SKU, invalid quantity and an outbox constraint failure on PostgreSQL.

### K27 Traverse a binary tree level by level

Approach. Breadth-first traversal uses a queue. Capture the queue size at the start of each level so children belong to the next level. Assume a valid acyclic tree; arbitrary graphs need a visited set. The number of result levels also gives the tree's height when measured in nodes.

```java
public static final class TreeNode {
    final int value;
    TreeNode left, right;
    TreeNode(int value) { this.value = value; }
}
public static List<List<Integer>> levels(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) return result;
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
        int width = queue.size();
        List<Integer> level = new ArrayList<>();
        for (int i = 0; i < width; i++) {
            TreeNode node = queue.remove();
            level.add(node.value);
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        result.add(level);
    }
    return result;
}
```

Cost and tests. O(n) time and O(w) queue memory for maximum width w, plus O(n) output. Test empty, single-node, skewed and wide trees. Avoid recursively traversing an extremely deep tree without considering stack overflow. If only maximum depth is required, do not retain all output levels; keep a depth counter while processing the queue.

### K28 ** Find the longest palindromic substring

Approach. Every palindrome has an odd-length center at a character or an even-length center between characters. Expand around both kinds, tracking the longest range. This avoids allocating every candidate substring. Return the earliest best range encountered when lengths tie.

```java
public static String longestPalindrome(String text) {
    Objects.requireNonNull(text);
    int[] cp = text.codePoints().toArray();
    int bestStart = 0, bestLength = 0;
    for (int center = 0; center < cp.length; center++) {
        for (int parity = 0; parity < 2; parity++) {
            int left = center, right = center + parity;
            while (left >= 0 && right < cp.length && cp[left] == cp[right]) {
                if (right - left + 1 > bestLength) {
                    bestStart = left;
                    bestLength = right - left + 1;
                }
                left--; right++;
            }
        }
    }
    return new String(cp, bestStart, bestLength);
}
```

Examples and cost. babad returns bab under this tie policy; cbbd returns bb. Time is O(n squared) in the worst case. The shown Unicode code-point conversion uses O(n) space; the expansion itself needs constant auxiliary state. Test empty input, all equal characters, odd and even lengths and supplementary characters. Manacher's algorithm can achieve linear time, but explain the simpler correct method first unless the required scale demands the more complex solution.

### K29 Find the minimum number of coins for an amount

Contract. Positive integer denominations can be reused without limit. Return -1 if the amount cannot be formed. A zero amount needs zero coins. This is algorithm practice; it is not financial currency modeling.

Approach. dp[v] stores the fewest coins for value v, using each valid previous value v-coin. Greedy fails for denominations [1,3,4] and amount 6: 3+3 uses two coins while 4+1+1 uses three.

```java
public static int minCoins(int[] coins, int amount) {
    Objects.requireNonNull(coins);
    if (amount < 0) throw new IllegalArgumentException("amount");
    for (int coin : coins) {
        if (coin <= 0) throw new IllegalArgumentException("coin");
    }
    final int unreachable = Integer.MAX_VALUE / 2;
    int[] dp = new int[Math.addExact(amount, 1)];
    Arrays.fill(dp, unreachable);
    dp[0] = 0;
    for (int value = 1; value <= amount; value++) {
        for (int coin : coins) {
            if (coin <= value && dp[value - coin] < unreachable) {
                dp[value] = Math.min(dp[value], dp[value - coin] + 1);
            }
        }
    }
    return dp[amount] == unreachable ? -1 : dp[amount];
}
```

Cost and tests. O(amount times number of denominations) time and O(amount) memory. This is pseudo-polynomial in numeric amount; cap request sizes in an application. Test impossible amounts, zero, no denominations and invalid nonpositive coins. To return the chosen coins, also store a predecessor denomination for each improved state. Do not replace the unreachable marker with zero, because zero is already a legitimate base case.

### K30 Order tasks with dependencies and detect a cycle

Contract. Tasks are numbered 0 through n-1. An edge [a,b] means a must precede b. Return a valid topological order or report a cycle. Duplicate edges should not inflate dependency counts.

Approach. Kahn's algorithm counts incoming edges, queues all ready tasks, and releases dependents when their remaining count reaches zero. If fewer than n tasks finish, a cycle remains.

```java
public static List<Integer> taskOrder(int n, int[][] edges) {
    if (n < 0) throw new IllegalArgumentException("n");
    Objects.requireNonNull(edges);
    List<Set<Integer>> next = new ArrayList<>();
    for (int i = 0; i < n; i++) next.add(new LinkedHashSet<>());
    int[] degree = new int[n];
    for (int[] edge : edges) {
        if (edge == null || edge.length != 2 || edge[0] < 0
                || edge[0] >= n || edge[1] < 0 || edge[1] >= n) {
            throw new IllegalArgumentException("edge");
        }
        if (next.get(edge[0]).add(edge[1])) degree[edge[1]]++;
    }
    Queue<Integer> ready = new ArrayDeque<>();
    for (int i = 0; i < n; i++) if (degree[i] == 0) ready.offer(i);
    List<Integer> order = new ArrayList<>();
    while (!ready.isEmpty()) {
        int task = ready.remove();
        order.add(task);
        for (int dependent : next.get(task)) {
            if (--degree[dependent] == 0) ready.offer(dependent);
        }
    }
    if (order.size() != n) throw new IllegalStateException("Dependency cycle");
    return order;
}
```

Cost and tests. O(V+E) expected time and O(V+E) space with hash-based adjacency sets. Test a disconnected graph, a diamond, duplicate edges, a self-loop and an invalid task ID. Several topological orders may be valid; assert dependency constraints rather than one arbitrary order unless deterministic ordering is part of the contract. This maps naturally to build dependencies or workflow validation, but real distributed execution additionally needs persistent task state, retries and resource limits.


## Project and final round questions

### H01 ** Tell me about yourself

Suggested structure: I am a senior Java developer with more than 18 years across enterprise applications. My strongest areas are Java, Spring Boot, microservices, event-driven integration and production troubleshooting. I have worked in financial-services and retail environments, and I am focusing this interview on how those systems stay secure, reliable and maintainable. Then name one current project, your personal responsibility, one specific engineering decision and why this role fits. Keep it under two minutes. Add React responsibilities only to the extent you actually owned them; do not claim an invented full-stack percentage.

### H02 ** Walk me through your current architecture

Start with the business workflow and users, then describe UI, APIs, service boundaries, data ownership, integration, deployment and monitoring. Choose one request and trace it end to end, including authentication, transaction commit and asynchronous work. Explain your personal contributions separately from the team's overall system. Your NAVX, retail incident-response or merchant-integration experience can provide the setting, but use only accurate and nonconfidential details. Finish with one limitation and an improvement you would make, rather than listing technologies without explaining their purpose.

### H03 ** Describe a difficult production incident

Use a concise situation, responsibility, action and result structure. State observable impact, how you narrowed the cause, why you chose the mitigation, and how you verified recovery. Then explain the permanent fix and prevention. Template: latency increased after a change; I compared traces and pool metrics, identified a specific waiting path, helped contain impact, implemented the correction and added a regression check. Replace every detail with an incident you actually handled. If you lack a verified percentage improvement, give a truthful qualitative outcome instead of inventing numbers.

### H04 Why CGI and this role

Ground the answer in the supplied responsibilities: enterprise Java, practical AWS, full-stack delivery and production ownership match the work you want to do. Explain that you value solving client business problems and can collaborate in the stated hybrid arrangement if that is true. Avoid unverified claims about the client, culture or project. Ask how the team divides front-end and backend work and what reliability challenges matter most. A specific connection to the role is stronger than generic statements about a company's reputation.

### H05 A design disagreement with a teammate

Explain the decision, constraints and competing options without portraying the other person as unreasonable. Show how you used a prototype, data, failure analysis or clear acceptance criteria to compare choices. State the result and what you learned, including where the other person's concern changed your proposal. A good example might compare synchronous calls with messaging, or a cache with a query/index fix. Use a real event. The interviewer is evaluating judgment and collaboration, not whether you always won the argument.

### H06 Ownership under an unrealistic deadline

Clarify the minimum useful outcome, dependencies and nonnegotiable correctness constraints. Break scope into increments, expose uncertainty early, and offer options with consequences. For example, defer a secondary report while preserving authorization and idempotency on the primary workflow. Escalate decisions to the appropriate owner with evidence. Do not promise silent overtime or remove critical safeguards to make a date appear achievable. Explain how you track progress and communicate a changed estimate before the deadline is missed.

### H07 What if you do not know an answer

State what you know, what you are unsure of and how you would verify it. For a version-specific AWS limit, say that you would check the current quota and design with a configurable bound. For a design question, reason from invariants and failure modes. Ask a clarifying question if the missing requirement changes the solution. Do not bluff hands-on experience or memorize an incorrect absolute. A senior engineer can be effective without recalling every API method from memory.

### H08 What questions should you ask the interviewer

Ask which Java and Spring versions are deployed; which AWS flows need the most improvement; how React work is divided; what production support and on-call ownership involve; how releases, migrations and incidents are managed; and what success looks like in the first 90 days. Ask about the business consistency requirements behind the microservice boundaries. For interview logistics, confirm the local CGI office arrangement for the final virtual round. Choose three or four questions based on what the conversation has already answered.


## Final revision and diagnostic reference

### High value distinctions

| If asked about | Say this distinction clearly |
| --- | --- |
| volatile | Visibility and ordering do not make an increment atomic |
| ConcurrentHashMap | Atomic per-key operations do not make a multi-key workflow transactional |
| Immutability | final references and unmodifiable views are not deep immutable copies |
| Spring singleton | One shared bean instance needs a thread-safety design |
| Transactional | Proxy interception and transaction boundaries matter; self-invocation can bypass advice |
| Read only | A transaction hint is not an authorization guarantee |
| Idempotency | Same business intent must have a durable stable identity and payload comparison |
| Timeout | No response does not prove no commit or no external effect |
| Outbox | Reliable eventual publication still needs duplicate-safe consumers |
| FIFO | Ordered/deduplicated transport does not atomically include a database or payment side effect |
| Lambda SQS | Partial batch reporting requires event-source configuration and the correct response |
| IAM and KMS | S3 access and key usage have separate authorization checks |
| Presigned URL | Time-limited bearer permission is not inherently one-time access |
| JVM memory | Heap is only part of process and container memory |
| Thread dump | Shows stacks and locks; it does not reveal a heap retention graph |
| React Effects | Synchronize external systems and clean up; ordinary derivation belongs in render |
| React state | Each render sees a snapshot; use functional updates for previous-state changes |
| React memoization | Performance optimization does not repair incorrect state or dependencies |
| CORS | Browser policy is not API authorization |
| SQL LEFT JOIN | Right-side WHERE filters can remove the unmatched rows you intended to preserve |
| Optimistic locking | Every write path must enforce the version or the invariant can still be violated |
| Rollback | A prior image cannot undo an incompatible schema or external side effect by itself |

### Diagnostic commands to explain in an interview

These are illustrative commands for a compatible JDK and Linux host. Replace PID and paths deliberately. Observe operational permissions, disk limits and data handling. Availability and exact options depend on the deployed JDK. The goal is to explain why a diagnostic fits the hypothesis, not to run every command during every incident.

```sh
# Discover supported commands for the target JVM.
jcmd PID help

# Thread stacks and lock information; collect several timed samples.
jcmd PID Thread.print -l

# Heap configuration and current usage information.
jcmd PID GC.heap_info

# Bounded Flight Recorder capture; choose a protected output directory.
jcmd PID JFR.start name=incident settings=profile duration=60s filename=/secure/incident.jfr

# Requires NativeMemoryTracking to have been enabled at JVM startup.
jcmd PID VM.native_memory summary

# Potentially intrusive and large; protect the resulting data.
jcmd PID GC.heap_dump /secure/heap.hprof
```

A class histogram or heap dump can change pause behavior and requires space. JFR settings also affect overhead. Investigate the smallest useful signal first. Source [O07].

### A concise answer framework for design and incidents

For design: the invariant is X; this component owns it; this transaction commits it; this event publishes it; a duplicate is handled here; an uncertain remote result is reconciled here; these metrics reveal stuck work.

For an incident: impact began at X; evidence points to Y; the current uncertainty is Z; this mitigation reduces impact with these risks; these measurements will confirm recovery; this follow-up prevents or detects recurrence. Fill this with real observations rather than invented metrics.

### Verification of the included exercises

The core Java source compiled with source and target 8 settings on JDK 21 and passed 73 explicit checks across K01-K15 and K27-K30. Checks include overflow, Unicode, duplicate handling, graph cycles, bounded queues, LRU behavior and opposite-direction concurrent transfers. A separate Java output exercise produced the documented five lines.

The JavaScript debounce implementation passed checks for trailing execution, receiver preservation, cancellation, reuse and invalid arguments. K16-K18 returned the documented rows against a self-contained SQLite dataset. This validates those query result examples, not PostgreSQL execution plans or concurrency semantics.

Spring, AWS, React and PostgreSQL-specific transaction examples are integration templates. They were not run against a live application, AWS account or PostgreSQL server in this environment. Dependency versions, authentication wiring and live service policies must be configured and tested in the appropriate practice or project environment. The source README identifies what each template still requires.


## Research basis and source links

### How the important question marks were selected

The literal ** is a qualitative prioritization mark for recurring topic families seen across independent interview websites, combined with relevance to this JD. It does not mean that each exact wording was independently reported twice. No reliable public denominator was available to calculate interview frequencies, and no official CGI question bank was found or implied. JD marks identify additional role-driven priorities. Candidate reports from other years, locations and seniority levels are useful signals, not a prediction of your Plano interview.

The authored answers and code synthesize the job requirements and standard engineering reasoning. Interview sites were used to identify question families; official documentation was used to check technical details, particularly where popular summaries can be misleading. The references are for verification and further study, not copied answer scripts. Research date is November 29, 2026 in Central time. Online documentation can change; examples in this guide retain their stated version baselines.

| Recurring family | Interview evidence | Examples prioritized in this guide |
| --- | --- | --- |
| Java objects collections and exceptions | I01, I04, I05 | J04-J08, C01-C06 |
| Threads locks executors and JVM concepts | I02, I04, I05 | T02-T12, M01-M05 |
| Dependency injection Boot and transactions | I03, I05, I06 | B01-B03, B07-B08, B13 |
| REST microservices and failure handling | I03, I05, I07, I08 | A02, A05, E02-E06 |
| S3 IAM SDK Lambda and queues | I07, I08 | W01-W08, L01-L09, Q01-Q08 |
| SQL query reasoning and persistence | I04, I07 | D02-D06, K16-K18 |
| React state Hooks rendering and API UI | I09, I10 | R01-R12, K22-K24 |
| Java coding and project discussion | I04, I05 | K01-K14, K28, H01-H03 |

The matrix is topic-level evidence. It is not a numerical ranking. The worked system designs are original practice prompts assembled for this JD. InterviewBit's directly opened page was restricted, so its indexed question content was used. JiQuest was available on the initial open and indexed summary, with a later targeted retrieval blocked; its broad AWS topic listing is supplementary evidence. Technical claims do not rely on these partial-access pages.

### Interview question and candidate report sources

[I01] Baeldung, Java Collections Interview Questions. https://www.baeldung.com/java-collections-interview-questions

[I02] Baeldung, Java Concurrency Interview Questions. https://www.baeldung.com/java-concurrency-interview-questions

[I03] Baeldung, Top Spring Framework Interview Questions. https://www.baeldung.com/spring-interview-questions

[I04] GeeksforGeeks, CGI Interview Experience for Software Engineer, a self-reported 2021 interview. https://www.geeksforgeeks.org/interview-experiences/cgi-interview-experience-for-software-engineer/

[I05] Glassdoor, CGI Senior Software Developer Java candidate reports, including visible 2026 entries from multiple locations. https://www.glassdoor.co.in/Interview/CGI-Interview-Questions-E8452.htm?filter.jobTitleExact=Senior+Software+Developer+%28Java%29

[I06] InterviewBit, Spring Boot Interview Questions, indexed content checked. https://www.interviewbit.com/spring-boot-interview-questions/

[I07] DevGlan, AWS Interview Questions for Java Developers. https://www.devglan.com/interview-questions/aws-java-developers

[I08] JiQuest, AWS Interview Questions and Answers for Java Developers, broad topic overview. https://www.jiquest.com/2026/06/aws-interview-questions-and-answers-for_3.html

[I09] GreatFrontEnd, React Interview Questions and practice topics. https://www.greatfrontend.com/questions/react-interview-questions

[I10] WE, React Interview Questions, topic overview. https://we.inc/guides/react-interview-questions

### Official technical references

[O01] Oracle, HashMap Java 8 API. https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html

[O02] Oracle, ConcurrentHashMap Java 8 API. https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/ConcurrentHashMap.html

[O03] Java Language Specification, Threads and Locks, Java 21. https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html

[O04] Oracle, Virtual Threads, Java 21. https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html

[O05] Oracle, Significant Changes in JDK 24, including synchronization without virtual-thread pinning. https://docs.oracle.com/en/java/javase/24/migrate/significant-changes-jdk-24.html

[O06] Oracle, Troubleshoot Memory Leaks, Java 21. https://docs.oracle.com/en/java/javase/21/troubleshoot/troubleshooting-memory-leaks.html

[O07] Oracle, Diagnostic Tools, Java 21. https://docs.oracle.com/en/java/javase/21/troubleshoot/diagnostic-tools.html

[O08] Spring Boot, Auto-configuration. https://docs.spring.io/spring-boot/reference/using/auto-configuration.html

[O09] Spring Framework, Using Transactional. https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/annotations.html

[O10] IETF RFC 9110, HTTP Semantics. https://www.rfc-editor.org/rfc/rfc9110.html

[O11] Spring Security, OAuth 2.0 Resource Server JWT. https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html

[O12] AWS Prescriptive Guidance, Transactional Outbox. https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html

[O13] AWS, Amazon S3 overview and consistency model. https://docs.aws.amazon.com/AmazonS3/latest/userguide/Welcome.html

[O14] AWS IAM, Policy Evaluation Logic. https://docs.aws.amazon.com/IAM/latest/UserGuide/reference_policies_evaluation-logic.html

[O15] AWS S3, Server-side Encryption with KMS. https://docs.aws.amazon.com/AmazonS3/latest/userguide/UsingKMSEncryption.html

[O16] AWS KMS, Key Policies. https://docs.aws.amazon.com/kms/latest/developerguide/key-policies.html

[O17] AWS S3, Presigned URLs. https://docs.aws.amazon.com/AmazonS3/latest/userguide/using-presigned-url.html

[O18] AWS Lambda, Java Handler. https://docs.aws.amazon.com/lambda/latest/dg/java-handler.html

[O19] AWS Lambda, Concurrency. https://docs.aws.amazon.com/lambda/latest/dg/lambda-concurrency.html

[O20] AWS SDK for Java v2, Default Credentials Provider Chain. https://docs.aws.amazon.com/sdk-for-java/latest/developer-guide/credentials-chain.html

[O21] AWS SDK for Java v2, Reusable Service Clients. https://docs.aws.amazon.com/sdk-for-java/latest/developer-guide/singleton-service-clients.html

[O22] AWS SDK for Java v2, Timeouts. https://docs.aws.amazon.com/sdk-for-java/latest/developer-guide/timeouts.html

[O23] AWS SNS, Fanout to SQS. https://docs.aws.amazon.com/sns/latest/dg/sns-sqs-as-subscriber.html

[O24] AWS SQS, At-least-once Delivery. https://docs.aws.amazon.com/AWSSimpleQueueService/latest/SQSDeveloperGuide/standard-queues-at-least-once-delivery.html

[O25] AWS SQS, FIFO Deduplication Semantics. https://docs.aws.amazon.com/AWSSimpleQueueService/latest/SQSDeveloperGuide/FIFO-queues-exactly-once-processing.html

[O26] AWS SQS, Dead-letter Queues. https://docs.aws.amazon.com/AWSSimpleQueueService/latest/SQSDeveloperGuide/sqs-dead-letter-queues.html

[O27] AWS Lambda, Handling SQS Batch Errors. https://docs.aws.amazon.com/lambda/latest/dg/services-sqs-errorhandling.html

[O28] AWS Lambda, SQS Event Source Configuration. https://docs.aws.amazon.com/lambda/latest/dg/services-sqs-configure.html

[O29] PostgreSQL, Using EXPLAIN. https://www.postgresql.org/docs/current/using-explain.html

[O30] PostgreSQL, Transaction Isolation. https://www.postgresql.org/docs/current/transaction-iso.html

[O31] AWS DynamoDB, Read Consistency. https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/HowItWorks.ReadConsistency.html

[O32] MDN, JavaScript Execution Model. https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Execution_model

[O33] React, Preserving and Resetting State. https://react.dev/learn/preserving-and-resetting-state

[O34] React, Queueing a Series of State Updates. https://react.dev/learn/queueing-a-series-of-state-updates

[O35] React, useEffect. https://react.dev/reference/react/useEffect

[O36] React, You Might Not Need an Effect. https://react.dev/learn/you-might-not-need-an-effect

[O37] React, useMemo. https://react.dev/reference/react/useMemo

[O38] React, useCallback. https://react.dev/reference/react/useCallback

[O39] React, memo. https://react.dev/reference/react/memo

[O40] React, Component and Error Boundaries. https://react.dev/reference/react/Component

[O41] Angular, Making HTTP Requests. https://angular.dev/guide/http/making-requests

[O42] Angular, Signals. https://angular.dev/guide/signals

[O43] AWS CloudWatch, Logs Insights Query Syntax. https://docs.aws.amazon.com/AmazonCloudWatch/latest/logs/CWL_QuerySyntax.html
