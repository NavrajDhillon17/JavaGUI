import java.util.Scanner;
class hell{
	int x;
	int y;
	hell(int a,int b){
		x=a;
		y=b;
		
	}
	int area() {
		return x*y;
	}
}
public class class1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		hell r=new hell(a,b);
		System.out.println(r.area());
		

	}

}
