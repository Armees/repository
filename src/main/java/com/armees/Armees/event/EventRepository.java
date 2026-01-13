package com.armees.Armees.event;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByPublished(boolean published);
    List<Event> findByTitleContaining(String title);
}

