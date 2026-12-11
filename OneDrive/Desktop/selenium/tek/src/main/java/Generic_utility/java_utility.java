package Generic_utility;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class java_utility {

	public String getSystemDate() {
		Date dateObj = new Date(0);
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String date = sim.format(dateObj);
		return date;

	}

public String getRequiredDate(int reqdays) {
	SimpleDateFormat simpledate=new SimpleDateFormat("yyyy-MM-dd");
	 
	Calendar calender= Calendar.getInstance();
	calender.add(Calendar.DAY_OF_MONTH, reqdays); 
	String reqdate=simpledate.format(calender.getTime());
	return reqdate;
	
}

	 
}
