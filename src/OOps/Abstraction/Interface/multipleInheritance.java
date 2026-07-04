package OOps.Abstraction.Interface;

public class multipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		mobile m1 = new mobile();
		m1.click();
		m1.playMusic();

	}

}
interface Camera{
	void click();
}
interface music{
	void playMusic();
}
class mobile implements Camera,music{

	public void click() {
		System.out.println("Photo clicked");
	}
	public void playMusic() {
		System.out.println("Playing music");
	}
}