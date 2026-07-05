package tms.entity;

public class HR_Task extends Task{
	
		public HR_Task(int taskId,String status, String deadline){
			super(taskId,status,deadline);
		}	
		
		@Override
		public void execute() {
			
			System.out.println("HR are working on the task");
			System.out.println("............................");
			
		}
		
	}

