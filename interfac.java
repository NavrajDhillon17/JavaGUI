import java.util.Scanner;

interface print1{
	void print();
}
interface mm2{
	void scan();
}
class ff2 implements print1,mm2{
	public void print(){
		System.out.println("print");
	}
	public void scan(){
		System.out.println("scan");
	}
	
}
public class interfac {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		ff2 obj=new ff2();
		if(a==1) {
			obj.print();
		}
		else if(a==2) {
			obj.scan();
		}
		else {
			System.out.println("invalid");
		}
	}

}
