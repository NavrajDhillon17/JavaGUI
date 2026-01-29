import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.DayOfWeek;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
public class datetime {

	public static void main(String[] args) {
		LocalDate aa=LocalDate.now();
		LocalTime ba=LocalTime.now();
		System.out.println(aa+" "+ba);
		LocalDate cc=aa.plusDays(7);
		System.out.println(cc);
		LocalTime dd=ba.minusHours(2);
		System.out.println(dd);
		Scanner sc=new Scanner(System.in);
		LocalDate ff=LocalDate.of(2025,4,23);
		DayOfWeek ad=ff.getDayOfWeek();
		System.out.println(ad);
		
		// TODO Auto-generated method stub

	}

}
