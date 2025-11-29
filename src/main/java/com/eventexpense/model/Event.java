package com.eventexpense.model;

import java.sql.Date;

public class Event {
    private int eventId;
    private String eventName;
    private Date eventDate;
    private String department;
    private String description;
    private double totalBudget;
    private Date createdAt;

    public Event() {
    }

    public Event(int eventId, String eventName, Date eventDate, String department, String description, double totalBudget, Date createdAt) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.department = department;
        this.description = description;
        this.totalBudget = totalBudget;
        this.createdAt = createdAt;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(double totalBudget) {
        this.totalBudget = totalBudget;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}

