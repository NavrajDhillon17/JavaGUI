import java.util.Scanner;
public class whileloop {
	public static void main(String []arg) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int i=2,sum=0;
		int a=0;
		int b=1;
		System.out.println(a);
		System.out.println(b);
		while(i<n) {
			sum=a+b;
			System.out.println(sum);
			a=b;
			b=sum;
			i++;
			
			
		}
	}

}
