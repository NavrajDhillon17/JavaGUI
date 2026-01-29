import java.time.*;
import java.util.Scanner;
import java.time.format.*;
public class leap {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		DateTimeFormatter fo=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate d=LocalDate.parse(a,fo);
		boolean leap=d.isLeapYear();
		System.out.println(leap);
		// TODO Auto-generated method stub

	}

}
