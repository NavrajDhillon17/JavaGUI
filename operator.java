
import java.util.Scanner;
public class operator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a>=90) {
			System.out.println("a");
		}
		if(a<90 && a>=75) {
			System.out.println("b");
		}
		if(a<75 && a>=50) {
			System.out.println("c");
		}
		if(a>0 && a%5==0) {
			System.out.println("divisible");
		}
		else {
			System.out.println("fail");
		}
		sc.close();
	}

}
