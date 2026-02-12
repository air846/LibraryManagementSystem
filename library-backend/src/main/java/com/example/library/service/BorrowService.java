package com.example.library.service;

import com.example.library.dto.BorrowDtos;
import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.entity.SystemSetting;
import com.example.library.entity.User;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.repository.SystemSettingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final SystemSettingRepository systemSettingRepository;

    public BorrowService(BorrowRecordRepository borrowRecordRepository,
                         BookRepository bookRepository,
                         SystemSettingRepository systemSettingRepository) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.bookRepository = bookRepository;
        this.systemSettingRepository = systemSettingRepository;
    }

    @Transactional
    public BorrowDtos.BorrowRecordResponse borrowBook(User user, Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));
        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("库存不足");
        }

        int days = getBorrowDays();
        LocalDateTime now = LocalDateTime.now();

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setBorrowDate(now);
        record.setDueDate(now.plusDays(days));
        record.setStatus("BORROWED");
        record.setRenewCount(0);

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        borrowRecordRepository.save(record);
        bookRepository.save(book);

        return toDto(record);
    }

    @Transactional
    public BorrowDtos.BorrowRecordResponse returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new IllegalArgumentException("借阅记录不存在"));
        if (!"BORROWED".equals(record.getStatus()) && !"OVERDUE".equals(record.getStatus())) {
            throw new IllegalStateException("当前状态不可归还");
        }
        record.setStatus("RETURNED");
        record.setReturnDate(LocalDateTime.now());

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        borrowRecordRepository.save(record);
        bookRepository.save(book);

        return toDto(record);
    }

    @Transactional
    public BorrowDtos.BorrowRecordResponse renewBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new IllegalArgumentException("借阅记录不存在"));
        int maxRenew = getMaxRenewTimes();
        if (record.getRenewCount() >= maxRenew) {
            throw new IllegalStateException("已达最大续借次数");
        }
        if (!"BORROWED".equals(record.getStatus()) && !"OVERDUE".equals(record.getStatus())) {
            throw new IllegalStateException("当前状态不可续借");
        }
        int days = getBorrowDays();
        record.setDueDate(record.getDueDate().plusDays(days));
        record.setRenewCount(record.getRenewCount() + 1);
        borrowRecordRepository.save(record);
        return toDto(record);
    }

    public List<BorrowDtos.BorrowRecordResponse> listByUser(User user) {
        return borrowRecordRepository.findByUser(user)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<BorrowDtos.BorrowRecordResponse> listAll() {
        return borrowRecordRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private int getBorrowDays() {
        return systemSettingRepository.findByKey("borrow_days_default")
                .map(SystemSetting::getValue)
                .map(Integer::parseInt)
                .orElse(30);
    }

    private int getMaxRenewTimes() {
        return systemSettingRepository.findByKey("max_renew_times")
                .map(SystemSetting::getValue)
                .map(Integer::parseInt)
                .orElse(2);
    }

    private BorrowDtos.BorrowRecordResponse toDto(BorrowRecord record) {
        BorrowDtos.BorrowRecordResponse dto = new BorrowDtos.BorrowRecordResponse();
        dto.setId(record.getId());
        dto.setBookId(record.getBook().getId());
        dto.setBookTitle(record.getBook().getTitle());
        dto.setBorrowDate(record.getBorrowDate());
        dto.setDueDate(record.getDueDate());
        dto.setReturnDate(record.getReturnDate());
        dto.setStatus(record.getStatus());
        dto.setRenewCount(record.getRenewCount());
        return dto;
    }
}

