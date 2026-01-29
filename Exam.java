import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.*;

public class Exam {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter Exam Date and time in ISO Format");
String date = sc.nextLine();

LocalDateTime Today = LocalDateTime.now();
LocalDateTime exam = LocalDateTime.parse(date);
Duration time = Duration.between(Today,exam);
System.out.println("Total Time Left is = "+ time.toDays()+" Days or "+time.toHours()+" Hrs or"+time.toSeconds()+"seconds. ");
}
}