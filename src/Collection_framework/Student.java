package Collection_framework;

public class Student implements Comparable<Student>{
	public String name;
	public int age;
	public int weight;
	public String toString() {
		
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setWeight(int weight) {
		this.weight = weight;
} 
	public int getAge() {
		return age;
	}
	public int getWeight() {
		return weight;
	}
	public String getName() {
		return name;
	}
	public Student(int age, int weight, String name) {
		this.name = name;
		this.age = age;
		this.weight = weight;
	}
	public int CompareTo(Student that) {
		if(this.age == that.age) {
			return this.CompareTo(that.name);
		}
		return that.age-this.age;
}
}
