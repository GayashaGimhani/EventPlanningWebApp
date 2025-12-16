package EventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String id= request.getParameter("id");
		String assignee= request.getParameter("assignee");
		String task= request.getParameter("task");
		String description= request.getParameter("description");
		String dueDate= request.getParameter("dueDate");
		String priority= request.getParameter("priority");
		String status= request.getParameter("status");
		int eid = Integer.parseInt(request.getParameter("eid"));

		
		boolean isTrue;
		isTrue = TaskController.updatedata(id,assignee, task, description, dueDate, priority, status, eid);
		

		if(isTrue == true) {
			List<TaskModel> task_details = TaskController.getByID(id);
			request.setAttribute("taskdetails", task_details);
			
			String alertMessage = "Data Update Successful";
		
		
			RequestDispatcher dis2 = request.getRequestDispatcher("display.jsp");
			dis2.forward(request, response);

			
			
		}
		else {
			String alertMessage = "Data Update is UnSuccessful";
			RequestDispatcher dis = request.getRequestDispatcher("display.jsp");
			
		}
	}

}
