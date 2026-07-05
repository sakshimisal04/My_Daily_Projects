package tms.entity;

public class Task {
	
	int taskId;
	String status;
	String deadline;
	
	public Task(int taskId, String status, String deadline) {
		this.taskId = taskId;
		this.status = status;
		this.deadline = deadline;
	
	}
 
	public void execute() {
		System.out.println("Task executed");
	}
	public void displayTask() {
		System.out.println("TaskId:" + taskId);
		System.out.println("Status:" + status);
		System.out.println("Deadline:" + deadline);

	}
	//overloading method 
	public void displayTask(String department ) {
		displayTask();
		System.out.println("Department: " + department);
	}
}
