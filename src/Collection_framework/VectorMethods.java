package Collection_framework;

import java.util.Vector;

public class VectorMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Integer> v1 = new Vector<>();
		v1.add(100);
		v1.add(3);
		v1.add(5);
		v1.add(7);
		v1.add(9);
		System.out.println(v1);
		v1.set(0, 1);
		System.out.println(v1);
		System.out.println(v1.size());
		System.out.println(v1.contains(9));
		v1.clear();
		System.out.println(v1.size());
		System.out.println(v1);
	}

}