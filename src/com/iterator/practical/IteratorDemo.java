package com.iterator.practical;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class IteratorDemo {

    public static void main(String[] args) {

        // TASK 1: Manual Iteration
        System.out.println("---- Task 1: Manual Iteration ----");

        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");

        // Using Iterator
        System.out.println("Using Iterator:");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Using For-each
        System.out.println("Using For-each:");
        for (String item : list) {
            System.out.println(item);
        }

        // Using ListIterator (Reverse)
        System.out.println("Using ListIterator (Reverse):");
        ListIterator<String> itr = list.listIterator(list.size());
        while (itr.hasPrevious()) {
            System.out.println(itr.previous());
        }

        // TASK 2: Fail-Fast Example
        System.out.println("\n---- Task 2: Fail-Fast ----");
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
                list.add("NewItem"); // causes exception
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException occurred");
        }

        // TASK 3: Fail-Safe Example
        System.out.println("\n---- Task 3: Fail-Safe ----");
        CopyOnWriteArrayList<Integer> numbers = new CopyOnWriteArrayList<>();
        numbers.add(1);
        numbers.add(2);

        for (Integer n : numbers) {
            System.out.println(n);
            numbers.add(3);
        }

        System.out.println("Final List: " + numbers);

        // TASK 4: Real-world Simulation
        System.out.println("\n---- Task 4: Hospital Simulation ----");

        ArrayList<String> doctors = new ArrayList<>();
        doctors.add("Dr. A");
        doctors.add("Dr. B");

        CopyOnWriteArrayList<String> liveDoctors = new CopyOnWriteArrayList<>();
        liveDoctors.add("Dr. X");
        liveDoctors.add("Dr. Y");

        System.out.println("Fail-Fast Doctor List:");
        try {
            for (String d : doctors) {
                System.out.println(d);
                doctors.add("Dr. C");
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Doctor list update failed (Fail-Fast)");
        }

        System.out.println("Fail-Safe Live Doctor Updates:");
        for (String d : liveDoctors) {
            System.out.println(d);
            liveDoctors.add("Dr. Z");
        }
    }
}
