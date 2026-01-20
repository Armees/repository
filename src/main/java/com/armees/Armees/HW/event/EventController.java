package com.armees.Armees.HW.event;

import com.armees.Armees.HW.attendance.Attendance;
import com.armees.Armees.HW.attendance.AttendanceRepository;
import com.armees.Armees.HW.club.Club;
import com.armees.Armees.HW.club.ClubRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {
    private final EventRepository eventRepository;
    private final ClubRepository clubRepository;
    private final AttendanceRepository attendanceRepository;


    public EventController(EventRepository eventRepo, ClubRepository clubRepo, AttendanceRepository attendanceRepo) {
        this.eventRepository = eventRepo;
        this.clubRepository = clubRepo;
        this.attendanceRepository = attendanceRepo;
    }

    @PostMapping
    public Event create(@RequestBody Event event) {
        Club club = clubRepository.findById(event.getClubId()).orElseThrow();

        Event event1 = new Event();
        event1.setTitle(event.getTitle());
        event1.setDescription(event.getDescription());
        event1.setDate(event.getDate());
        event1.setClubId(club.getId());

        return eventRepository.save(event1);
    }

    @GetMapping
    public List<Event> filter(
            @RequestParam(required = false) Long clubId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        if (clubId != null) {
            return eventRepository.findByClubId(clubId);
        }
        if (date != null) {
            return eventRepository.findByDatetimeBetween(
                    date.atStartOfDay(),
                    date.atTime(23,59)
            );
        }
        return eventRepository.findAll();
    }

    @PostMapping("/{eventId}/invite")
    public Attendance invite(
            @PathVariable Long eventId,
            @RequestParam Long memberId
    ) {
        Attendance attendance = new Attendance();
        attendance.setEventId(eventId);
        attendance.setMemberId(memberId);
        attendance.setStatus("приглашен");
        return attendanceRepository.save(attendance);
    }

    @PostMapping("/{eventId}/attendance")
    public Attendance mark(
            @PathVariable Long eventId,
            @RequestParam Long memberId,
            @RequestParam String status
    ) {
        Attendance attendance = new Attendance();
        attendance.setEventId(eventId);
        attendance.setMemberId(memberId);
        attendance.setStatus(status);
        return attendanceRepository.save(attendance);
    }

    @GetMapping("/{eventId}/attendance")
    public List<Attendance> attendance(@PathVariable Long eventId) {
        return attendanceRepository.findByEventId(eventId);
    }
}