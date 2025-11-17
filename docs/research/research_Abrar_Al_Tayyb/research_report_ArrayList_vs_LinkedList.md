## Introduction

This research report was written to understand the performance differences between the Java ArrayList and LinkedList classes, 
as each performs better for different types of operations. 
To understand more about these two lists, the following main question is posed: what are the performance differences between java ArrayList and LinkedList?

Three sub-questions were developed to answer this question: 

- **1.1:** Which factors influence the efficiency of the two list? 
- **1.2:** When is it better to use a LinkedList or an ArrayList?  
- **1.3:** Which of the lists is more efficient for a particular type of operations?

This study used both literature research and data analysis. 
Theoretical sources were collected to explain how ArrayList and LinkedList work internally, while simple code tests were written to measure and compare their performance. 
This research is divided into two parts, a written report and a test dataset that shows the result of the code tests.

---

## Data storage in Java

In Java data can be stored in many ways, but two of the most common list types are ArrayList and LinkedList. They both belong to the java collections framework and allow us to store and manage groups of elements easily.

ArrayList in Java is a resizable array (an array is a data structure storing a collection of similar data elements at contiguous memory locations) from the `java.util` package (java.util Package is a java standard Library that provides a large number of utility classes and interfaces) that can grow or shrink automatically as elements are added or removed,
unlike a regular array with a fixed size. (Ellison, Class ArrayList<E>, 2025)

So instead of having an array,
LinkedList on the other hand has a group of elements called nodes.
Each element is called a node and each node in the list has a reference to the next node.
There are two types of linked lists: singly and doubly LinkedList.
In a singly LinkedList, there is only a reference from one node to the next, starting from the head of the list.
This means you can only move in one direction through the elements.

In this research, only the doubly LinkedList will be discussed because this is the structure that the Java LinkedList class uses.
In a doubly LinkedList, each node has a reference to both the next and previous element in the list, which makes it possible to move forward and backward through the list.
The list starts with a reference to the first element (the head) and ends with reference to the last element (the tail). (Ellison, Class LinkedList<E>, 2025)

Even though ArrayList and LinkedList look similar when you use them in code,
they work differently behind the scenes.

---

## 1.1

This section explains which factors influence the efficiency of ArrayList and LinkedList. Visuals examples are used to show how both lists work internally and how their structure influences performance.

ArrayList uses a resizable array to store elements. While in LinkedList data is stored in a doubly LinkedList. Both of them can store any type of object.  
ArrayList is slower at inserting elements at the beginning or in the middle, since it must shift part of the underlying array to make space. This shifting requires O(n) time.

![alt text](image.png)
(Somers, 2021)

For LinkedList, an insertion at the front of the list is O(1), because it will have to change only the node references. In practice, however, inserting into the middle is equally slow O(n), since Java has to first walk through the list to reach the proper position. Accessing ArrayList elements is done in O(1), while LinkedList has to move node by node to reach an index O(n).

In theory, adding to the end of both lists is O(1), but as Oracle points out in this article, in practice ArrayList often performs faster because of memory locality, while LinkedList suffers from pointer chasing and cache misses.  
(Pointer chasing is that the computer has to jump from one node to another. The CPU has a small memory, if the data is not in the cache, then it has to get it from the slow RAM memory.) (Ellison, 2025)

![alt text](image-1.png)
O(1) takes the same time no matter the size.
O(n) execution time increases linearly with the input size.git push

(Ellison, 2025)

![alt text](image-2.png)

(Ellison, 2025)


---

## 1.2

This section provides an overview of when to use which list to use, based on the program.

ArrayList works better when the program needs fast access to elements, 
because it can reach any index by constant time. 
LinkedList works well when the program adds or removes elements at the beginning or the end of the list, 
since these operations take constant time without shifting elements. 
However, LinkedList uses more memory because each node stores extra reference to the next and previous element.

![alt text](image-3.png) ![alt text](image-4.png)  
![alt text](image-5.png)

The insert test with 10000 elements demonstrated that ArrayList outperformed when inserting at the beginning, middle and end. This is in line with the following findings of Oracle: while LinkedList has theoretical O(1) for insert at the head, it becomes slower in practice as its nodes are stored in different parts of memory. This results in pointer chasing and CPU cache misses. ArrayList, on the other hand, holds all data in contiguous memory, which improves cache locality and reduces access time. Because of this fact, ArrayList often outperforms LinkedList, even when Big-O notation suggests LinkedList should be faster.

![alt text](image-6.png)

---

## 1.3

This section describes the performance of each list for different types of operations.  
Efficiency depends on what kind of operation your program does, but mostly due to better memory locality and less cache misses, ArrayList outperforms LinkedList in most operations, including insertions in the middle, due to better memory locality and fewer cache misses. In general, the most efficient list wil depend on whether the program requires fast random access or updates at the beginning or end of the list frequently. (Ellison, 2025)

![alt text](image-7.png)

Moreover, when performing the same test with 100000 elements, it really confirmed that Oracle was right: LinkedList was faster when inserting at the beginning and at the end of the list, matching its O(1) theoretical performance. However, inserting in the middle shows a slowdown, while ArrayList finished the same operation in about 1,69 sec. As said earlier, this is caused by pointer chasing and cache misses in LinkedList. With increasing list size, ArrayList becomes more efficient for more operations.

---

## Conclusion

In the end, ArrayList and LinkedList behave differently because they internally store data differently. ArrayList stores elements in continuous memory; this gives both random access and most operations better performance due to better memory locality. LinkedList uses separate nodes, causing pointer chasing and cache misses, resulting in worse performance in real world programs for most operations. ArrayList performs faster than LinkedList in most scenarios, an exception will be adding or removing at the start or end of a list. for adding or removing elements at the beginning and end this is confirmed in theory. Therefore, ArrayList is generally the best choice, unless a program requires frequent updates at the list’s edges.

---

## References
Class ArrayList<E>. (2025). Got from Oracle-Java™ Platform, Standard Edition 8: https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html
Class LinkedList<E>. (2025). Got from Oracle: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedList.html
Ellison, L. (2025, March 3). Choosing the Right Implementation Between ArrayList and LinkedList. Got from Oracle: https://dev.java/learn/api/collections-framework/arraylist-vs-linkedlist/
Somers, J. (2021, 09 13). Algorithms and Data Structures. Got from Dlo: https://dlo.mijnhva.nl/d2l/le/lessons/691624/topics/2705414



