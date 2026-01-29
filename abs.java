import java.util.Scanner;
abstract class mm{
	abstract void start();
}
class ff extends mm{
	void start() { 
		System.out.println("push button");
	}
}
class ff2 extends mm{
	void start() {
		System.out.println("kick start");
	}
}
public class abs {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		mm ss;
		if(a==1) {
			ss=new ff();
		}
		else if(a==2) {
			ss=new ff2();
		}
		else {
			System.out.println("invalid");
			sc.close();
			return;
		}
		ss.start();
	}

}
