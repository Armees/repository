package com.armees.Armees.attendance;

import com.armees.Armees.club.Club;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Club> findByPublished(boolean published);
    List<Club> findByTitleContaining(String title);
}

