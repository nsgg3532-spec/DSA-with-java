package Collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.*;

public class Queue {

	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Deque<Integer> q1 = new ArrayDeque<>();
//		q1.add(5);
//		q1.add(10);
//		q1.add(15);
//		q1.add(20);
//		System.out.println(q1);
//		q1.offer(25);
//		q1.offer(30);
//		System.out.println("Offer(add and return)  "+q1.offer(35));
//		System.out.println(q1);
//		System.out.println("Peek "+q1.peek());
//		System.out.println(q1);
//		System.out.println("Remove "+q1.remove());
//		System.out.println(q1);
//		System.out.println("Poll "+q1.poll());
//		System.out.println(q1);
//		q1.push(100);
//		System.out.println(q1);
//		q1.pop();
//		System.out.println(q1);
//		q1.addFirst(12);
//		System.out.println(q1);
//		q1.addLast(13);
//		System.out.println(q1);
//		q1.removeFirst();
//		q1.removeLast();
//		System.out.println(q1);
//		System.out.println(q1.getFirst());
//		System.out.println(q1.getLast());
//		System.out.println(q1);
		// Mean Heap
//		Queue <Integer> q2 = new PriorityQueue<>();
//		java.util.Queue<Integer> q2 = new java.util.PriorityQueue<>();
//		q2.offer(111);
//		q2.offer(22);
//		q2.offer(22);
//		q2.offer(33);
//		q2.offer(44);
//		System.out.println(q2);
//		System.out.println(q2.poll());
//		System.out.println(q2);
//		System.out.println(q2.poll());
//		System.out.println(q2);
//		System.out.println(q2.peek()); // return high priority value means small value
		// Max Heap
		System.out.println("Max Heap");
		PriorityQueue<Integer> q2 =
			    new PriorityQueue<>(Collections.reverseOrder());
		
		q2.offer(22);
		q2.offer(22);
		q2.offer(33);
		q2.offer(44);
		System.out.println(q2);
		System.out.println(q2.poll()); //remove return
		System.out.println(q2);
		System.out.println(q2.poll());
		System.out.println(q2);
		System.out.println(q2.peek()); // return high priority value means high value
		
//		ArrayDeque<Integer> aq = new ArrayDeque<>();
//		aq.push(5);
//		aq.push(10);
//		aq.offer(30);
//		aq.push(20);
//		System.out.println(aq);
	}

}
