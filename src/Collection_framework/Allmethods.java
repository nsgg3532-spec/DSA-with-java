package Collection_framework;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Allmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		// add
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		System.out.println(list);
		// size
		System.out.println(list.size());
		// remove
		System.out.println("Remove element "+list.remove(0));
		System.out.println("After Remove Element "+list);
		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(1);
		// addAll
		list.addAll(list1);
		System.out.println("New List1 "+list1);
		System.out.println("After addAll element "+list);
		//clear
		list1.clear();
		System.out.println("After clear New List1 "+list1);
		//get
		System.out.println("Get the idx 0 value is "+list.get(0));
		System.out.println(list);
		//set
		System.out.println("Set the value "+list.set(0, 10));
		System.out.println(list);
		//Contains
		System.out.println("Contains  "+list.contains(22));
		System.out.println(list);
		// Arraylist specific method
		//sort
		Collections.sort(list);
		System.out.println("After sort the list "+list);
		list.ensureCapacity(50);
		System.out.println(list);
		System.out.println("list is empty "+list.isEmpty());
		System.out.println("The value 10 is in list if yes print 1 otherwise -1 "+list.indexOf(10));
		//iterator
		//toArray
		//clone

	}

}
