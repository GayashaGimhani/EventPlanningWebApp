<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="adminHeader.jsp"%>
<!DOCTYPE html>
<html>
<head>
    <title>Tasks by Event</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
 <%
    int eventid = Integer.parseInt(request.getParameter("eventid"));
%>

<div class="container mt-5">
	<div class="card-header bg-warning text-dark">
            <h3 class="mb-0">Event Wise Tasks</h3>
        </div><br>
        <h4 class="text-primary">Tasks for Event ID: <%= eventid %></h4><br>
     

	 <%-- <h2 class="text-primary">Tasks for Event ID: ${selectedEventId}</h2> --%>
	
    <form method="post" action="viewByEvent" class="mb-4">
    
        <input type="hidden" name="eventid"  value="${selectedEventId}"/>
        <!-- <button type="submit" class="btn btn-primary">View Tasks</button>
   -->  </form>

    <c:if test="${not empty taskList}">
        <div class="table-responsive">
            <table class="table table-bordered table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Assignee</th>
                        <th>Task</th>
                        <th>Description</th>
                        <th>Due Date</th>
                        <th>Priority</th>
                        <th>Status</th>
                        <th>Event Id</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="task" items="${taskList}">
                        <tr>
                            <td>${task.id}</td>
                            <td>${task.assignee}</td>
                            <td>${task.task}</td>
                            <td>${task.description}</td>
                            <td>${task.dueDate}</td>
                            <td>${task.priority}</td>
                            <td>${task.status}</td>
                            <td>${task.eid}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>

    <c:if test="${empty taskList}">
        <p class="text-muted">No tasks found for this event.</p>
    </c:if>
</div>

</body>
</html>
<%@ include file="footer.jsp"%>
