package com.armees.Armees.HW.event;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "date")
    private LocalDateTime datetime;
    @Column(name = "title")
    private String title;
    @Column(name = "description")
    private String description;
    @Column(name = "clubId")
    private Long clubId;
    public Event() {
    }
    public Event(LocalDateTime date, String title, String description, Long clubId) {
        this.datetime = date;
        this.title = title;
        this.description = description;
        this.clubId=clubId;
    }
    public Long getId() {
        return id;
    }
    public LocalDateTime getDate() {
        return datetime;
    }
    public void setDate(LocalDateTime date) {
        this.datetime = date;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public void setClubId(Long clubId) {
        this.clubId = clubId;
    }

    public Long getClubId() {
        return clubId;
    }

    @Override
    public String toString() {
        return "Event [id=" + id + ", date=" + datetime + ", title=" +
                title + ", description=" + description + ", clubId=" + clubId +"]";
    }
}