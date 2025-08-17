package collectionPractice;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedList_Practice {

	public static void main(String[] args) {
		
		List<Integer> ls = new LinkedList<Integer>();
		ls.add(1);
		ls.add(17);
		ls.add(10);
		ls.add(30);
		System.out.println(ls);
		
		ls.remove(2);
		System.out.println(ls);
		ls.add(null);
		System.out.println(ls.size());
		
		ls.add(2,100);
		System.out.println(ls);
		
		System.out.println(ls.get(2));
		
		System.out.println(ls.contains(3));
		
		LinkedList<Integer> ls2 = new LinkedList<Integer>();
		ls2.add(4);
		ls2.add(9);
		ls2.add(17);
		
		ls2.addAll(ls);
		System.out.println(ls2);
		
		System.out.println(ls2.containsAll(ls));
		
		ls2.remove(7);
		Collections.sort(ls2);
		System.out.println(ls2);
		
		ls2.addFirst(2);
		System.out.println(ls2);
		
		System.out.println(ls2.getLast());
		
		
		
		
	}

}
