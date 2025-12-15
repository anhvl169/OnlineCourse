package model;

import java.sql.Date;

public class Enrollment {
    private int enrollmentId;
    private int userId;
    private int courseId;
    private Date enrollDate;
    private double totalPrice;
    private String status; // Ví dụ: "Pending", "Paid", "Cancelled"

    public Enrollment() {
    }

    public Enrollment(int enrollmentId, int userId, int courseId, Date enrollDate, double totalPrice, String status) {
        this.enrollmentId = enrollmentId;
        this.userId = userId;
        this.courseId = courseId;
        this.enrollDate = enrollDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public Date getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(Date enrollDate) {
        this.enrollDate = enrollDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
}