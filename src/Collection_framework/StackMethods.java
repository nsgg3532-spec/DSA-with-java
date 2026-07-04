package Collection_framework;

import java.util.List;
import java.util.Stack;

public class StackMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> stack1 = new Stack<>();
		stack1.add(10);
		stack1.add(20);
		stack1.add(5);
		stack1.add(15);
		System.out.println(stack1);
		System.out.println(stack1.set(0, 1));
		System.out.println(stack1);
		
		// stack specific methods
		System.out.println(" Here start stack 2");
		Stack<Integer> stack2 = new Stack<>();
		stack2.add(1);
		stack2.add(2);
		stack2.add(5);
		stack2.add(3);
		System.out.println(stack2);
		stack2.push(10);
		System.out.println(stack2);
		stack2.pop();
		System.out.println(stack2);
		System.out.println(stack2.peek()); //return top  element of stack
		System.out.println(stack2.search(5)); // return the position of element 
		System.out.println(stack2.empty());

	}

}
