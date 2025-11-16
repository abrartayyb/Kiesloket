package com.example.electionsbackend.research;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayListVsLinkedList {

    public static void main(String[] args) {
        // the amount of elements
        int size = 100000;

        // arraylist
        List<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            arrayList.add(i);
        }

        // Insert first
        long arrayFirstStart = System.nanoTime();
        arrayList.add(0, 999);
        long arrayFirstEnd = System.nanoTime();
        System.out.println("ArrayList insert first: " + (arrayFirstEnd - arrayFirstStart) + "ns");

        long arrayTimeFirst = arrayFirstEnd - arrayFirstStart;

        // Insert middle
        long arrayMidStart = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.add(arrayList.size() / 2, i);
        }
        long arrayMidEnd = System.nanoTime();
        System.out.println("ArrayList insert middle: " + (arrayMidEnd - arrayMidStart) + "ns");

        long  arrayTimeMiddle = arrayMidEnd - arrayMidStart;

        // Insert end
        long arrayLastStart = System.nanoTime();
        arrayList.add(999);
        long arrayLastEnd = System.nanoTime();
        System.out.println("ArrayList insert last: " + (arrayLastEnd - arrayLastStart) + "ns");

        long  arrayTimeLast = arrayLastEnd - arrayLastStart;

        // linkedlist
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            linkedList.add(i);
        }

        // Insert first
        long linkedFirstStart = System.nanoTime();
        linkedList.add(0, 999);
        long linkedFirstEnd = System.nanoTime();
        System.out.println("LinkedList insert first: " + (linkedFirstEnd - linkedFirstStart) + "ns");

        long linkedTimeStart = linkedFirstEnd - linkedFirstStart;

        // Insert middle
        long linkedMidStart = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.add(linkedList.size() / 2, i);
        }
        long linkedMidEnd = System.nanoTime();
        System.out.println("LinkedList insert middle: " + (linkedMidEnd - linkedMidStart) + "ns");

        long linkedTimeMiddle = linkedMidEnd - linkedMidStart;

        // Insert Last
        long linkedLastStart = System.nanoTime();
        linkedList.add(999);
        long linkedLastEnd = System.nanoTime();
        System.out.println("LinkedList insert last: " + (linkedLastEnd - linkedLastStart) + "ns");

        long  linkedTimeLast = linkedLastEnd - linkedLastStart;

        // Difference in Insert operations for ArrayList and LinkedList
        System.out.println("Difference first insert (ArrayList - LinkedList): " +
                ((arrayFirstEnd - arrayFirstStart) - (linkedFirstEnd - linkedFirstStart)) + "ns");

        long differenceFirst = arrayTimeFirst - linkedTimeStart;
        long differenceMiddle = arrayTimeMiddle - linkedTimeMiddle;
        long differenceLast = arrayTimeLast - linkedTimeLast;

        System.out.println("The difference in the insert operation at the first element (ArrayList-LinkedList) : "+differenceFirst +"ns");
        System.out.println("The difference in the insert operation at the middle element (ArrayList-LinkedList) : "+differenceMiddle +"ns");
        System.out.println("The difference in the insert operation at the last element (ArrayList-LinkedList) : "+differenceLast +"ns");






        //arrayList
        int linkedMiddle = linkedList.size() / 2;
        int arrayMiddle = arrayList.size() / 2;

        long arrayGetStart = System.nanoTime();
        int a = arrayList.get(arrayMiddle);
        long arrayGetEnd = System.nanoTime();
        System.out.println("array get middle: " + (arrayGetEnd - arrayGetStart) + "ns");


        long linkedGetStart = System.nanoTime();
        int b = linkedList.get(linkedMiddle);
        long linkedGetEnd = System.nanoTime();

        System.out.println("LinkedList get middle: " + (linkedGetEnd - linkedGetStart) + "ns");

        // dummy usage to avoid JVM skip
        if (a == -1 || b==-1) System.out.println("lists are empty");

    }


}

