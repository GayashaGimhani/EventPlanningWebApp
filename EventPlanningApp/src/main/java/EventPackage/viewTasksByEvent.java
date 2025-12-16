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
 * Servlet implementation class viewTasksByEvent
 */
@WebServlet("/viewTasksByEvent")
public class viewTasksByEvent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	        
	        int eid = Integer.parseInt(request.getParameter("eventid"));
	        System.out.println(eid);

	        List<EventModel> eventList = EventController.getAllEvents();
	        List<TaskModel> taskList = TaskController.getTasksByEventId(eid);

	        request.setAttribute("eventList", eventList);
	        request.setAttribute("taskList", taskList);
	        request.setAttribute("selectedEventId", eid);

	        RequestDispatcher rd = request.getRequestDispatcher("tasksByEvent.jsp");
	        rd.forward(request, response);
	    }

	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	        List<EventModel> eventList = EventController.getAllEvents();
	        request.setAttribute("eventList", eventList);
	        RequestDispatcher rd = request.getRequestDispatcher("tasksByEvent.jsp");
	        rd.forward(request, response);
	    }
}
