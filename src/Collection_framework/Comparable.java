package Collection_framework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comparable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Student> students = new ArrayList<>();
		students.add(new Student(20,70,"Rahul"));
		System.out.println(students);
		Collections.sort(students);
	}

}
