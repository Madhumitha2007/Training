package dateandtime;
import java.util.*;
import java.time.*;
import java.time.format.*;
public class FormatDate {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MMM-yyyy");//("dd/MM/yyyy")MM-months in number,MMM-months in words
		System.out.println(date.format(f));
		DateTimeFormatter a = DateTimeFormatter.ofPattern("dd-MM-yyyy");//("dd/MM/yyyy")MM-months in number,MMM-months in words
		System.out.println(date.format(a));
	}
	

}
