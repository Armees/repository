package com.armees.Armees.HW.attendance;

import jakarta.persistence.*;

@Entity
@Table(name = "attendances")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "eventId")
    private Long eventId;
    @Column(name = "memberId")
    private Long memberId;
    @Column(name = "published")
    private String status ;
    public Attendance() {
    }
    public Attendance(Long eventId, Long memberId, String status) {
        this.eventId = eventId;
        this.memberId = memberId;
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }
    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }
    public String getStatus() {
        return status;
    }
    public Long getMemberId() {
        return memberId;
    }
    public Long getEventId() {
        return eventId;
    }

    @Override
    public String toString() {
        return "Attendance [eventId=" + eventId + ", memberId=" + memberId + ", status=" +
                status + "]";
    }
}