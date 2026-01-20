package com.armees.Armees.CW.book;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAvailable(Boolean available);
    List<Book> findByTitleContainingIgnoreCase(String title);
}
