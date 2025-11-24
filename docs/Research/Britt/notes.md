
## LinkedList
	Doubly linked list implementation of the List and Deque interface
	Doubly linked list where each element contains references to the next and previous element
	Implemented interfaces: Serializable, Cloneable, Iterable<E>, Collection<E>, Deque<E>, List<E>, Queue<E>
- Considered more flexible in implementation
- Considerd more efficient at insertion and deletion operations
- Made up of Nodes -- contain a data element and references

## ArrayDeque
	Resizeable array  implementation of the Deque interface
	Implemented as a double-ended Queue || Array that doubles in size when filled and the head and tail pointers meet when an element is added --- Circular array, head and tail wrap around.
	Implemented interfaces: Serializable, Cloneable, Iterable, Collection<E>, Deque<E>, Queue<E>
- Considered more efficient to add and remove items at the ends of the array, according to official Oracle documentation
- No capacity restrictions, though initially initialized with a max of 16 items by default.

## Differences
- ArrayDeque cannot include null elements.
- LinkedList consumes more memory overhead upon a large amount of nodes being used
- ArrayDeque is considered faster than LinkedList when used as a queue

## Similarities
- Methods are fail fast
- Part of the Java Collections Framework
- Don't support being accesssed by multiple threads due to lacl of external synchronization
# Sources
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