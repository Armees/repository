package com.armees.Armees.CW.borrowRecord;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "borrowRecords")
public class BorrowRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "bookId")
    private Long bookId;
    @Column(name = "studentId")
    private Long studentId;
    @Column(name = "borrowDate")
    private LocalDate borrowDate;
    @Column(name = "returnDate")
    private LocalDate returnDate;
    @Column(name = "returned")
    private boolean returned;

    public BorrowRecord(){}

    public BorrowRecord(Long bookId, Long studentId, LocalDate borrowDate, LocalDate returnDate, boolean returned){
        this.bookId=bookId;
        this.studentId=studentId;
        this.borrowDate=borrowDate;
        this.returnDate=returnDate;
        this.returned=returned;
    }

    public boolean isReturned() {
        return returned;
    }
    public void setReturned(boolean returned) {
        this.returned = returned;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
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
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "BorrowRecords [id=" + id + ", bookId=" + bookId + ", studentId=" + studentId + ", borrowDate=" + borrowDate +", returnDate=" + returnDate +", returned=" + returned + "]";
    }
}
