import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.LongSupplier;
import java.util.stream.Collectors;

/** Java 8-compatible interview exercises. Run main to execute checks. */
public final class InterviewSolutions {
    private InterviewSolutions() {}

    // K01_BEGIN
    public static OptionalInt firstUniqueCodePoint(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        text.codePoints().forEach(cp -> counts.merge(cp, 1, Integer::sum));
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            if (e.getValue() == 1) return OptionalInt.of(e.getKey());
        }
        return OptionalInt.empty();
    }
    // K01_END

    // K02_BEGIN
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
    // K02_END

    // K03_BEGIN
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
    // K03_END

    // K04_BEGIN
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
    // K04_END

    // K05_BEGIN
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
    // K05_END

    // K06_BEGIN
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
    // K06_END

    // K07_BEGIN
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
    // K07_END

    // K08_BEGIN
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
    // K08_END

    // K09_BEGIN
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
    // K09_END

    // K10_BEGIN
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
    // K10_END

    // K11_BEGIN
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
    // K11_END

    // K12_BEGIN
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
    // K12_END

    // K13_BEGIN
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
    // K13_END

    // K14_BEGIN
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
    // K14_END

    // K15_BEGIN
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
    // K15_END

    // K27_BEGIN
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
    // K27_END

    // K28_BEGIN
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
    // K28_END

    // K29_BEGIN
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
    // K29_END

    // K30_BEGIN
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
    // K30_END

    private static int checks;
    private static void check(boolean value, String message) {
        checks++;
        if (!value) throw new AssertionError(message);
    }
    private static void expect(Class<? extends Throwable> type, Runnable run) {
        checks++;
        try { run.run(); }
        catch (Throwable e) {
            if (type.isInstance(e)) return;
            throw new AssertionError("Unexpected exception", e);
        }
        throw new AssertionError("Expected " + type.getName());
    }
    public static void main(String[] args) throws Exception {
        check(firstUniqueCodePoint("swiss").getAsInt() == 'w', "first unique");
        check(!firstUniqueCodePoint("aabb").isPresent(), "no unique");
        check(!firstUniqueCodePoint("").isPresent(), "empty unique");
        check(firstUniqueCodePoint("\uD83D\uDE00a\uD83D\uDE00b").getAsInt() == 'a', "Unicode");
        check(Arrays.equals(twoSum(new int[]{2,7,11,15}, 9), new int[]{0,1}), "two sum");
        check(Arrays.equals(twoSum(new int[]{3,3}, 6), new int[]{0,1}), "same value");
        check(twoSum(new int[]{Integer.MAX_VALUE,1}, Integer.MIN_VALUE).length == 0, "overflow");
        check(twoSum(new int[]{}, 0).length == 0, "empty sum");
        check(longestUniqueSubstring("abba") == 2, "window never moves backward");
        check(longestUniqueSubstring("abcabcbb") == 3, "window basic");
        check(longestUniqueSubstring("") == 0, "window empty");
        check(longestUniqueSubstring("\uD83D\uDE00a\uD83D\uDE00b") == 3, "window Unicode");
        Employee a = new Employee(1, "Zoe", "IT", "100.00");
        Employee b = new Employee(2, "Amy", "IT", "100.0");
        Employee c = new Employee(3, "Raj", "Ops", "80");
        List<Employee> employees = Arrays.asList(a,b,c,a);
        check(sortedEmployees(employees).get(0) == b, "salary name order");
        check(distinctEmployees(employees).size() == 3, "dedup identity");
        check(payroll(distinctEmployees(employees)).get("IT").compareTo(new BigDecimal("200")) == 0, "payroll");
        check(secondDistinctSalary(employees).get().compareTo(new BigDecimal("80")) == 0, "salary scales");
        check(!secondDistinctSalary(Arrays.asList(a,b)).isPresent(), "only one salary");
        Date date = new Date(100);
        List<String> tags = new ArrayList<>(Arrays.asList("java"));
        Profile profile = new Profile(date, tags);
        date.setTime(200); tags.add("changed"); profile.getJoined().setTime(300);
        check(profile.getJoined().getTime() == 100, "date defensive copy");
        check(profile.getTags().size() == 1, "list defensive copy");
        expect(UnsupportedOperationException.class, () -> profile.getTags().add("x"));
        int[][] intervals = {{8,10},{1,3},{2,6},{10,12}};
        check(Arrays.deepEquals(mergeIntervals(intervals), new int[][]{{1,6},{8,12}}), "merge");
        check(intervals[0][0] == 8, "input not mutated");
        check(mergeIntervals(new int[0][]).length == 0, "merge empty");
        expect(IllegalArgumentException.class, () -> mergeIntervals(new int[][]{{3,2}}));
        check(validBrackets("([]{})"), "brackets");
        check(validBrackets(""), "brackets empty");
        check(!validBrackets("([)]"), "wrong nesting");
        check(!validBrackets("("), "unclosed");
        check(!validBrackets("abc"), "contract rejects text");
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3);
        n1.next = n2; n2.next = n3;
        check(!hasCycle(n1), "acyclic");
        Node reversed = reverse(n1);
        check(reversed == n3 && n3.next == n2 && n2.next == n1 && n1.next == null, "reverse");
        n1.next = n3;
        check(hasCycle(n3), "cyclic");
        expect(IllegalArgumentException.class, () -> reverse(n3));
        check(reverse(null) == null, "empty reverse");
        check(firstIndex(new int[]{1,2,2,2,3},2) == 1, "first duplicate");
        check(firstIndex(new int[]{},1) == -1, "search empty");
        check(firstIndex(new int[]{1,3},2) == -1, "missing");
        Lru<Integer,String> lru = new Lru<>(2);
        lru.put(1,"a"); lru.put(2,"b"); lru.get(1); lru.put(3,"c");
        check(!lru.get(2).isPresent() && lru.get(1).isPresent(), "LRU access order");
        lru.put(1,"updated"); check(lru.size() == 2, "LRU update size");
        check(lru.get(1).get().equals("updated"), "LRU value");
        expect(IllegalArgumentException.class, () -> new Lru<>(0));
        check(topKFrequent(new int[]{1,1,2,2,3},1).equals(Arrays.asList(1)), "heap tie");
        check(topKFrequent(new int[]{3,3,2,1},10).equals(Arrays.asList(3,1,2)), "heap all");
        check(topKFrequent(new int[]{1},0).isEmpty(), "heap zero");
        check(producerConsumerSum(1000,3) == 499500L, "bounded handoff");
        check(producerConsumerSum(0,1) == 0, "empty producer");
        Account x = new Account(1, 100000), y = new Account(2,100000);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            CountDownLatch start = new CountDownLatch(1);
            Future<?> one = pool.submit(() -> { start.await(); for(int i=0;i<10000;i++) transfer(x,y,1); return null; });
            Future<?> two = pool.submit(() -> { start.await(); for(int i=0;i<10000;i++) transfer(y,x,1); return null; });
            start.countDown(); one.get(5,TimeUnit.SECONDS); two.get(5,TimeUnit.SECONDS);
            check(x.balance() == 100000 && y.balance() == 100000, "transfer invariant");
            expect(IllegalStateException.class, () -> transfer(x,y,200000));
            check(x.balance()+y.balance() == 200000, "failed transfer unchanged");
            Account full = new Account(3,Long.MAX_VALUE);
            expect(ArithmeticException.class, () -> transfer(x,full,1));
            check(x.balance() == 100000, "overflow before mutation");
            check(combineWithin(() -> "a", () -> "b", pool,1000).equals("a|b"), "future combination");
            CountDownLatch gate = new CountDownLatch(1);
            try {
                combineWithin(() -> { try {gate.await();} catch(InterruptedException e) {Thread.currentThread().interrupt();} return "late"; }, () -> "b", pool,20);
                throw new AssertionError("Expected timeout");
            } catch (TimeoutException expected) { checks++; }
            finally { gate.countDown(); }
        } finally { pool.shutdownNow(); pool.awaitTermination(5,TimeUnit.SECONDS); }
        long[] now = {0};
        TokenBucket bucket = new TokenBucket(2,1,() -> now[0]);
        check(bucket.allow() && bucket.allow() && !bucket.allow(), "burst bound");
        now[0] = 500_000_000; check(!bucket.allow(), "partial refill");
        now[0] = 1_000_000_000; check(bucket.allow(), "refill");
        now[0] = 100_000_000_000L;
        check(bucket.allow() && bucket.allow() && !bucket.allow(), "capacity cap");
        expect(IllegalArgumentException.class, () -> new TokenBucket(1,Double.NaN,System::nanoTime));
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2); root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        check(levels(root).equals(Arrays.asList(Arrays.asList(1),Arrays.asList(2,3),Arrays.asList(4))), "tree levels");
        check(levels(null).isEmpty(), "empty tree");
        check(longestPalindrome("babad").equals("bab"), "odd palindrome");
        check(longestPalindrome("cbbd").equals("bb"), "even palindrome");
        check(longestPalindrome("").equals(""), "empty palindrome");
        check(longestPalindrome("\uD83D\uDE00a\uD83D\uDE00").equals("\uD83D\uDE00a\uD83D\uDE00"), "Unicode palindrome");
        check(minCoins(new int[]{1,3,4},6) == 2, "DP beats greedy");
        check(minCoins(new int[]{2},3) == -1, "DP impossible");
        check(minCoins(new int[]{},0) == 0, "DP zero");
        expect(IllegalArgumentException.class, () -> minCoins(new int[]{0},1));
        check(taskOrder(4,new int[][]{{0,1},{0,2},{1,3},{2,3}}).equals(Arrays.asList(0,1,2,3)), "topological order");
        check(taskOrder(2,new int[][]{{0,1},{0,1}}).equals(Arrays.asList(0,1)), "duplicate edge");
        check(taskOrder(0,new int[][]{}).isEmpty(), "empty graph");
        expect(IllegalStateException.class, () -> taskOrder(2,new int[][]{{0,1},{1,0}}));
        expect(IllegalArgumentException.class, () -> taskOrder(1,new int[][]{{0,2}}));
        System.out.println("PASS: " + checks + " checks across K01-K15 and K27-K30");
    }
}
