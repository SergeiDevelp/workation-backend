package com.workation.platform.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Workation {
    @Id
    private String workationId;
    private String employee;
    private String origin;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private int workingDays;
    private String risk;

    // Геттеры и сеттеры
    public String getWorkationId() { return workationId; }
    public void setWorkationId(String workationId) { this.workationId = workationId; }
    public String getEmployee() { return employee; }
    public void setEmployee(String employee) { this.employee = employee; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getWorkingDays() { return workingDays; }
    public void setWorkingDays(int workingDays) { this.workingDays = workingDays; }
    public String getRisk() { return risk; }
    public void setRisk(String risk) { this.risk = risk; }
}