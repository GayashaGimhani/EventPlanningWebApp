<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>

  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css">
  <script src="https://code.jquery.com/jquery-3.4.1.slim.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js"></script>
  <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/js/bootstrap.min.js"></script>
  
</head>

<body>

<nav class="navbar navbar-expand-lg navbar-light bg-secondary">
  <div class="container">
    <a class="navbar-brand text-white font-weight-bold" href="#"></a>

    <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav"
      aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarNav">
      
      <ul class="navbar-nav mr-auto">
        <li class="nav-item active">
          <a class="nav-link text-white" href="adminHome.jsp">Home</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-white" href="contactUs.jsp">Contact Us</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-white" href="#">About Us</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-white" href="#">Gallery</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-white" href="#">Feedback</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-white" href="#">Events</a>
        </li>
        <li class="nav-item">
          <a class="nav-link text-white" href="display.jsp">Tasks</a>
        </li>
       
      </ul>

     
      <div class="d-flex align-items-center">
        <img src="${pageContext.request.contextPath}/image/logo.png" alt="Logo" width="60" class="mr-3">
        
        <a class="nav-link text-white" href="#">Log Out</a>
      </div>
    </div>
  </div>
</nav>

</body>
</html>
