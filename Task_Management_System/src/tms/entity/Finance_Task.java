package tms.entity;

public class Finance_Task  extends Task {
	
	static int totalAmount = 100000;
	
	public Finance_Task(int taskId,String status,String deadline) {
		super(taskId,status,deadline);
		
		
	}
	 @Override
	    public void execute() {
		 totalAmount = totalAmount -(totalAmount*10/100);
		 
		    System.out.println("Total Amount left: " + totalAmount);
	        System.out.println("Finance team is Working on the Task");
	        System.out.println(".......................................");
	    }

}