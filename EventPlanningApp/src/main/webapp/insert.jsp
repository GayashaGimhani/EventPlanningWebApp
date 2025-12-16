<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="adminHeader.jsp"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Create Task</title>
    <link rel="stylesheet" href="../css/form.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    
    <script>
        function validateForm() {

            const form = document.forms["taskForm"];


            const eid = form["eid"].value;
            const assignee = form["assignee"].value.trim();
            const task = form["task"].value.trim();
            const description = form["description"].value.trim();
            const dueDate = form["dueDate"].value;
            const priority = form["priority"].value;
            const status = form["status"].value

            //  allow letters, spaces, and basic punctuation
            const validStringRegex = /^[a-zA-Z\s.,:;!?'"()\-\u2019]+$/;

            // Check  empty fields
            if (!eid || !assignee || !task || !description || !dueDate || !priority || !status) {
                alert("All fields are required. Please fill them out.");
                return false;
            }

            // Validate text fields
            if (!validStringRegex.test(assignee)) {
                alert("Assignee name contains invalid characters.");
                return false;
            }

            if (!validStringRegex.test(task)) {
                alert("Task name contains invalid characters.");
                return false;
            }

            if (!validStringRegex.test(description)) {
                alert("Description contains invalid characters.");
                return false;
            }

            // Validate due date is today or future
            const selectedDate = new Date(dueDate);
            const today = new Date();
            
            today.setHours(0, 0, 0, 0);

            if (selectedDate < today) {
                alert("Due date cannot be in the past.");
                return false;
            }

            return true; 
        }
    </script>
</head>
<body class="bg-light">

    <div class="container mt-5">
        <div class="card shadow">
            <div class="card-header bg-primary text-white">
                <h4 class="mb-0">Create Task</h4>
            </div>
            <div class="card-body">
                <form name="taskForm" action="insert" method="post" onsubmit="return validateForm();">
                	
                    <div class="mb-3">
                        <label for="assignee" class="form-label">Assignee</label>
                        <input type="text" class="form-control" name="assignee" id="assignee" required>
                    </div>

                    <div class="mb-3">
                        <label for="task" class="form-label">Task</label>
                        <input type="text" class="form-control" name="task" id="task" required>
                    </div>

                    <div class="mb-3">
                        <label for="description" class="form-label">Description</label>
                        <input type="text" class="form-control" name="description" id="description" required>
                    </div>

                    <div class="mb-3">
                        <label for="dueDate" class="form-label">Due Date</label>
                        <input type="date" class="form-control" name="dueDate" id="dueDate" required>
                    </div>

                    <div class="mb-3">
                        <label for="priority" class="form-label">Priority</label>
                        <select class="form-select" name="priority" id="priority" required>
                            <option value="">--Select Priority--</option>
                            <option value="High">High</option>
                            <option value="Medium">Medium</option>
                            <option value="Low">Low</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="status" class="form-label">Status</label>
                        <select class="form-select" name="status" id="status" required>
                            <option value="">--Select Status--</option>
                            <option value="hold">On Hold</option>
                            <option value="progress">In Progress</option>
                            <option value="done">Complete</option>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label for="eid" class="form-label">Event ID</label>
                        <input type="number" class="form-control" name="eid" id="eid" required>
                    </div>

                    <div class="text-end">
                        <button type="submit" class="btn btn-success">Create Task</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

</body>

</html>
<%@ include file="footer.jsp"%>