package collectionPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class ArrayList_Practice {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(2);
		al.add(3);
		al.add(4);
		al.add(5);
		//al.add("Shinde");
		
		//System.out.println(al);
		al.add(2, 10);
		System.out.println(al);
		
		al.set(1, 24);
		System.out.println(al);
		
//		for(int i = 0; i < al.size(); i++) {
//			System.out.println(al.get(i));
//		}
//		
//		for(Object e : al) {
//			System.out.println(e);
//		}
//		
//		Iterator it = al.iterator();
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
		
		ArrayList<Integer> arr = new ArrayList<Integer>();
		arr.addAll(al);
		
		System.out.println(arr);
		
		Collections.sort(al);
		System.out.println(al);
//		
		Collections.sort(al,Collections.reverseOrder());
		
		System.out.println(al);
		
		Integer num[] = {1, 323, 45, 8};
		
		List<Integer> ls = Arrays.asList(num);
		System.out.println(ls);
		
		
	}
	

}
