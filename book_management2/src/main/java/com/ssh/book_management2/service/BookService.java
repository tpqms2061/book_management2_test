package com.ssh.book_management2.service;

import com.ssh.book_management2.model.Book;
import com.ssh.book_management2.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    //단일조회
    public Book getById(Integer id) {
        return bookRepository.findById(id).orElseThrow(() -> new NoSuchElementException("책없음"));
    }

    //생성
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    //삭제
    public void delete(Integer id) {
        bookRepository.delete(id);
    }

}
