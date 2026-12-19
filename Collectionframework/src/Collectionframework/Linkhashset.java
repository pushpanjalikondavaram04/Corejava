package Collectionframework;

import java.util.LinkedHashSet;
public class Linkhashset {
    public static void main(String[] args) {
        LinkedHashSet<String> students = new LinkedHashSet<>();
        students.add("Pushpa");
        students.add("Sofiya");
        students.add("Siri");
        students.add("Thanu");
        for (String name : students) {
            System.out.println(name);
        }
    }
}