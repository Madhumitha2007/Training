package dateandtime;
import java.time.*;
public class CurrentTime {
	public static void main(String[] args) {
		LocalTime time = LocalTime.now();
		System.out.println(time);
	}

}
