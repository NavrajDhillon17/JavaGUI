import java.util.Scanner;
interface grade{
	String gr(int score);
}
public class lamda {

	public static void main(String[] args) {
		grade g= score -> score >=50 ? "Pass":"fail";
		
		System.out.println(g.gr(66));
	

	}

}
