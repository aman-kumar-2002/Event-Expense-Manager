<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${expense != null ? 'Edit' : 'Add'} Expense - Event Expense Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container-fluid">
            <a class="navbar-brand" href="dashboard">Event Expense Manager</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="dashboard">Dashboard</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="events">Events</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="expenses">Expenses</a>
                    </li>
                    <c:if test="${sessionScope.role == 'admin'}">
                        <li class="nav-item">
                            <a class="nav-link" href="users">Users</a>
                        </li>
                    </c:if>
                    <li class="nav-item">
                        <a class="nav-link" href="logout">Logout</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <h2 class="mb-4">${expense != null ? 'Edit' : 'Add New'} Expense</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                ${error}
            </div>
        </c:if>

        <div class="card">
            <div class="card-body">
                <form action="expenses" method="post">
                    <c:if test="${expense != null}">
                        <input type="hidden" name="expenseId" value="${expense.expenseId}">
                    </c:if>
                    <div class="mb-3">
                        <label for="eventId" class="form-label">Event</label>
                        <select class="form-select" id="eventId" name="eventId" required>
                            <option value="">Select an Event</option>
                            <c:forEach var="event" items="${events}">
                                <option value="${event.eventId}" ${expense != null && expense.eventId == event.eventId ? 'selected' : ''}>${event.eventName}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="expenseName" class="form-label">Expense Name</label>
                        <input type="text" class="form-control" id="expenseName" name="expenseName" value="${expense.expenseName}" required>
                    </div>
                    <div class="mb-3">
                        <label for="amount" class="form-label">Amount</label>
                        <input type="number" step="0.01" class="form-control" id="amount" name="amount" value="${expense.amount}" required>
                    </div>
                    <div class="mb-3">
                        <label for="category" class="form-label">Category</label>
                        <select class="form-select" id="category" name="category" required>
                            <option value="">Select Category</option>
                            <option value="Food" ${expense != null && expense.category == 'Food' ? 'selected' : ''}>Food</option>
                            <option value="Transportation" ${expense != null && expense.category == 'Transportation' ? 'selected' : ''}>Transportation</option>
                            <option value="Venue" ${expense != null && expense.category == 'Venue' ? 'selected' : ''}>Venue</option>
                            <option value="Equipment" ${expense != null && expense.category == 'Equipment' ? 'selected' : ''}>Equipment</option>
                            <option value="Marketing" ${expense != null && expense.category == 'Marketing' ? 'selected' : ''}>Marketing</option>
                            <option value="Other" ${expense != null && expense.category == 'Other' ? 'selected' : ''}>Other</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="expenseDate" class="form-label">Expense Date</label>
                        <input type="date" class="form-control" id="expenseDate" name="expenseDate" value="${expense.expenseDate}" required>
                    </div>
                    <div class="mb-3">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" rows="3">${expense.description}</textarea>
                    </div>
                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-primary">${expense != null ? 'Update' : 'Create'} Expense</button>
                        <a href="expenses" class="btn btn-secondary">Cancel</a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

