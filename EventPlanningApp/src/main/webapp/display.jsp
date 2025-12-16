<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ include file="adminHeader.jsp"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task List</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="row mb-4 align-items-center">
        <div class="col-md-4"></div> <!-- Empty space (left) -->
        <div class="col-md-4 text-center">
            <h2 class="text-primary m-0">Task List</h2>
        </div>
        <div class="col-md-4 text-end">
            <a href="insert.jsp" class="btn btn-success me-2">+ Create Task</a>
            <a href="displayEvents.jsp" class="btn btn-success">Event Tasks</a>
        </div>
    </div>

	<form action="view" method="post">
		<button type="submit">View Task List</button>
	 </form> 

    <div class="table-responsive">
        <table class="table table-bordered table-striped table-hover align-middle">
            <thead class="table-dark text-center">
                <tr>
                    <th>Task ID</th>
                    <th>Assignee</th>
                    <th>Task</th>
                    <th>Description</th>
                    <th>Due Date</th>
                    <th>Priority</th>
                    <th>Status</th>
                    <th>Event ID</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="task" items="${allTasks}">
                    <tr>
                        <td>${task.id}</td>
                        <td>${task.assignee}</td>
                        <td>${task.task}</td>
                        <td>${task.description}</td>
                        <td>${task.dueDate}</td>
                        <td>${task.priority}</td>
                        <td>${task.status}</td>
                        <td>${task.eid}</td>
                        <td class="text-center">
                            <a href="update.jsp?id=${task.id}&assignee=${task.assignee}&task=${task.task}&description=${task.description}&dueDate=${task.dueDate}&priority=${task.priority}&status=${task.status}&eid=${task.eid}" 
                               class="btn btn-sm btn-warning mb-1">Update</a>
                            
                            <form action="DeleteServlet" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="${task.id}" />
                                <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                            </form>
                        </td>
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
