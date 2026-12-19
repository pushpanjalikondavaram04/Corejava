package Collectionframework;

import java.util.LinkedList;
public class Linkedlist {
	 public static void main(String[] args) {
	        LinkedList<String> play = new LinkedList<>();
	        play.add("Song1");
	        play.add("Song2");
	        System.out.println(play);
	        play.addFirst("First Song");
	        play.addLast("Last Song");
	        System.out.println(play);
	        System.out.println("First: " + play.getFirst());
	        System.out.println("Last: " + play.getLast());
	        play.removeFirst();
	        play.removeLast();
	        System.out.println(play);
	    }
}
