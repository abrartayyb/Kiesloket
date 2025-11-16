# Introduction

This research report was written to understand the performance differences between the Java **ArrayList** and **LinkedList** classes, since each performs better for different types of operations. The main research question is:

**What are the performance differences between Java ArrayList and LinkedList?**

To answer this question, three sub-questions were developed:

- **1.1:** What affects the efficiency of the two lists?  
- **1.2:** When is it better to use a LinkedList or an ArrayList?  
- **1.3:** Which list is more efficient for different types of operations?

This study used both literature research and data analysis. Theoretical sources were collected to explain how ArrayList and LinkedList work internally, while code tests were written to measure and compare their performance.  
This research consists of two parts: a written report and a test dataset showing the results of the code experiments.

---

# Data storage in Java

In Java we can store data in many ways, but two of the most common list types are **ArrayList** and **LinkedList**. Both belong to the *Java Collections Framework* and allow us to store and manage groups of elements easily.

An **ArrayList** in Java is a *resizable array* from the `java.util` package.  
It stores data in **contiguous memory** and can grow or shrink automatically as elements are added or removed.  
(Source: *Class ArrayList<E>, 2025*)

A **LinkedList**, on the other hand, stores elements in **nodes**.  
Each node contains:

- a value  
- a reference to the next node  
- a reference to the previous node (because Java uses a doubly linked list)

The list starts at the **head** and ends at the **tail**.  
(Source: *Class LinkedList<E>, 2025*)

Even though ArrayList and LinkedList look similar in code, they work very differently behind the scenes.

---





## 1.1
This part describes which factors affect the efficiency of ArrayList and LinkedList. Visuals examples are used to show how both lists work internally and how their structure influences performance.
 ArrayList uses a resizable array to store elements. While LinkedList stores data in a doubly LinkedList. Both can store any type of object. 
ArrayList is slower when inserting elements at the beginning or in the middle, because it must shift part of the underlying array to make space. This shifting takes O(n) time.

![alt text](image.png)
 
LinkedList is fast at the beginning of the list O(1), because it only updates a few node references. However, inserting in the middle is also slow O(n) in practice, because Java must first walk through the list to reach the correct position. Accessing elements in an ArrayList is faster O(1), while LinkedList must move node by node to reach an index O(n).


Theoretically, inserting at the end of both lists is O(1), but Oracle shows in this article that in practice ArrayList often performs better due to memory locality, while LinkedList suffers from pointer chasing and cache misses.
(Pointer chasing is that the computer has to jump from one node to another. The CPU has a small memory, if the data is not in the cache, then it has to get it from the slow RAM memory.) (Ellison, 2025)

![alt text](image-1.png)
 
(Ellison, 2025)



![alt text](image-2.png)
 
(Ellison, 2025)


(Ellison, 2025)
## 1.2
This part describes when and which list to use, depending on the program. 
ArrayList works better when the program needs fast access to elements, because it can reach any index by constant time. LinkedList works well when the program adds or removes elements at the beginning or the end of the list, since these operations take constant time without shifting elements. However, LinkedList uses more memory because each node stores extra reference to the next and previous element. 
    
 ![alt text](image-3.png)  ![alt text](image-4.png)
 ![alt text](image-5.png)
The insert test with 10000 elements showed that ArrayList was faster when inserting at the beginning, middle and end. This supports the following findings of Oracle: although LinkedList has theoretical O(1) performance for inserting at the beginning, it becomes slower in practice because the nodes are stored separately in memory, causing pointer chasing and CPU cache misses. ArrayList, on the other hand, stores data in contiguous memory, which improves cache locality and reduces access time. As a result, ArrayList frequently outperforms LinkedList, even in operations where Big-O notation suggests LinkedList should be faster.

 ![alt text](image-6.png)








## 1.3
This part describes how each list performs during different types of operations.
Efficiency depends on what kind of operation your program does. However, ArrayList outperforms LinkedList in most operations, including inserting in the middle, due to better memory locality and fewer cache misses. Therefore, the most efficient list depends on whether the program requires fast random access or frequent updates at the beginning or end of the list. (Ellison, 2025)
![alt text](image-7.png)
 

When repeating the test with 100000 elements, the results confirmed Oracle. LinkedList was faster when inserting at the beginning and at the end of the list, matching its O(1) theoretical performance. However, inserting in the middle shows a slowdown, while ArrayList completed the same operation in about 1,69 sec. Like said earlier, this is caused by pointer chasing and cache misses in LinkedList. As list size increases, ArrayList becomes more efficient for more operations.



In conclusion, ArrayList and LinkedList perform differently because of how they store data internally. ArrayList stores data in continuous memory, this makes random access and most operations faster due to better memory locality. LinkedList uses separate nodes, causing pointer chasing and cache misses, which slows many operations in practice. ArrayList outperforms LinkedList in most situations, Except for adding or removing elements at the beginning and end. Therefore, ArrayList is generally the best choice, unless a program requires frequent updates at the list’s edges.







	
