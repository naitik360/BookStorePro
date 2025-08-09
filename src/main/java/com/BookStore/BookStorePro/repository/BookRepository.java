package com.BookStore.BookStorePro.repository;

import com.BookStore.BookStorePro.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%',:title,'%'))")
    List<Book> searchByTitle(@Param("title") String title);

    @Query("SELECT b FROM Book b WHERE b.price < :price")
    List<Book> findByCheaperThan(@Param("price") double price);

    Page<Book> findAll(Pageable pageable);

    @Query(value = "SELECT * FROM book ORDER BY price DESC LIMIT 3", nativeQuery = true)
    List<Book> findTop3ExpensiveBooks();

    @Modifying
    @Query("UPDATE Book b SET b.price = :price WHERE b.id= :id")
    int updateBookPrice(@Param("id") Long id , @Param("price") double price);

}
