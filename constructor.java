import java.util.Scanner;
class emp{
	String x;
	int y;
	emp(int a,String n){
		x=n;
		y=a;
	}
	void dis() {
		System.out.println(x+"=>"+y);
	}
}
public class constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String n=sc.nextLine();
		int a=sc.nextInt();
		emp e=new emp(a,n);
		e.dis();

	}

}
