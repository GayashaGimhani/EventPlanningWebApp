package EventPackage;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/InsertServlet")
public class InsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String assignee= request.getParameter("assignee");
		String task= request.getParameter("task");
		String description= request.getParameter("description");
		String dueDate= request.getParameter("dueDate");
		String priority= request.getParameter("priority");
		String status= request.getParameter("status");
		int eid = Integer.parseInt(request.getParameter("eid"));

		
		boolean isTrue;
		
		isTrue = TaskController.insertdata(assignee, task, description, dueDate, priority, status, eid);
		
	
	if(isTrue == true) {
		String alertMessage = "Data Insert Successful";
		response.getWriter().println("<script> alert('"+alertMessage+"');window.location.href='display.jsp'</script>");
	}
	else {
		RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
		dis2.forward(request, response);
	}

	}
}
