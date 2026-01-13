package com.armees.Armees.event;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @Column(name = "date")
    private String date;
    @Column(name = "title")
    private String title;
    @Column(name = "description")
    private String description;
    @Column(name = "clubId")
    private long clubId;
    public Event() {
    }
    public Event(String date, String title, String description, long clubId) {
        this.date = date;
        this.title = title;
        this.description = description;
        this.clubId=clubId;
    }
    public long getId() {
        return id;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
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

    public void setClubId(long clubId) {
        this.clubId = clubId;
    }

    public long getClubId() {
        return clubId;
    }

    @Override
    public String toString() {
        return "Event [id=" + id + ", date=" + date + ", title=" +
                title + ", description=" + description + ", clubId=" + clubId +"]";
    }
}