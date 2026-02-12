package com.example.library.service;

import com.example.library.dto.BookDtos;
import com.example.library.entity.Book;
import com.example.library.entity.Category;
import com.example.library.repository.BookRepository;
import com.example.library.repository.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
    }

    public Page<BookDtos.BookResponse> search(String keyword, Long categoryId, int page, int size) {
        Specification<Book> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (StringUtils.hasText(keyword)) {
                String like = "%" + keyword.trim() + "%";
                predicates.add(cb.or(
                        cb.like(root.get("title"), like),
                        cb.like(root.get("author"), like),
                        cb.like(root.get("isbn"), like)
                ));
            }
            if (categoryId != null) {
                predicates.add(cb.equal(root.get("category").get("id"), categoryId));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return bookRepository.findAll(spec, PageRequest.of(page, size))
                .map(this::toDto);
    }

    public BookDtos.BookResponse getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));
        return toDto(book);
    }

    @Transactional
    public BookDtos.BookResponse create(BookDtos.BookRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("分类不存在"));
        Book book = new Book();
        apply(request, book, category);
        bookRepository.save(book);
        return toDto(book);
    }

    @Transactional
    public BookDtos.BookResponse update(Long id, BookDtos.BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("分类不存在"));
        apply(request, book, category);
        bookRepository.save(book);
        return toDto(book);
    }

    @Transactional
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    private void apply(BookDtos.BookRequest request, Book book, Category category) {
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setDescription(request.getDescription());
        book.setCategory(category);
        book.setTotalCopies(request.getTotalCopies());
        if (request.getAvailableCopies() == null) {
            book.setAvailableCopies(request.getTotalCopies());
        } else {
            book.setAvailableCopies(request.getAvailableCopies());
        }
        book.setPublishDate(request.getPublishDate());
        book.setCoverImage(request.getCoverImage());
    }

    private BookDtos.BookResponse toDto(Book book) {
        BookDtos.BookResponse dto = new BookDtos.BookResponse();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setDescription(book.getDescription());
        if (book.getCategory() != null) {
            dto.setCategoryId(book.getCategory().getId());
            dto.setCategoryName(book.getCategory().getName());
        }
        dto.setTotalCopies(book.getTotalCopies());
        dto.setAvailableCopies(book.getAvailableCopies());
        dto.setPublishDate(book.getPublishDate());
        dto.setCoverImage(book.getCoverImage());
        return dto;
    }
}

