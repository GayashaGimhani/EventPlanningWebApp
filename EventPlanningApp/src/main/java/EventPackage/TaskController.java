package EventPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;




public class TaskController {

	
	 //DB connect
	
	private static boolean isSuccess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	
	// Insert Data Function
	
	
	public static boolean insertdata (String assignee, String task, String description, String dueDate, String priority,String status, int eid) {
		
		boolean isSuccess = false;
		
		try {
		//DB Connection call
		
		con=DBConnection.getConnection();
		stmt=con.createStatement();
		
		String sql = "INSERT INTO Task VALUES(0,'"+assignee+"','"+task+"','"+description+"','"+dueDate+"','"+priority+"','"+status+"'," +eid+ ")";
		
		int rs = stmt.executeUpdate(sql);
		
		    if(rs>0) {
		 	
		    	isSuccess = true;
		   
		    }else {
			isSuccess = false;
		
		}
		
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return isSuccess;
	}
	
	
	//Get Data by ID
	
	public static List<TaskModel> getByID (String Id){
		
		int convertedID = Integer.parseInt(Id);
		
		ArrayList <TaskModel> Task = new ArrayList<>();
		
		try {
			
			//DB Connection call
			
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//query
			
			String sql = "SELECT * FROM Task WHERE id='"+convertedID+"'";
			
			rs= stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id = rs.getInt(1);
				String assignee = rs.getString(2);
				String task = rs.getString(3);
				String description = rs.getString(4);
				String dueDate = rs.getString(5);
				String priority = rs.getString(6);
				String status = rs.getString(7);
				int eid = rs.getInt(8);
				
				TaskModel tk = new TaskModel(id,assignee,task,description,dueDate,priority,status, eid);
				Task.add(tk);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return Task;
		
	}
	
	//Get all data
	
	
	public static List<TaskModel> getAllTask(){
		
		ArrayList <TaskModel> Tasks = new ArrayList<>();
		
      try {
			
			//DB Connection call
			
			con=DBConnection.getConnection();
			stmt=con.createStatement();
			
			//query
			
			String sql = "SELECT * FROM Task";
			
			rs= stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id = rs.getInt(1);
				String assignee = rs.getString(2);
				String task = rs.getString(3);
				String description = rs.getString(4);
				String dueDate = rs.getString(5);
				String priority = rs.getString(6);
				String status = rs.getString(7);
				int eid = rs.getInt(8);
				
				
				TaskModel tk = new TaskModel(id,assignee,task,description,dueDate,priority,status,eid);
				Tasks.add(tk);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return Tasks;
		
		
		
	}
	
	//update data
	
public static boolean updatedata(String id,String assignee,String task,String description,String dueDate,String priority,String status, int eid) {
		
		boolean isSuccess = false;
		
		try {
			con= DBConnection.getConnection();
			stmt = con.createStatement();
		
			
			String sql = "UPDATE Task SET assignee='" + assignee + 
		             "', task='" + task + 
		             "', description='" + description + 
		             "', dueDate='" + dueDate + 
		             "', priority='" + priority + 
		             "', status='" + status + 
		             "', eid=" + eid + 
		             " WHERE id='" + id + "'";
			int rs=stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess= true;
				}
			else {
				isSuccess=false;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return isSuccess;
	}
	
//Delete data
 public static boolean deletedata(String id) {
	  int  convID = Integer.parseInt(id);
	  
	  try {
			con= DBConnection.getConnection();
			stmt = con.createStatement();
			
			String sql ="DELETE FROM Task WHERE id='"+convID+"'";
			
			
			int rs=stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess= true;
				}
			else {
				isSuccess=false;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return isSuccess;
 }
 
 
 //get event wise task list
 public static List<TaskModel> getTasksByEventId(int eventid) {
	 
 List<TaskModel> etasks = new ArrayList<>();
 
 try (Connection con = DBConnection.getConnection()) {
     PreparedStatement ps = con.prepareStatement("SELECT * FROM Task WHERE eid = ?");
     ps.setInt(1, eventid);
     ResultSet rs = ps.executeQuery();
     
		
		
		
		while(rs.next()) {
			int id = rs.getInt(1);
			String assignee = rs.getString(2);
			String task = rs.getString(3);
			String description = rs.getString(4);
			String dueDate = rs.getString(5);
			String priority = rs.getString(6);
			String status = rs.getString(7);
			int eid = rs.getInt(8);
			
			
			TaskModel tk = new TaskModel(id,assignee,task,description,dueDate,priority,status,eid);
			etasks.add(tk);
}
 } catch (Exception e) {
     e.printStackTrace();
 }
 return etasks;
 
 }	
}
