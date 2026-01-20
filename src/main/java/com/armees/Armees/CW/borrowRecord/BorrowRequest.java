package com.armees.Armees.CW.borrowRecord;

public class BorrowRequest {
    private Long bookId;
    private Long studentId;
    private int days;

    public BorrowRequest(){}

    public BorrowRequest(Long bookId,Long studentId,int days){
        this.bookId=bookId;
        this.studentId=studentId;
        this.days=days;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}
