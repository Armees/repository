package com.armees.Armees.club;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClubRepository extends JpaRepository<Club, Long> {
    List<Club> findByPublished(boolean published);
    List<Club> findByTitleContaining(String title);
}
