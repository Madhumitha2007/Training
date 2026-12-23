package dateandtime;
import java.util.*;
import java.time.*;
import java.time.format.*;
public class FormatTime {
	public static void main(String[] args) {
		LocalTime time = LocalTime.now();
		DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm:ss");//("dd/MM/yyyy")MM-months in number,MMM-months in words
		System.out.println(time.format(f));
		
	}
	

}
