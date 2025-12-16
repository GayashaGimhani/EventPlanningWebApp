<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="adminHeader.jsp"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Event List</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    
     <div class="card-header bg-warning text-dark">
            <h4 class="mb-0">Event List</h4>
        </div>
<br><br>
	<form action="viewEvent" method="post">
		<button type="submit">View Event List</button>
	</form> 

    <div class="table-responsive">
        <table class="table table-bordered table-striped table-hover align-middle">
            <thead class="table-dark text-center">
                <tr>
                    <th>Event ID</th>
                    <th>Event Name</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="event" items="${allEvents}">
                    <tr>
                        <td>${event.eventid}</td>
                        <td>${event.eventname}</td>
                        <%-- <td class="text-center">
                            <a href="viewTasksByEvent?eventid=${event.eventid}" class="btn btn-sm btn-primary">View Task List</a>
                        </td> --%>
                        <td><form action="viewByEvent" method="post" style="display:inline;">
    <input type="hidden" name="eventid" value="${event.eventid}">
    <button type="submit" class="btn btn-sm btn-primary">View Task List</button>
</form></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<!-- Optional Bootstrap JS (for advanced features) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
<%@ include file="footer.jsp"%>