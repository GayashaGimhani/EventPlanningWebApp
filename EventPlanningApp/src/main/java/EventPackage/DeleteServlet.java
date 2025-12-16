package EventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String id= request.getParameter("id");
		boolean isTrue;
		
		isTrue = TaskController.deletedata(id);
		
		if(isTrue == true) {
			String alertMessage = "Data Delete Successfully";
			response.getWriter().println("<script> alert('"+alertMessage+"');window.location.href='display.jsp'</script>");
		}
		else {
			
			List<TaskModel> taskDetails = TaskController.getByID(id);
			request.setAttribute("taskDetails", taskDetails);
			
			RequestDispatcher dispacher = request.getRequestDispatcher("wrong.jsp");
			dispacher.forward(request, response);
		}
	}

}
