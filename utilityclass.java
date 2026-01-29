import java.util.Scanner;
class ut{
	static int fact(int n) {
		int f=1;
		if(n==0 || n==1) {
			return 1;
		}
		for(int i=n;i>0;i--) {
			f *=i;
		}
		return f;
	}
}
public class utilityclass {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		ut u=new ut();
		System.out.println(u.fact(n));
		

	}

}
