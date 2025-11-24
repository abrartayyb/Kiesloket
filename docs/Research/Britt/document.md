# How do ArrayDeque and LinkedList compare in performance across deque operations?

## Introduction

In Java's Collections Framework, both ArrayDeque and LinkedList implement the Deque interface, providing the double-ended queue functionality.

This document investigates how ArrayDeque and LinkedList compare in performance across different deque operations. The performance is measured in terms of execution speed, captured in nanoseconds using Java's System.nanoTime() method.

Additionally, this document explores if different data types (String, Integer, and Object) affect the performance of these data structures and if there is a specific operation where one implementation outperforms the other.

## LinkedList

A LinkedList is a doubly linked list implementation of the List and Deque interfaces offered by the Java Collections Framework.

LinkedLists are made up of Nodes, containing a data element and references. These references are to the next and previous elements within the list.

_(GeeksforGeeks. (2025a, July 23), JA-VA Code Administrator. (2023, October 6), Oracle. (n.d.-d), Sahani, B. (2024, February 4), _W3Schools.com_. (n.d.).)_

## ArrayDeque

An ArrayDeque is a resizable array implementation of the Deque interface that is offered by the Java Collections Framework.

ArrayDeques are implemented as a double-ended Queue. This means the array doubles in size when the array is filled, and the head and tail pointers meet when an element is added.

The ArrayDeque operation does not support null operations.

_(Baeldung, & Piwowarek, G. (2017, November 11)), GeeksforGeeks. (2025b, October 25), JA-VA Code Administrator. (2023, October 6), Oracle. (n.d.-a), Oracle. (n.d.-b), Sahani, B. (2024, February 4)_

## Deque operations

Deque operations stands for Double-Ended Queue operations -- this allows for efficient insertions and deletions at both ends of the queue. _(Oracle. (n.d.-a), Oracle. (n.d.-b), Oracle. (n.d.-c).)_

It covers multiple operations:

- Front operations
- Back operations
- Mixed operations

### Front operations

- Inserting new data at the front of the queue (addFirst(element) / offerFirstelement())
- Removing the first element from the queue (removeFirst() / pollFirst())
- Get the first element without removing it from the queue (getFirst() / peekFirst())

_(Oracle. (n.d.-a), Oracle. (n.d.-b), Oracle. (n.d.-c).)_

### Back operations

- Inserting new data at the back of the queue (addLast(element) / offerLast(element))
- Removing the last element at the back of the queue (removeLast() / pollLast())
- Get the last element without removing it from the queue (getLast() / peekLast())

_(Oracle. (n.d.-a), Oracle. (n.d.-b), Oracle. (n.d.-c).)_

### Mixed operations

- irregular implementation of front and back operations.

### Stack implementation

Stack implementations follow a last in first out implementation. This means the last element added will be the first to be removed. This would usually follow the process of adding and removing elements at the front of the queue.

### Queue implementation

Queue implementations follow a first in first out implementation. This means the first element to be added will be the first to be removed. This would usually follow the process of adding elements at the back and removing elements from the front of the queue.

## Experiment

In order to test the deque operations, they have been tested with several data types, in order to see if the datatype would have any effect on the speed of the operations.

The tested data types are:

- String
- Integer
- Object (includes a String, int and double value)

The tests are set up to run each operation five times. For each time the operation runs the time the operation takes is measured in nanoseconds (using System.nanoTime()).

From the five runs the average duration time is calculated. The results of the runs are printed in a table format, and following these a short summary of which option (ArrayDeque or LinkedList) was faster.

### Additional context

- Because ArrayDeque cannot handle null values, they have not been included in the test.
- Because ArrayDeque has difficulty handling middle insertions, only the linkedList operation for that has been tested, and thus there is no data for the ArrayDeque middle insertions operation.

_(Oracle. (n.d.-a), Oracle. (n.d.-b), Oracle. (n.d.-c).)_

### Code

The code used to test the different implementations and comparing the results.

```
# How do ArrayDeque and LinkedList compare in performance across deque operations?

## Introduction

In Java's Collections Framework, both ArrayDeque and LinkedList implement the Deque interface, providing the double-ended queue functionality.

This document investigates how ArrayDeque and LinkedList compare in performance across different deque operations. The performance is measured in terms of execution speed, captured in nanoseconds using Java's System.nanoTime() method.

Additionally, this document explores if different data types (String, Integer, and Object) affect the performance of these data structures and if there is a specific operation where one implementation outperforms the other.

## LinkedList

A LinkedList is a doubly linked list implementation of the List and Deque interfaces offered by the Java Collections Framework.

LinkedLists are made up of Nodes, containing a data element and references. These references are to the next and previous elements within the list.

## ArrayDeque

An ArrayDeque is a resizable array implementation of the Deque interface that is offered by the Java Collections Framework.

ArrayDeques are implemented as a double-ended Queue. This means the array doubles in size when the array is filled, and the head and tail pointers meet when an element is added.

The ArrayDeque operation does not support null operations.

## Deque operations

Deque operations stands for Double-Ended Queue operations -- this allows for efficient insertions and deletions at both ends of the queue.

It covers multiple operations:

- Front operations
- Back operations
- Mixed operations

### Front operations

- Inserting new data at the front of the queue (addFirst(element) / offerFirstelement())
- Removing the first element from the queue (removeFirst() / pollFirst())
- Get the first element without removing it from the queue (getFirst() / peekFirst())

### Back operations

- Inserting new data at the back of the queue (addLast(element) / offerLast(element))
- Removing the last element at the back of the queue (removeLast() / pollLast())
- Get the last element without removing it from the queue (getLast() / peekLast())

### Mixed operations

- irregular implementation of front and back operations.

### Stack implementation

Stack implementations follow a last in first out implementation. This means the last element added will be the first to be removed. This would usually follow the process of adding and removing elements at the front of the queue.

### Queue implementation

Queue implementations follow a first in first out implementation. This means the first element to be added will be the first to be removed. This would usually follow the process of adding elements at the back and removing elements from the front of the queue.

## Experiment

In order to test the deque operations, they have been tested with several data types, in order to see if the datatype would have any effect on the speed of the operations.

The tested data types are:

- String
- int
- Object (includes a String, int and double value)

The tests are set up to run each operation five times. For each time the operation runs the time the operation takes is measured in nanoseconds (using System.nanoTime()). 

From the five runs the average duration time is calculated. The results of the runs are printed in a table format, and following these a short summary of which option (ArrayDeque or LinkedList) was faster.

### Additional context

- Because ArrayDeque cannot handle null values, they have not been included in the test.
- Because ArrayDeque has difficulty handling middle insertions, only the linkedList operation for that has been tested, and thus there is no data for the ArrayDeque middle insertions operation.

### Code

The code used to test the different implementations and comparing the results.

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
```

## Results

For the String data type:
- Deque (Both ends) Performance: LinkedList is 1,17x faster than ArrayDeque
- Middle Insertion Performance: Only LinkedList results available for this operation
- Iteration Performance: ArrayDeque is 1,40x faster than LinkedList
- Queue (FIFO) Performance: Performance is roughly equivalent 
- Stack (LIFO) Performance: ArrayDeque is 1,61x faster than LinkedList

For the Integer data type:
- Deque (Both ends) Performance: LinkedList is 1,13x faster than ArrayDeque 
- Middle Insertion Performance: Only LinkedList results available for this operation 
- Iteration Performance: ArrayDeque is 1,45x faster than LinkedList
- Queue (FIFO) Performance: ArrayDeque is 1,11x faster than LinkedList
- Stack (LIFO) Performance: ArrayDeque is 1,61x faster than LinkedList

For the Object data type:

- Deque (Both ends) Performance: LinkedList is 1,35x faster than ArrayDeque
- Middle Insertion Performance: Only LinkedList results available for this operation
- Iteration Performance: ArrayDeque is 1,40x faster than LinkedList
- Queue (FIFO) Performance: ArrayDeque is 1,13x faster than LinkedList
- Stack (LIFO) Performance: ArrayDeque is 1,54x faster than LinkedList

```
------------------------------------------------------------------------------------------
ARRAYDEQUE vs LINKEDLIST PERFORMANCE
------------------------------------------------------------------------------------------

Testing STRING data type:
------------------------------------------------------------------------------------------
Operation            | Structure    | DataType |     Size |  Time (ms) |    Time (ns)
------------------------------------------------------------------------------------------
Queue (FIFO)         | ArrayDeque   | STRING   |      100 |      0,066 ms |        66040 ns
Queue (FIFO)         | LinkedList   | STRING   |      100 |      0,112 ms |       111520 ns
Stack (LIFO)         | ArrayDeque   | STRING   |      100 |      0,037 ms |        37300 ns
Stack (LIFO)         | LinkedList   | STRING   |      100 |      0,035 ms |        35340 ns
Deque (Both ends)    | ArrayDeque   | STRING   |      100 |      0,042 ms |        42300 ns
Deque (Both ends)    | LinkedList   | STRING   |      100 |      0,028 ms |        27940 ns
Middle Insertion     | LinkedList   | STRING   |      100 |      0,037 ms |        36960 ns
Iteration            | ArrayDeque   | STRING   |      100 |      0,185 ms |       185160 ns
Iteration            | LinkedList   | STRING   |      100 |      0,071 ms |        70780 ns

Queue (FIFO)         | ArrayDeque   | STRING   |     1000 |      0,264 ms |       263820 ns
Queue (FIFO)         | LinkedList   | STRING   |     1000 |      0,212 ms |       211780 ns
Stack (LIFO)         | ArrayDeque   | STRING   |     1000 |      0,255 ms |       255160 ns
Stack (LIFO)         | LinkedList   | STRING   |     1000 |      0,195 ms |       194920 ns
Deque (Both ends)    | ArrayDeque   | STRING   |     1000 |      0,192 ms |       191760 ns
Deque (Both ends)    | LinkedList   | STRING   |     1000 |      0,199 ms |       199320 ns
Middle Insertion     | LinkedList   | STRING   |     1000 |      0,646 ms |       645600 ns
Iteration            | ArrayDeque   | STRING   |     1000 |      0,133 ms |       132940 ns
Iteration            | LinkedList   | STRING   |     1000 |      0,157 ms |       156880 ns

Queue (FIFO)         | ArrayDeque   | STRING   |    10000 |      1,337 ms |      1337040 ns
Queue (FIFO)         | LinkedList   | STRING   |    10000 |      1,132 ms |      1132240 ns
Stack (LIFO)         | ArrayDeque   | STRING   |    10000 |      1,635 ms |      1635080 ns
Stack (LIFO)         | LinkedList   | STRING   |    10000 |      1,198 ms |      1197820 ns
Deque (Both ends)    | ArrayDeque   | STRING   |    10000 |      1,756 ms |      1756000 ns
Deque (Both ends)    | LinkedList   | STRING   |    10000 |      0,970 ms |       969860 ns
Middle Insertion     | LinkedList   | STRING   |    10000 |     34,189 ms |     34189260 ns
Iteration            | ArrayDeque   | STRING   |    10000 |      1,278 ms |      1277620 ns
Iteration            | LinkedList   | STRING   |    10000 |      0,893 ms |       893000 ns

Queue (FIFO)         | ArrayDeque   | STRING   |   100000 |      1,634 ms |      1633920 ns
Queue (FIFO)         | LinkedList   | STRING   |   100000 |      2,113 ms |      2112760 ns
Stack (LIFO)         | ArrayDeque   | STRING   |   100000 |      1,795 ms |      1794600 ns
Stack (LIFO)         | LinkedList   | STRING   |   100000 |      4,561 ms |      4560540 ns
Deque (Both ends)    | ArrayDeque   | STRING   |   100000 |      1,864 ms |      1863720 ns
Deque (Both ends)    | LinkedList   | STRING   |   100000 |      2,099 ms |      2099460 ns
Iteration            | ArrayDeque   | STRING   |   100000 |      1,409 ms |      1409320 ns
Iteration            | LinkedList   | STRING   |   100000 |      3,079 ms |      3078860 ns

==========================================================================================
PERFORMANCE ANALYSIS SUMMARY
==========================================================================================

Deque (Both ends) Performance:
--------------------------------------------------
LinkedList is 1,17x faster than ArrayDeque

Middle Insertion Performance:
--------------------------------------------------
Only LinkedList results available for this operation

Iteration Performance:
--------------------------------------------------
ArrayDeque is 1,40x faster than LinkedList

Queue (FIFO) Performance:
--------------------------------------------------
Performance is roughly equivalent

Stack (LIFO) Performance:
--------------------------------------------------
ArrayDeque is 1,61x faster than LinkedList
Testing INTEGER data type:
------------------------------------------------------------------------------------------
Operation            | Structure    | DataType |     Size |  Time (ms) |    Time (ns)
------------------------------------------------------------------------------------------
Queue (FIFO)         | ArrayDeque   | INTEGER  |      100 |      0,003 ms |         3000 ns
Queue (FIFO)         | LinkedList   | INTEGER  |      100 |      0,003 ms |         2500 ns
Stack (LIFO)         | ArrayDeque   | INTEGER  |      100 |      0,003 ms |         3080 ns
Stack (LIFO)         | LinkedList   | INTEGER  |      100 |      0,001 ms |          840 ns
Deque (Both ends)    | ArrayDeque   | INTEGER  |      100 |      0,003 ms |         3340 ns
Deque (Both ends)    | LinkedList   | INTEGER  |      100 |      0,003 ms |         3060 ns
Middle Insertion     | LinkedList   | INTEGER  |      100 |      0,013 ms |        13040 ns
Iteration            | ArrayDeque   | INTEGER  |      100 |      0,016 ms |        16340 ns
Iteration            | LinkedList   | INTEGER  |      100 |      0,007 ms |         7280 ns

Queue (FIFO)         | ArrayDeque   | INTEGER  |     1000 |      0,088 ms |        87660 ns
Queue (FIFO)         | LinkedList   | INTEGER  |     1000 |      0,043 ms |        42640 ns
Stack (LIFO)         | ArrayDeque   | INTEGER  |     1000 |      0,012 ms |        11900 ns
Stack (LIFO)         | LinkedList   | INTEGER  |     1000 |      0,007 ms |         6860 ns
Deque (Both ends)    | ArrayDeque   | INTEGER  |     1000 |      0,054 ms |        53960 ns
Deque (Both ends)    | LinkedList   | INTEGER  |     1000 |      0,031 ms |        30680 ns
Middle Insertion     | LinkedList   | INTEGER  |     1000 |      0,482 ms |       481880 ns
Iteration            | ArrayDeque   | INTEGER  |     1000 |      0,009 ms |         9020 ns
Iteration            | LinkedList   | INTEGER  |     1000 |      0,026 ms |        26440 ns

Queue (FIFO)         | ArrayDeque   | INTEGER  |    10000 |      0,183 ms |       182560 ns
Queue (FIFO)         | LinkedList   | INTEGER  |    10000 |      0,201 ms |       200880 ns
Stack (LIFO)         | ArrayDeque   | INTEGER  |    10000 |      0,065 ms |        64620 ns
Stack (LIFO)         | LinkedList   | INTEGER  |    10000 |      0,066 ms |        66380 ns
Deque (Both ends)    | ArrayDeque   | INTEGER  |    10000 |      0,239 ms |       238540 ns
Deque (Both ends)    | LinkedList   | INTEGER  |    10000 |      0,267 ms |       266500 ns
Middle Insertion     | LinkedList   | INTEGER  |    10000 |     35,403 ms |     35402580 ns
Iteration            | ArrayDeque   | INTEGER  |    10000 |      0,082 ms |        81860 ns
Iteration            | LinkedList   | INTEGER  |    10000 |      0,077 ms |        76700 ns

Queue (FIFO)         | ArrayDeque   | INTEGER  |   100000 |      0,566 ms |       565780 ns
Queue (FIFO)         | LinkedList   | INTEGER  |   100000 |      0,767 ms |       766760 ns
Stack (LIFO)         | ArrayDeque   | INTEGER  |   100000 |      0,667 ms |       667280 ns
Stack (LIFO)         | LinkedList   | INTEGER  |   100000 |      1,121 ms |      1121100 ns
Deque (Both ends)    | ArrayDeque   | INTEGER  |   100000 |      1,372 ms |      1372100 ns
Deque (Both ends)    | LinkedList   | INTEGER  |   100000 |      1,279 ms |      1279140 ns
Iteration            | ArrayDeque   | INTEGER  |   100000 |      0,765 ms |       765140 ns
Iteration            | LinkedList   | INTEGER  |   100000 |      1,310 ms |      1309560 ns

==========================================================================================
PERFORMANCE ANALYSIS SUMMARY
==========================================================================================

Deque (Both ends) Performance:
--------------------------------------------------
LinkedList is 1,13x faster than ArrayDeque

Middle Insertion Performance:
--------------------------------------------------
Only LinkedList results available for this operation

Iteration Performance:
--------------------------------------------------
ArrayDeque is 1,45x faster than LinkedList

Queue (FIFO) Performance:
--------------------------------------------------
ArrayDeque is 1,11x faster than LinkedList

Stack (LIFO) Performance:
--------------------------------------------------
ArrayDeque is 1,61x faster than LinkedList
Testing OBJECT data type:
------------------------------------------------------------------------------------------
Operation            | Structure    | DataType |     Size |  Time (ms) |    Time (ns)
------------------------------------------------------------------------------------------
Queue (FIFO)         | ArrayDeque   | OBJECT   |      100 |      0,002 ms |         1700 ns
Queue (FIFO)         | LinkedList   | OBJECT   |      100 |      0,006 ms |         6220 ns
Stack (LIFO)         | ArrayDeque   | OBJECT   |      100 |      0,002 ms |         1820 ns
Stack (LIFO)         | LinkedList   | OBJECT   |      100 |      0,002 ms |         1560 ns
Deque (Both ends)    | ArrayDeque   | OBJECT   |      100 |      0,002 ms |         1760 ns
Deque (Both ends)    | LinkedList   | OBJECT   |      100 |      0,001 ms |         1100 ns
Middle Insertion     | LinkedList   | OBJECT   |      100 |      0,004 ms |         3560 ns
Iteration            | ArrayDeque   | OBJECT   |      100 |      0,007 ms |         6820 ns
Iteration            | LinkedList   | OBJECT   |      100 |      0,006 ms |         5940 ns

Queue (FIFO)         | ArrayDeque   | OBJECT   |     1000 |      0,091 ms |        90680 ns
Queue (FIFO)         | LinkedList   | OBJECT   |     1000 |      0,019 ms |        18740 ns
Stack (LIFO)         | ArrayDeque   | OBJECT   |     1000 |      0,016 ms |        16080 ns
Stack (LIFO)         | LinkedList   | OBJECT   |     1000 |      0,057 ms |        57420 ns
Deque (Both ends)    | ArrayDeque   | OBJECT   |     1000 |      0,024 ms |        23540 ns
Deque (Both ends)    | LinkedList   | OBJECT   |     1000 |      0,015 ms |        14500 ns
Middle Insertion     | LinkedList   | OBJECT   |     1000 |      0,291 ms |       290840 ns
Iteration            | ArrayDeque   | OBJECT   |     1000 |      0,006 ms |         6420 ns
Iteration            | LinkedList   | OBJECT   |     1000 |      0,012 ms |        12120 ns

Queue (FIFO)         | ArrayDeque   | OBJECT   |    10000 |      0,149 ms |       149120 ns
Queue (FIFO)         | LinkedList   | OBJECT   |    10000 |      0,117 ms |       116680 ns
Stack (LIFO)         | ArrayDeque   | OBJECT   |    10000 |      0,122 ms |       121520 ns
Stack (LIFO)         | LinkedList   | OBJECT   |    10000 |      0,119 ms |       118980 ns
Deque (Both ends)    | ArrayDeque   | OBJECT   |    10000 |      0,117 ms |       117480 ns
Deque (Both ends)    | LinkedList   | OBJECT   |    10000 |      0,099 ms |        98960 ns
Middle Insertion     | LinkedList   | OBJECT   |    10000 |     33,553 ms |     33552780 ns
Iteration            | ArrayDeque   | OBJECT   |    10000 |      0,054 ms |        54020 ns
Iteration            | LinkedList   | OBJECT   |    10000 |      0,111 ms |       111440 ns

Queue (FIFO)         | ArrayDeque   | OBJECT   |   100000 |      1,040 ms |      1040200 ns
Queue (FIFO)         | LinkedList   | OBJECT   |   100000 |      1,426 ms |      1426040 ns
Stack (LIFO)         | ArrayDeque   | OBJECT   |   100000 |      1,017 ms |      1017240 ns
Stack (LIFO)         | LinkedList   | OBJECT   |   100000 |      1,308 ms |      1307600 ns
Deque (Both ends)    | ArrayDeque   | OBJECT   |   100000 |      1,943 ms |      1943020 ns
Deque (Both ends)    | LinkedList   | OBJECT   |   100000 |      0,627 ms |       627260 ns
Iteration            | ArrayDeque   | OBJECT   |   100000 |      0,585 ms |       585240 ns
Iteration            | LinkedList   | OBJECT   |   100000 |      0,605 ms |       604980 ns

==========================================================================================
PERFORMANCE ANALYSIS SUMMARY
==========================================================================================

Deque (Both ends) Performance:
--------------------------------------------------
LinkedList is 1,35x faster than ArrayDeque

Middle Insertion Performance:
--------------------------------------------------
Only LinkedList results available for this operation

Iteration Performance:
--------------------------------------------------
ArrayDeque is 1,40x faster than LinkedList

Queue (FIFO) Performance:
--------------------------------------------------
ArrayDeque is 1,13x faster than LinkedList

Stack (LIFO) Performance:
--------------------------------------------------
ArrayDeque is 1,54x faster than LinkedList
```

## Conclusion

This experiment set out to compare the performance of ArrayDeque and LinkedList across several deque operations and data types. The results show that there is no single fastest implementation; instead, each structure performs best under different conditions.

Key findings:
- ArrayDeque is faster for stack (LIFO) operations, queue (FIFO) operations, and iteration.
- LinkedList is faster for mixed operations involving both ends of the deque.
- LinkedList is the only practical choice for middle insertions, which ArrayDeque does not handle efficiently.
- Data type (String, int, Object) did not meaningfully affect the performance rankings.

Practical recommendation:
- Use ArrayDeque for most queue and stack workloads due to its speed and memory efficiency
- use LinkedList when frequent both-end operations or middle insertions are required, or when the data might contain null values.

## Sources
Baeldung, & Piwowarek, G. (2017, November 11). _Introduction to the Java ArrayDeque_. Baeldung. Retrieved November 14, 2025, from https://www.baeldung.com/java-array-deque

GeeksforGeeks. (2025a, July 23). _Linked List data structure_. GeeksforGeeks. https://www.geeksforgeeks.org/dsa/linked-list-data-structure/

GeeksforGeeks. (2025b, October 25). _ArrayDeque in java_. GeeksforGeeks. https://www.geeksforgeeks.org/java/arraydeque-in-java/

JA-VA Code Administrator. (2023, October 6). _Linkedlist vs Arraydeque: Comparing_. JA-VA Code. https://java-performance.info/linkedlist-performance/

Oracle. (n.d.-a). _ArrayDeque (Java Platform SE 8 )_. https://docs.oracle.com/javase/8/docs/api/java/util/ArrayDeque.html

Oracle. (n.d.-b). _ArrayDeque (Java SE 11 & JDK 11 )_. https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/ArrayDeque.html

Oracle. (n.d.-c). _Deque Implementations (The JavaTM Tutorials > Collections > Implementations)_. https://docs.oracle.com/javase/tutorial/collections/implementations/deque.html

Oracle. (n.d.-d). _LinkedList (Java Platform SE 8 )_. https://docs.oracle.com/javase/8/docs/api/java/util/LinkedList.html

Sahani, B. (2024, February 4). _ArrayDeque vs LinkedList details explaination_. Medium. Retrieved November 14, 2025, from https://codingwithbikash.medium.com/arraydeque-vs-linkedlist-details-explaination-8f24a9c4c28a

_W3Schools.com_. (n.d.). https://www.w3schools.com/java/java_linkedlist.asp

