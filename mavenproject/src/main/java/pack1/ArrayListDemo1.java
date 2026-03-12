package pack1;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>();
		System.out.println("***Add***");
		fruits.add("apple");
		fruits.add("banana");
		System.out.println(fruits);
		fruits.add(1,"pineapple");
		System.out.println(fruits);
		System.out.println();
		System.out.println("***SET***");
		fruits.set(2, "cherry");
		System.out.println(fruits);
		
		System.out.println();
		System.out.println("***For***");
		
		for(int i =0;i<fruits.size();i++) {
			System.out.println(fruits.get(i));
		}
		System.out.println();
		System.out.println("***For Each***");
		for(String j : fruits) {
			System.out.println(j);
		}
		System.out.println();
		System.out.println("***Iterator***");
		Iterator<String>it = fruits.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println();

		System.out.println("***Remove***");
		fruits.remove(2);
		System.out.println(fruits);	
		System.out.println();
		
		System.out.println("***Clear***");
		
		fruits.clear();
		System.out.println(fruits);
		

		
		

	}

	private static void While(boolean hasNext) {
		// TODO Auto-generated method stub
		
	}

}
