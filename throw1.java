import java.util.Scanner;
class check{
	void el(int a)throws Exception{
		if(a<18) {
			throw new Exception("no");
		}
	}
}
public class throw1 {

	public static void main(String[] args)throws Exception{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		check cc=new check();
		cc.el(a);
		// TODO Auto-generated method stub

	}

}
