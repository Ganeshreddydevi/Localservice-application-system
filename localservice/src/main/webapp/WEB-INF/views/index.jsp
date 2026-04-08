<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>

<head>

<title>Local Service Finder</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
rel="stylesheet">

</head>

<body>

<div class="container mt-5">

<h2 class="text-center mb-4">Local Service Finder</h2>

<!-- Add Service Button -->
<a href="${pageContext.request.contextPath}/addService" class="btn btn-primary mb-3">
Add Service
</a>

<!-- Search Form -->
<form action="${pageContext.request.contextPath}/search" method="get" class="row mb-3">

<div class="col-md-6">

<input type="text" name="keyword" class="form-control"
placeholder="Search by category or location">

</div>

<div class="col-md-2">

<button class="btn btn-success">Search</button>

</div>

</form>

<!-- Service Table -->

<table class="table table-bordered table-striped table-hover">

<thead class="table-dark">

<tr>
<th>ID</th>
<th>Name</th>
<th>Category</th>
<th>Location</th>
<th>Phone</th>
<th>Description</th>
<th>Action</th>
</tr>

</thead>

<tbody>

<c:forEach var="s" items="${services}">

<tr>

<td>${s.id}</td>
<td>${s.name}</td>
<td>${s.category}</td>
<td>${s.location}</td>
<td>${s.phone}</td>
<td>${s.description}</td>

<td>

<a href="${pageContext.request.contextPath}/edit/${s.id}" 
class="btn btn-warning btn-sm">Edit</a>

<a href="${pageContext.request.contextPath}/delete/${s.id}" 
class="btn btn-danger btn-sm">Delete</a>

</td>

</tr>

</c:forEach>

</tbody>

</table>

</div>

</body>

</html>