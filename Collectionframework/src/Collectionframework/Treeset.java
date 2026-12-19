
package Collectionframework;

import java.util.*;
public class Treeset {

    public static void main(String[] args) {
        TreeSet<Integer> marks = new TreeSet<>();
        marks.add(10);
        marks.add(40);
        marks.add(60);
        marks.add(80);
        marks.add(100);
        System.out.println("All Marks: " + marks);
        System.out.println("First: " + marks.first());
        System.out.println("Last: " + marks.last());
        System.out.println("Higher than 60: " + marks.higher(60));
        System.out.println("Lower than 80: " + marks.lower(80));

    }
}
