import java.util.Scanner;
interface Add{
	int add(int a,int b);
}
public class lamda2 {

	public static void main(String[] args) {
		Add d=(a,b)->a+b;
		System.out.println(d.add(4, 6));
		

	}

}
