package com.armees.Armees.CW.borrowRecord;


import com.armees.Armees.CW.book.Book;
import com.armees.Armees.CW.book.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowRecordRepository borrowRepository;
    private final BookRepository bookRepository;

    public BorrowController(BorrowRecordRepository borrowRepository, BookRepository bookRepository) {
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
    }

    // POST /api/borrows
    @PostMapping
    public BorrowRecord borrowBook(@RequestBody BorrowRequest request) {
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.isAvailable()) {
            throw new RuntimeException("Book already borrowed");
        }

        BorrowRecord record = new BorrowRecord();
        record.setBookId(request.getBookId());
        record.setStudentId(request.getStudentId());
        record.setBorrowDate(LocalDate.now());
        record.setReturnDate(LocalDate.now().plusDays(request.getDays()));
        record.setReturned(false);

        book.setAvailable(false);
        bookRepository.save(book);

        return borrowRepository.save(record);
    }

    @PutMapping("/{id}/return")
    public BorrowRecord returnBook(@PathVariable Long id) {
        BorrowRecord record = borrowRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Borrow not found"));

        record.setReturned(true);
        record.setReturnDate(LocalDate.now());

        Book book = bookRepository.findById(record.getBookId()).orElseThrow();
        book.setAvailable(true);
        bookRepository.save(book);

        return borrowRepository.save(record);
    }

    @GetMapping("/student/{studentId}")
    public List<BorrowRecord> byStudent(@PathVariable Long studentId) {
        return borrowRepository.findByStudentId(studentId);
    }

    // GET /api/borrows/overdue
    @GetMapping("/overdue")
    public List<BorrowRecord> overdue() {
        return borrowRepository.findByReturnDateBeforeAndReturnedFalse(LocalDate.now());
    }
}
