import java.util.Scanner;
import java.time.format.*;
import java.time.*;
public class cc {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String dd=sc.nextLine();
		DateTimeFormatter inf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		DateTimeFormatter outf=DateTimeFormatter.ofPattern("EEEE,MMMM dd,yyyy");
		LocalDate date=LocalDate.parse(dd,inf);
		String d=date.format(outf);
		System.out.println(d);
		
	}
}