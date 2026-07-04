package OOps;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		printer p1 = new printer();
        p1.print("Rahul");
        p1.print(96);
        p1.print(222.22);
        
    }
}
class printer{
    void print(String text){
        System.out.println(text);
    }
    void print(int number){
        System.out.println(number);
    }
    void print(double number){
        System.out.println(number);
    }
}
