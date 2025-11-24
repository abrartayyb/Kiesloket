# Research Interface Map

##  What trade-offs and differences exist between performance among `HashMap` and `TreeMap` in Java?

### Introduction

The Map interface is commonly used when you index and cache data, but the implementations might seem like they are nearly identical in use while there are differences that impact performance and memory usage. With the research question: "What trade-offs and differences exist between performance among `HashMap` and `TreeMap` in Java?",  I want to discover what the differences between them are.

### How do `HashMap` and `TreeMap` internally store and manage data?

For `HashMap`, to understand how it stores and manages data it is important to understand the basic structure of a `HashMap`. The structure is according to GeeksForGeeks (2025), a node which contains:

 - Hash: The hash code of the key
 - Key: The key object
 - Value: The associated value
 - Next: Reference to the next node in case of a collision
 
It internally stores data with the `put()` method and then it inserts a key-value pair into the `HashMap`. To make it happen a few internal steps occur, it calculates the hash code of the key, then it calculates the index and finally it creates a node object. GeeksforGeeks (2025).

To manage data with the `get()` method, it retrieves the value based on the key. First it calculates the hash code of the key, then it calculates the index, at the index number it will compare the key, if the key matches it will return the value. GeeksforGeeks (2025).

A `TreeMap` has a different structure based on red-black trees, the node is, according University of Texas Austin (n.d.)  structured as follows:

 - Color: The color of the node for balancing the tree
 - Key: The key object
 - Left: Reference to the left child node
 - Parent: Reference to the parent node
 - Right: Reference to the right child node
 - Value: The associated value

To store data with a `put()` method it traverses the red-black tree and compares the key with the root, compares the new key with the previous node key if it is less then the previous it goes left and if it is greater than it goes right and then it inserts the new node. (Bealdung)

To manage data with the `get()` method, the key starts at the root and compares all the subsequent nodes. If the key is equal,it returns the value, if it is less it goes left, if it is greater it goes right and it continues until a key or null is found. (Bealdung) 

### What are the technical differences between `HashMap` and `TreeMap`?

To understand what differences there are it is important to mention a similarity. Both `HashMap` and `TreeMap` use the `Map` Java interface which represents a collection of key-value pair, CRUD operations can be used in this interface.

`HashMap` uses O(1) constant time complexity, which means that the execution time does not depend on the size of the input data. So no matter how large the dataset is, an operation takes a fixed amount of time. Verma, A. (2023, December 13)

`TreeMap` uses O(log n) means the operation takes a bit longer as the data grows, but the growth is slower because it does so in an efficient manner.  GeeksforGeeks. (2025)

The way `HashMap` and TreeMap order their key-value pairs is also different, `HashMap` has no ordering of keys and just go in the order of when the pair is created. GeeksforGeeks. (2025)

`TreeMap` is always sorted and is based on alphabetical or numerical order. You can also use a comparator to order it in a way that suits your needs. GeeksforGeeks. (2025)

###  How different is the performance of CRUD actions between the map implementations `HashMap` and `TreeMap` within a dataset?

To highlight the difference in performance between `HashMap` and `TreeMap`. I have made tests for all four CRUD actions: Create, Read, Update and Delete. The keys are alphabetical letters and they were given values starting from 1. To test this I have made use of JMH, a code tool for running and building benchmarks in Java. This codesnippet highlights the methods I used to benchmark the performance of CRUD actions in nanoseconds of `HashMap` and `TreeMap`.
```java 
        private HashMap<Integer, String> hashMap;  
        private TreeMap<Integer, String> treeMap;  
      
        @Setup(Level.Iteration)  
        public void setup() {  
            hashMap = new HashMap<>();  
            treeMap = new TreeMap<>();  
            for (int i = 1; i <= 1000; i++) {  
                hashMap.put(i, "A");  
                treeMap.put(i, "A");  
            }  
        }  
      
        @Benchmark  
      public void createHashMap() {  
            HashMap<Integer, String> hm = new HashMap<>();  
            hm.put(1, "A");  
            hm.put(2, "B");  
            hm.put(3, "C");  
        }  
      
        @Benchmark  
      public void createTreeMap() {  
            TreeMap<Integer, String> tm = new TreeMap<>();  
            tm.put(1, "A");  
            tm.put(2, "B");  
            tm.put(3, "C");  
        }  
      
        @Benchmark  
      public String readHashMap() {  
            return hashMap.get(2);  
        }  
      
        @Benchmark  
      public String readTreeMap() {  
            return treeMap.get(2);  
        }  
      
        @Benchmark  
      public void updateHashMap() {  
            hashMap.put(2, "Z");  
        }  
      
        @Benchmark  
      public void updateTreeMap() {  
            treeMap.put(2, "Z");  
        }  
      
        @Benchmark  
      public void deleteHashMap() {  
            hashMap.remove(2);  
        }  
      
        @Benchmark  
      public void deleteTreeMap() {  
            treeMap.remove(2);  
        }  
    }
```
<br>

The results from the tests are:


    Benchmark               Mode  Cnt   Score   Error  Units
    JMHTests.createHashMap  avgt   25  35,904 ± 1,550  ns/op
    JMHTests.createTreeMap  avgt   25  29,433 ± 0,530  ns/op
    JMHTests.deleteHashMap  avgt   25   1,692 ± 0,092  ns/op
    JMHTests.deleteTreeMap  avgt   25  14,316 ± 0,085  ns/op
    JMHTests.readHashMap    avgt   25   2,754 ± 0,145  ns/op
    JMHTests.readTreeMap    avgt   25  14,204 ± 0,534  ns/op
    JMHTests.updateHashMap  avgt   25   6,903 ± 0,606  ns/op
    JMHTests.updateTreeMap  avgt   25  13,481 ± 0,211  ns/op


<br>
Formatted into a graph:

![Graph depicting Performance of HashMap and TreeMap](https://i.imgur.com/OQFi8yu.png)

Most noteworthy and surprising: Create actions took a bit longer for the `HashMap` than the `TreeMap`, that is probably because of the low amount of entries (3), I was using.

The other CRUD actions are as expected, `HashMap` is faster in these cases. 

### Conclusion

To answer the question: What trade-offs and differences exist between performance among `HashMap` and `TreeMap` in Java? 

We have to consider how `HashMap` and `TreeMap` store and manage data, `HashMap` has to calculate the hash code based on the key and the index. `TreeMap` uses a red-black trees structure, so it has to compare if the previous node is loss or greater than the current node.

It is also important to note the technical differences, `HashMap` uses 0(1) constant time complexity which means an operation takes a fixed amount of time. The way key-value pairs get ordered is in order in which they are created. `TreeMap` however uses a 0(log n) time complexity, so an operation will take longer as the dataset continues to grow. You can order key-value pairs in specific ways unlike the `HashMap`.

The performance of CRUD actions between `HashMap` and `TreeMap` show that create actions is a bit faster for the `TreeMap`, but that is probably because of the low amount of entries I used for my test. In the other CRUD actions `HashMap` was faster by a large amount.

If I were to recommend a particulair Map implementation, I would say it depends if you value performance over ordering control. `HashMap` is faster at processing CRUD actions yet, it does not give you any control over how you sort the key-value pairs. `TreeMap` is not as efficient at these CRUD actions yet it gives you complete control over how you want to sort the key-value pairs.


#### References
GeeksforGeeks. (2025, November 13). _Internal Working of HashMap in Java_. GeeksforGeeks. [https://www.geeksforgeeks.org/java/internal-working-of-hashmap-java/]

University of Texas Austin. (n.d.). _Class java.util.TreeMap.Entry_ [Javadoc].  [https://resources.mpi-inf.mpg.de/d5/teaching/ss05/is05/javadoc/java/util/TreeMap.Entry.html]

Baeldung. (n.d.). _Introduction to red‑black trees_. Baeldung. [https://www.baeldung.com/cs/red-black-trees]

Verma, A. (2023, December 13). _Time complexity for all collection object of Java_. JavaSkool. [https://www.javaskool.com/time-complexity-for-all-collection-object-of-java/

GeeksforGeeks. (2025). _What does Big O – O(log N) complexity mean?_ Retrieved from [https://www.geeksforgeeks.org/what-does-big-o-olog-n-complexity-mean/]