<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>

<head>

<title>Edit Service</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
rel="stylesheet">

</head>

<body>

<div class="container mt-5">

<h2>Edit Service</h2>

<form action="${pageContext.request.contextPath}/updateService" method="post">

<input type="hidden" name="id" value="${service.id}">

<div class="mb-3">

<label>Name</label>
<input type="text" name="name" value="${service.name}" class="form-control">

</div>

<div class="mb-3">

<label>Category</label>
<input type="text" name="category" value="${service.category}" class="form-control">

</div>

<div class="mb-3">

<label>Location</label>
<input type="text" name="location" value="${service.location}" class="form-control">

</div>

<div class="mb-3">

<label>Phone</label>
<input type="text" name="phone" value="${service.phone}" class="form-control">

</div>

<div class="mb-3">

<label>Description</label>
<textarea name="description" class="form-control">${service.description}</textarea>

</div>

<button type="submit" class="btn btn-success">
Update Service
</button>

<a href="${pageContext.request.contextPath}/" class="btn btn-secondary">
Back
</a>

</form>

</div>

</body>
</html>