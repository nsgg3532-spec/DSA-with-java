package Collection_framework;

import java.util.LinkedList;

public class Method_in_Linkedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(7);
		ll.add(3);
		ll.add(6);
		ll.add(1);
		System.out.println(ll);
		//add first
		ll.addFirst(0);
		System.out.println("After add at first "+ll);
		//add last
		ll.addLast(5);
		System.out.println("After add at last "+ll);
		// get first & get last
		System.out.println("Fist value is "+ll.getFirst());
		System.out.println("Last value is "+ll.getLast());
		// remove first and last
		System.out.println("Removed Fist value is "+ll.removeFirst());
		System.out.println("Remove Last value is "+ll.removeLast());
		System.out.println(ll);
		// peak & poll & offer
		System.out.println("Peek Value "+ll.peek());
		System.out.println(ll);
		System.out.println("Poll Value "+ll.poll());
		System.out.println(ll);
		System.out.println("Offer Value "+ll.offer(3));
	}

}
