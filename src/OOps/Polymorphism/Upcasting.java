package OOps.Polymorphism;

public class Upcasting {
	    public static void main(String[] args) {
	        shape c ;
	        c = new circle();
	        c = new Trangle();
	        c.draw();
	       
	    }
	}
	class shape{
	    void draw(){
	        System.out.println("Drawing shape....");
	    }
	}
	class circle extends shape{
	    void draw(){
	        // super.draw();
	    System.out.println("Circle Drawing");
	    }
	}
	class Trangle extends shape{
	    void draw(){
	        super.draw();
	    System.out.println("triangle Drawing");
	    }
	}