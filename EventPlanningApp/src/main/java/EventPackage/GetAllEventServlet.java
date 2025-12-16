package EventPackage;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class GetAllEventServlet
 */
@WebServlet("/GetAllEventServlet")
public class GetAllEventServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<EventModel> all_events = EventController.getAllEvents();
		//System.out.println("Number of tasks fetched: " + allTasks.size());
		request.setAttribute("allEvents", all_events);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("displayEvents.jsp");
		dispatcher.forward(request, response);
	}

}
