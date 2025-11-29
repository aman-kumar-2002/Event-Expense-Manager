<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Expenses - Event Expense Manager</title>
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
                    <li class="nav-item">
                        <a class="nav-link" href="logout">Logout</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Expenses</h2>
            <a href="expenses/new" class="btn btn-primary">Add New Expense</a>
        </div>

        <div class="card mb-4">
            <div class="card-body">
                <form method="get" action="expenses" class="row g-3">
                    <div class="col-md-4">
                        <label for="filterEvent" class="form-label">Filter by Event</label>
                        <select class="form-select" id="filterEvent" name="eventId" onchange="this.form.submit()">
                            <option value="">All Events</option>
                            <c:forEach var="event" items="${events}">
                                <option value="${event.eventId}" ${selectedEventId == event.eventId ? 'selected' : ''}>${event.eventName}</option>
                            </c:forEach>
                        </select>
                    </div>
                </form>
            </div>
        </div>

        <c:if test="${not empty param.error}">
            <div class="alert alert-danger" role="alert">
                ${param.error}
            </div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                ${error}
            </div>
        </c:if>

        <c:if test="${empty expenses}">
            <div class="alert alert-info" role="alert">
                No expenses found. <a href="expenses/new">Add your first expense</a>
            </div>
        </c:if>

        <c:if test="${not empty expenses}">
            <div class="table-responsive">
                <table class="table table-striped table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>Expense Name</th>
                            <th>Event</th>
                            <th>Amount</th>
                            <th>Category</th>
                            <th>Date</th>
                            <th>Description</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="expense" items="${expenses}">
                            <tr>
                                <td>${expense.expenseName}</td>
                                <td>
                                    <c:forEach var="event" items="${events}">
                                        <c:if test="${event.eventId == expense.eventId}">
                                            ${event.eventName}
                                        </c:if>
                                    </c:forEach>
                                </td>
                                <td>₹${expense.amount}</td>
                                <td><span class="badge bg-secondary">${expense.category}</span></td>
                                <td>${expense.expenseDate}</td>
                                <td>${expense.description}</td>
                                <td>
                                    <a href="expenses/edit/${expense.expenseId}" class="btn btn-sm btn-warning">Edit</a>
                                    <c:if test="${sessionScope.role == 'admin'}">
                                        <a href="expenses/delete/${expense.expenseId}" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure you want to delete this expense?')">Delete</a>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                    <tfoot>
                        <tr class="table-info">
                            <td colspan="2"><strong>Total</strong></td>
                            <td><strong>
                                <c:set var="total" value="0" />
                                <c:forEach var="expense" items="${expenses}">
                                    <c:set var="total" value="${total + expense.amount}" />
                                </c:forEach>
                                ₹${total}
                            </strong></td>
                            <td colspan="4"></td>
                        </tr>
                    </tfoot>
                </table>
            </div>
        </c:if>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

