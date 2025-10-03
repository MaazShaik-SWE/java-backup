package features;

import java.time.LocalDate;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.ZoneId;
import java.util.Date;
import java.util.Set;

public class DateTimeApiTest {
	
	public static void main(String[] args) {
		
		Date date=new Date();
		
		System.out.println(date);
		//dd-mm-yy
		
		LocalDate id=LocalDate.now();
		System.out.println(id);
		
		LocalTime lt=LocalTime.now();
		System.out.println(lt);
		
		LocalDateTime ldt=LocalDateTime.now();
		System.out.println(ldt);
		
		LocalDate leap=LocalDate.of(2023,Month.FEBRUARY, 28);
		System.out.println(leap);
		
		Set<String> set=ZoneId.getAvailableZoneIds();
		for(String val:set) {
			System.out.println(val);
			
		}
		LocalDateTime idtZoneId=LocalDateTime.now(ZoneId.of("Australia/Lindeman"));
		System.out.println(idtZoneId);
	
	}

}
