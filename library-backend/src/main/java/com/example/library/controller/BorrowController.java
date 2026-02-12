package com.example.library.controller;

import com.example.library.dto.BorrowDtos;
import com.example.library.entity.User;
import com.example.library.service.BorrowService;
import com.example.library.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;
    private final UserService userService;

    public BorrowController(BorrowService borrowService, UserService userService) {
        this.borrowService = borrowService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<BorrowDtos.BorrowRecordResponse> borrow(@Validated @RequestBody BorrowDtos.BorrowRequest request) {
        User user = userService.getCurrentUser();
        return ResponseEntity.ok(borrowService.borrowBook(user, request.getBookId()));
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<BorrowDtos.BorrowRecordResponse> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.returnBook(id));
    }

    @PostMapping("/{id}/renew")
    public ResponseEntity<BorrowDtos.BorrowRecordResponse> renewBook(@PathVariable Long id) {
        return ResponseEntity.ok(borrowService.renewBook(id));
    }

    @GetMapping("/me")
    public ResponseEntity<List<BorrowDtos.BorrowRecordResponse>> myRecords() {
        User user = userService.getCurrentUser();
        return ResponseEntity.ok(borrowService.listByUser(user));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<BorrowDtos.BorrowRecordResponse>> listAll() {
        return ResponseEntity.ok(borrowService.listAll());
    }
}

