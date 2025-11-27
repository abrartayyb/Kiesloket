import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * Simple benchmark runner for comparing ArrayDeque vs LinkedList
 * No external dependencies required - uses System.nanoTime()
 */
public class SimpleDequeLinkedListBenchmark {
    // Test data types
    enum DataType {
        STRING, INTEGER, OBJECT
    }

    // Custom test object
    static class TestObject {
        private final String name;
        private final int value;
        private final double score;

        public TestObject(int index) {
            this.name = "Object_" + index;
            this.value = index;
            this.score = Math.random() * 100;
        }

        @Override
        public String toString() {
            return name + ":" + value + ":" + score;
        }
    }

    // Result holder
    static class BenchmarkResult {
        String operation;
        String dataStructure;
        DataType dataType;
        int size;
        long timeNanos;
        double timeMillis;

        BenchmarkResult(String operation, String dataStructure, DataType dataType, int size, long timeNanos) {
            this.operation = operation;
            this.dataStructure = dataStructure;
            this.dataType = dataType;
            this.size = size;
            this.timeNanos = timeNanos;
            this.timeMillis = timeNanos / 1_000_000.0;
        }

        // Table structure
        @Override
        public String toString() {
            return String.format("%-20s | %-12s | %-8s | %8d | %10.3f ms | %12d ns",
                    operation, dataStructure, dataType, size, timeMillis, timeNanos);
        }
    }

    public static void main(String[] args) {
        System.out.println("-".repeat(90));
        System.out.println("ARRAYDEQUE vs LINKEDLIST PERFORMANCE");
        System.out.println("-".repeat(90));
        System.out.println();

        // Test configurations
        int[] sizes = { 100, 1000, 10000, 100000 };
        DataType[] dataTypes = { DataType.STRING, DataType.INTEGER, DataType.OBJECT };
        int benchmarkRuns = 5;

        List<BenchmarkResult> results = new ArrayList<>();

        for (DataType dataType : dataTypes) {
            System.out.println("Testing " + dataType + " data type:");
            System.out.println("-".repeat(90));
            System.out.printf("%-20s | %-12s | %-8s | %8s | %10s | %12s%n",
                    "Operation", "Structure", "DataType", "Size", "Time (ms)", "Time (ns)");
            System.out.println("-".repeat(90));

            for (int size : sizes) {
                List<Object> testData = generateTestData(dataType, size);

                // Queue Operations (FIFO)
                results.add(queueOperations("ArrayDeque", testData, dataType, size, benchmarkRuns));
                results.add(queueOperations("LinkedList", testData, dataType, size, benchmarkRuns));

                // Stack Operations (LIFO)
                results.add(stackOperations("ArrayDeque", testData, dataType, size, benchmarkRuns));
                results.add(stackOperations("LinkedList", testData, dataType, size, benchmarkRuns));

                // Deque Operations (Both ends)
                results.add(dequeOperations("ArrayDeque", testData, dataType, size, benchmarkRuns));
                results.add(dequeOperations("LinkedList", testData, dataType, size, benchmarkRuns));

                // Middle insertion (LinkedList only, ArrayDeque doesn't support efficient
                // middle insertion)
                if (size <= 10000) { // Avoid very slow operations
                    results.add(benchmarkMiddleInsertion("LinkedList", testData, dataType, size, benchmarkRuns));
                }

                // Iteration
                results.add(iteration("ArrayDeque", testData, dataType, size, benchmarkRuns));
                results.add(iteration("LinkedList", testData, dataType, size, benchmarkRuns));
                System.out.println();
            }

            // Print summary
            printSummaryAnalysis(results);
        }
    }

    private static List<Object> generateTestData(DataType dataType, int size) {
        List<Object> data = new ArrayList<>();
        switch (dataType) {
            case STRING:
                for (int i = 0; i < size; i++) {
                    data.add("String_" + i + "_" + Integer.toHexString(i));
                }
                break;
            case INTEGER:
                for (int i = 0; i < size; i++) {
                    data.add(i);
                }
                break;
            case OBJECT:
                for (int i = 0; i < size; i++) {
                    data.add(new TestObject(i));
                }
                break;
            default:
                throw new IllegalArgumentException("Unsupported data type: " + dataType);
        }
        return data;
    }

    private static BenchmarkResult queueOperations(String structure, List<Object> testData,
            DataType dataType, int size, int benchmarkRuns) {
        // Actual benchmark
        long totalTime = 0;
        for (int i = 0; i < benchmarkRuns; i++) {
            long startTime = System.nanoTime();
            runQueueOperations(structure, testData);
            totalTime += (System.nanoTime() - startTime);
        }

        long avgTime = totalTime / benchmarkRuns;
        BenchmarkResult result = new BenchmarkResult("Queue (FIFO)", structure, dataType, size, avgTime);
        System.out.println(result);
        return result;
    }

    private static void runQueueOperations(String structure, List<Object> testData) {
        if ("ArrayDeque".equals(structure)) {
            ArrayDeque<Object> deque = new ArrayDeque<>();
            for (Object item : testData) {
                deque.offer(item);
            }
            while (!deque.isEmpty()) {
                deque.poll();
            }
        } else {
            LinkedList<Object> list = new LinkedList<>();
            for (Object item : testData) {
                list.offer(item);
            }
            while (!list.isEmpty()) {
                list.poll();
            }
        }
    }

    private static BenchmarkResult stackOperations(String structure, List<Object> testData,
            DataType dataType, int size, int benchmarkRuns) {
        // Actual benchmark
        long totalTime = 0;
        for (int i = 0; i < benchmarkRuns; i++) {
            long startTime = System.nanoTime();
            runStackOperations(structure, testData);
            totalTime += (System.nanoTime() - startTime);
        }

        long avgTime = totalTime / benchmarkRuns;
        BenchmarkResult result = new BenchmarkResult("Stack (LIFO)", structure, dataType, size, avgTime);
        System.out.println(result);
        return result;
    }

    private static void runStackOperations(String structure, List<Object> testData) {
        if ("ArrayDeque".equals(structure)) {
            ArrayDeque<Object> deque = new ArrayDeque<>();
            for (Object item : testData) {
                deque.push(item);
            }
            while (!deque.isEmpty()) {
                deque.pop();
            }
        } else {
            LinkedList<Object> list = new LinkedList<>();
            for (Object item : testData) {
                list.push(item);
            }
            while (!list.isEmpty()) {
                list.pop();
            }
        }
    }

    private static BenchmarkResult dequeOperations(String structure, List<Object> testData,
            DataType dataType, int size, int benchmarkRuns) {
        long totalTime = 0;
        for (int i = 0; i < benchmarkRuns; i++) {
            long startTime = System.nanoTime();
            runDequeOperations(structure, testData);
            totalTime += (System.nanoTime() - startTime);
        }

        long avgTime = totalTime / benchmarkRuns;
        BenchmarkResult result = new BenchmarkResult("Deque (Both ends)", structure, dataType, size, avgTime);
        System.out.println(result);
        return result;
    }

    private static void runDequeOperations(String structure, List<Object> testData) {
        if ("ArrayDeque".equals(structure)) {
            ArrayDeque<Object> deque = new ArrayDeque<>();
            for (int i = 0; i < testData.size(); i++) {
                if (i % 2 == 0) {
                    deque.addFirst(testData.get(i));
                } else {
                    deque.addLast(testData.get(i));
                }
            }
            while (!deque.isEmpty()) {
                if (deque.size() % 2 == 0) {
                    deque.removeFirst();
                } else {
                    deque.removeLast();
                }
            }
        } else {
            LinkedList<Object> list = new LinkedList<>();
            for (int i = 0; i < testData.size(); i++) {
                if (i % 2 == 0) {
                    list.addFirst(testData.get(i));
                } else {
                    list.addLast(testData.get(i));
                }
            }
            while (!list.isEmpty()) {
                if (list.size() % 2 == 0) {
                    list.removeFirst();
                } else {
                    list.removeLast();
                }
            }
        }
    }

    private static BenchmarkResult iteration(String structure, List<Object> testData,
            DataType dataType, int size, int benchmarkRuns) {

        // Actual benchmark
        long totalTime = 0;
        for (int i = 0; i < benchmarkRuns; i++) {
            long startTime = System.nanoTime();
            runIteration(structure, testData);
            totalTime += (System.nanoTime() - startTime);
        }

        long avgTime = totalTime / benchmarkRuns;
        BenchmarkResult result = new BenchmarkResult("Iteration", structure, dataType, size, avgTime);
        System.out.println(result);
        return result;
    }

    private static void runIteration(String structure, List<Object> testData) {
        if ("ArrayDeque".equals(structure)) {
            ArrayDeque<Object> deque = new ArrayDeque<>(testData);
            long count = 0;
            for (Object item : deque) {
                count++;
            }
        } else {
            LinkedList<Object> list = new LinkedList<>(testData);
            long count = 0;
            for (Object item : list) {
                count++;
            }
        }
    }

    private static BenchmarkResult benchmarkMiddleInsertion(String structure, List<Object> testData,
            DataType dataType, int size, int benchmarkRuns) {
        // Actual benchmark
        long totalTime = 0;
        for (int i = 0; i < benchmarkRuns; i++) {
            long startTime = System.nanoTime();
            runMiddleInsertion(testData);
            totalTime += (System.nanoTime() - startTime);
        }

        long avgTime = totalTime / benchmarkRuns;
        BenchmarkResult result = new BenchmarkResult("Middle Insertion", structure, dataType, size, avgTime);
        System.out.println(result);
        return result;
    }

    private static void runMiddleInsertion(List<Object> testData) {
        LinkedList<Object> list = new LinkedList<>();
        // Add initial elements
        for (int i = 0; i < testData.size() / 2; i++) {
            list.add(testData.get(i));
        }
        // Insert in middle
        for (int i = testData.size() / 2; i < testData.size(); i++) {
            list.add(list.size() / 2, testData.get(i));
        }
    }

    private static void printSummaryAnalysis(List<BenchmarkResult> results) {
        System.out.println("=".repeat(90));
        System.out.println("PERFORMANCE ANALYSIS SUMMARY");
        System.out.println("=".repeat(90));

        // Group by operation and analyze
        Map<String, List<BenchmarkResult>> byOperation = new HashMap<>();
        for (BenchmarkResult result : results) {
            byOperation.computeIfAbsent(result.operation, k -> new ArrayList<>()).add(result);
        }

        for (Map.Entry<String, List<BenchmarkResult>> entry : byOperation.entrySet()) {
            String operation = entry.getKey();
            List<BenchmarkResult> operationResults = entry.getValue();

            System.out.println("\n" + operation + " Performance:");
            System.out.println("-".repeat(50));

            // Compare ArrayDeque vs LinkedList for this operation
            long arrayDequeTotal = operationResults.stream()
                    .filter(r -> "ArrayDeque".equals(r.dataStructure))
                    .mapToLong(r -> r.timeNanos)
                    .sum();

            long linkedListTotal = operationResults.stream()
                    .filter(r -> "LinkedList".equals(r.dataStructure))
                    .mapToLong(r -> r.timeNanos)
                    .sum();

            if (arrayDequeTotal > 0 && linkedListTotal > 0) {
                double ratio = (double) linkedListTotal / arrayDequeTotal;
                if (ratio > 1.1) {
                    System.out.printf("ArrayDeque is %.2fx faster than LinkedList%n", ratio);
                } else if (ratio < 0.9) {
                    System.out.printf("LinkedList is %.2fx faster than ArrayDeque%n", 1.0 / ratio);
                } else {
                    System.out.println("Performance is roughly equivalent");
                }
            } else if (arrayDequeTotal > 0) {
                System.out.println("Only ArrayDeque results available for this operation");
            } else if (linkedListTotal > 0) {
                System.out.println("Only LinkedList results available for this operation");
            } else {
                System.out.println("No results available for this operation");
            }
        }
    }
}