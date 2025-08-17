package collectionPractice;

import java.util.HashSet;
import java.util.Iterator;

public class HashSet_Practice {

	public static void main(String[] args) {
		
		HashSet<Integer> hs = new HashSet<Integer>();
		hs.add(1);
		hs.add(2);
		hs.add(3);
		hs.add(4);
		hs.add(5);
		
		System.out.println("set1 : " +hs);
//		
//		hs.remove(10);
//		System.out.println(hs);
//		
//		for(Object e : hs) {
//			System.out.println(e);
//		}
//		
//		Iterator it = hs.iterator();
//		while(it.hasNext()) {
//			System.out.println(it.next());
//		}
			
		HashSet<Integer> hs2 = new HashSet<Integer>();
		hs2.add(1);
		hs2.add(2);
		hs2.add(3);
		System.out.println("set2 : " +hs2);
		
		//Union 
		hs.addAll(hs2);
		System.out.println(hs);
		
		//intersection
		hs.retainAll(hs2);
		System.out.println(hs);
		
		//difference
		hs.removeAll(hs2);
		System.out.println(hs);
		
		
		
	}

}
