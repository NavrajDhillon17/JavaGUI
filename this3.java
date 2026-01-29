import java.util.Scanner;
public class this3 {
	String a;
	this3 get(String a) {
		this.a=a;
		return this;
	}
	void display() {
		System.out.println(a);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String a=sc.nextLine();
		this3 name=new this3();
		name.get(a).display();

	}

}