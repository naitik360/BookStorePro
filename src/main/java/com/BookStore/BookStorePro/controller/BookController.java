package com.BookStore.BookStorePro.controller;

import com.BookStore.BookStorePro.entity.Book;
import com.BookStore.BookStorePro.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book book)
    {
        return service.addBook(book);
    }

    @GetMapping("/search")
    public List<Book> searchByTitle(@RequestParam String title)
    {
        return service.searchByTitle(title);
    }

    @GetMapping("/under/{price}")
    public List<Book> findBooksCheaperThan(@PathVariable double price)
    {
        return service.findBooksCheaperThan(price);
    }

    @GetMapping("/paged")
    public Page<Book> getBooksPaged(@RequestParam int page , @RequestParam int size , @RequestParam String sort)
    {
        String[] sortParams = sort.split(",");
        Sort sorting = Sort.by(Sort.Direction.fromString(sortParams[1]),sortParams[0]);
        Pageable pageable = PageRequest.of(page,size,sorting);
        return service.getBooksPaged(pageable);
    }

    @PutMapping("/{id}/price")
    public String updatedBookPrice(@PathVariable Long id, @RequestBody Book book)
    {
        int updated = service.updateBookPrice(id, book.getPrice());
        return updated > 0 ? "Price updated Successfully" : "Book not found";
    }

    @GetMapping("/top3")
    public List<Book> getTop3ExpensiveBooks()
    {
        return service.getTop3ExpensiveBooks();
    }
}
