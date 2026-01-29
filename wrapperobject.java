import java.util.Scanner;
public class wrapperobject {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter data");
		int a=sc.nextInt();
		Integer wrapobj=a;
		System.out.println("original "+a);
		System.out.println("wrapper "+wrapobj);
		sc.close();

	}

}
