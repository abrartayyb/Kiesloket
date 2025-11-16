## Introduction

This research report was written to understand the performance differences between the Java ArrayList and LinkedList classes, since each performs better for different types of operations. To understand more about these two lists, the following main question is posed: what are the performance differences between java ArrayList and LinkedList.

To answer this question, three sub-questions were developed:  
**1.1:** What affects the efficiency of the two lists?  
**1.2:** When is it better to use a LinkedList or an ArrayList?  
**1.3:** Which list is more efficient for different types of operations?

This study used both literature research and data analysis. Theoretical sources were collected to explain how ArrayList and LinkedList work internally, while simple code tests were written to measure and compare their performance. This research is divided into two parts, a written report and a test dataset that shows the result of the code tests.

---

## Data storage in Java

In Java we can store data in many ways, but two of the most common list types are ArrayList and LinkedList. Both belong to the java collections framework and allow us to store and manage groups of elements easily.

ArrayList in Java is a resizable array (an array is a data structure that stores a collection of similar data elements at contiguous memory locations) from the `java.util` package (java.util Package is a java standard Library, it provides a wide range of utility classes and interfaces) that can grow or shrink automatically as elements are added or removed, unlike a regular array with a fixed size. (Class ArrayList<E>, 2025)

So instead of having an array, LinkedList on the other hand has a group of elements called nodes. Each element is called a node and each node in the list has a reference to the next node. There are two types of linked lists: singly and doubly LinkedList. In a singly LinkedList, there is only a reference from one node to the next, starting from the head of the list. This means you can only move in one direction through the elements.

In this research, only the doubly LinkedList will be discussed because this is the structure that the Java LinkedList class uses. In a doubly LinkedList, each node has a reference to both the next and previous element in the list, which makes it possible to move forward and backward through the list. The list starts with a reference to the first element (the head) and ends with reference to the last element (the tail). (Class LinkedList<E>, 2025)

Even though ArrayList and LinkedList look similar when you use them in code, they work differently behind scenes.

---

## 1.1

This part describes which factors affect the efficiency of ArrayList and LinkedList. Visuals examples are used to show how both lists work internally and how their structure influences performance.

ArrayList uses a resizable array to store elements. While LinkedList stores data in a doubly LinkedList. Both can store any type of object.  
ArrayList is slower when inserting elements at the beginning or in the middle, because it must shift part of the underlying array to make space. This shifting takes O(n) time.

![alt text](image.png)
(Somers, 2021)

LinkedList is fast at the beginning of the list O(1), because it only updates a few node references. However, inserting in the middle is also slow O(n) in practice, because Java must first walk through the list to reach the correct position. Accessing elements in an ArrayList is faster O(1), while LinkedList must move node by node to reach an index O(n).

Theoretically, inserting at the end of both lists is O(1), but Oracle shows in this article that in practice ArrayList often performs better due to memory locality, while LinkedList suffers from pointer chasing and cache misses.  
(Pointer chasing is that the computer has to jump from one node to another. The CPU has a small memory, if the data is not in the cache, then it has to get it from the slow RAM memory.) (Ellison, 2025)

![alt text](image-1.png)

(Ellison, 2025)

![alt text](image-2.png)

(Ellison, 2025)


---

## 1.2

This part describes when and which list to use, depending on the program.

ArrayList works better when the program needs fast access to elements, because it can reach any index by constant time. LinkedList works well when the program adds or removes elements at the beginning or the end of the list, since these operations take constant time without shifting elements. However, LinkedList uses more memory because each node stores extra reference to the next and previous element.

![alt text](image-3.png) ![alt text](image-4.png)  
![alt text](image-5.png)

The insert test with 10000 elements showed that ArrayList was faster when inserting at the beginning, middle and end. This supports the following findings of Oracle: although LinkedList has theoretical O(1) performance for inserting at the beginning, it becomes slower in practice because the nodes are stored separately in memory, causing pointer chasing and CPU cache misses. ArrayList, on the other hand, stores data in contiguous memory, which improves cache locality and reduces access time. As a result, ArrayList frequently outperforms LinkedList, even in operations where Big-O notation suggests LinkedList should be faster.

![alt text](image-6.png)

---

## 1.3

This part describes how each list performs during different types of operations.  
Efficiency depends on what kind of operation your program does. However, ArrayList outperforms LinkedList in most operations, including inserting in the middle, due to better memory locality and fewer cache misses. Therefore, the most efficient list depends on whether the program requires fast random access or frequent updates at the beginning or end of the list. (Ellison, 2025)

![alt text](image-7.png)

When repeating the test with 100000 elements, the results confirmed Oracle. LinkedList was faster when inserting at the beginning and at the end of the list, matching its O(1) theoretical performance. However, inserting in the middle shows a slowdown, while ArrayList completed the same operation in about 1,69 sec. Like said earlier, this is caused by pointer chasing and cache misses in LinkedList. As list size increases, ArrayList becomes more efficient for more operations.

---

## Conclusion

ArrayList and LinkedList perform differently because of how they store data internally. ArrayList stores data in continuous memory, this makes random access and most operations faster due to better memory locality. LinkedList uses separate nodes, causing pointer chasing and cache misses, which slows many operations in practice. ArrayList outperforms LinkedList in most situations, except for adding or removing elements at the beginning and end. Therefore, ArrayList is generally the best choice, unless a program requires frequent updates at the list’s edges.

---

## Bibliography
Class ArrayList<E>. (2025). Opgehaald van Oracle-Java™ Platform, Standard Edition 8: https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html
Class LinkedList<E>. (2025). Opgehaald van Oracle: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html
Ellison, L. (2025, March 3). Choosing the Right Implementation Between ArrayList and LinkedList. Opgehaald van Oracle: https://dev.java/learn/api/collections-framework/arraylist-vs-linkedlist/
Somers, J. (2021, 09 13). Algorithms and Data Structures. Opgehaald van Dlo: https://dlo.mijnhva.nl/d2l/le/lessons/691624/topics/2705414



