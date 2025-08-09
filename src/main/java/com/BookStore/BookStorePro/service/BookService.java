package com.BookStore.BookStorePro.service;

import com.BookStore.BookStorePro.entity.Book;
import com.BookStore.BookStorePro.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public Book addBook(Book book)
    {
        return repository.save(book);
    }

    public List<Book> searchByTitle(String title)
    {
        return repository.searchByTitle(title);
    }

    public List<Book> findBooksCheaperThan(double price)
    {
        return repository.findByCheaperThan(price);
    }

    public Page<Book> getBooksPaged(Pageable pageable)
    {
        return repository.findAll(pageable);
    }

    public List<Book> getTop3ExpensiveBooks()
    {
        return repository.findTop3ExpensiveBooks();
    }

    @Transactional
    public int updateBookPrice(Long id,double price)
    {
        return  repository.updateBookPrice(id,price);
    }
}
