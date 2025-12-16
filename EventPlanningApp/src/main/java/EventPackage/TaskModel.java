package EventPackage;

public class TaskModel {

	private int id;
	private String assignee;
	private String task;
	private String description;
	private String dueDate;
	private String priority;
	private String status;
	private int eid;
	
	
	public TaskModel(int id, String assignee, String task, String description, String dueDate, String priority,
			String status, int eid) {
		super();
		this.id = id;
		this.assignee = assignee;
		this.task = task;
		this.description = description;
		this.dueDate = dueDate;
		this.priority = priority;
		this.status = status;
		this.eid = eid;
	}
	
	
	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getAssignee() {
		return assignee;
	}



	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}



	public String getTask() {
		return task;
	}



	public void setTask(String task) {
		this.task = task;
	}



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}



	public String getDueDate() {
		return dueDate;
	}



	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}



	public String getPriority() {
		return priority;
	}



	public void setPriority(String priority) {
		this.priority = priority;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}

	


	public int getEid() {
		return eid;
	}



	public void setEid(int eid) {
		this.eid = eid;
	}


}
