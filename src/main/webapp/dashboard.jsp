<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Event Expense Manager</title>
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
                        <a class="nav-link active" href="dashboard">Dashboard</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="events">Events</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="expenses">Expenses</a>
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
        <h2 class="mb-4">Dashboard</h2>
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="card text-white bg-primary">
                    <div class="card-body">
                        <h5 class="card-title">Total Events</h5>
                        <h2 class="card-text">${events.size()}</h2>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-white bg-success">
                    <div class="card-body">
                        <h5 class="card-title">Total Expenses</h5>
                        <h2 class="card-text">${expenses.size()}</h2>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-white bg-info">
                    <div class="card-body">
                        <h5 class="card-title">Total Amount</h5>
                        <h2 class="card-text">
                            <c:set var="total" value="0" />
                            <c:forEach var="expense" items="${expenses}">
                                <c:set var="total" value="${total + expense.amount}" />
                            </c:forEach>
                            ₹${total}
                        </h2>
                    </div>
                </div>
            </div>
        </div>

        <div class="row">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header d-flex justify-content-between align-items-center">
                        <h5>Recent Events</h5>
                        <a href="events/new" class="btn btn-sm btn-primary">Add Event</a>
                    </div>
                    <div class="card-body">
                        <c:if test="${empty events}">
                            <p class="text-muted">No events found.</p>
                        </c:if>
                        <c:if test="${not empty events}">
                            <div class="list-group">
                                <c:forEach var="event" items="${events}" begin="0" end="4">
                                    <a href="events" class="list-group-item list-group-item-action">
                                        <div class="d-flex w-100 justify-content-between">
                                            <h6 class="mb-1">${event.eventName}</h6>
                                            <small>${event.eventDate}</small>
                                        </div>
                                        <p class="mb-1">${event.department}</p>
                                        <small>Budget: ₹${event.totalBudget}</small>
                                    </a>
                                </c:forEach>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header d-flex justify-content-between align-items-center">
                        <h5>Recent Expenses</h5>
                        <a href="expenses/new" class="btn btn-sm btn-primary">Add Expense</a>
                    </div>
                    <div class="card-body">
                        <c:if test="${empty expenses}">
                            <p class="text-muted">No expenses found.</p>
                        </c:if>
                        <c:if test="${not empty expenses}">
                            <div class="list-group">
                                <c:forEach var="expense" items="${expenses}" begin="0" end="4">
                                    <a href="expenses" class="list-group-item list-group-item-action">
                                        <div class="d-flex w-100 justify-content-between">
                                            <h6 class="mb-1">${expense.expenseName}</h6>
                                            <strong>₹${expense.amount}</strong>
                                        </div>
                                        <p class="mb-1">${expense.category}</p>
                                        <small>${expense.expenseDate}</small>
                                    </a>
                                </c:forEach>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

