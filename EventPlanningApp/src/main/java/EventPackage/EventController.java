package EventPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mysql.jdbc.PreparedStatement;

public class EventController {

	//DB connect
	
		private static boolean isSuccess;
		private static Connection con = null;
		private static Statement stmt = null;
		private static ResultSet rs = null;
		
		public static List<EventModel> getAllEvents() {
			ArrayList <EventModel> Events = new ArrayList<>();

			try {
					
					//DB Connection call
					
					con=DBConnection.getConnection();
					stmt=con.createStatement();
					
					//query
					
					String sql = "SELECT eventid, eventname FROM event";
					
					rs= stmt.executeQuery(sql);
					
					while(rs.next()) {
						int eventid = rs.getInt(1);
						String eventname = rs.getString(2);
						
						
						EventModel ev = new EventModel(eventid,eventname);
						Events.add(ev);
					}
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				return Events;
	    }
}
