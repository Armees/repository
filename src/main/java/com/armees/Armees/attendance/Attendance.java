package com.armees.Armees.attendance;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
@Entity
@Table(name = "attendances")
public class Attendance {
    @Column(name = "eventId")
    private String eventId;
    @Column(name = "memberId")
    private String memberId;
    @Column(name = "published")
    private String status ;
    public Attendance() {
    }
    public Attendance(String eventId, String memberId, String status) {
        this.eventId = eventId;
        this.memberId = memberId;
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getStatus() {
        return status;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getEventId() {
        return eventId;
    }

    @Override
    public String toString() {
        return "Attendance [eventId=" + eventId + ", memberId=" + memberId + ", status=" +
                status + "]";
    }
}