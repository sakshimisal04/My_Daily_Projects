package tms.main;

import tms.entity.Development_Task;
import tms.entity.Finance_Task;
import tms.entity.HR_Task;

public class Start {

	public static void main(String[] args) {
		
		Development_Task d1 = new
				Development_Task(1,"pending","48 hours");
		
		d1.displayTask();
		d1.sendNotification();
		d1.execute();
		
		HR_Task h1 = new HR_Task(2, "Ongoing", "24 hours");
		h1.displayTask();
		h1.execute();
		
		Finance_Task f1 = new Finance_Task( 3, "Completed", "36 hours");
        f1.displayTask();
		f1.execute();
	
		Finance_Task f2 = new Finance_Task( 4, "Completed", "10 hours");
        f2.displayTask();
		f2.execute();
		
	}
}
