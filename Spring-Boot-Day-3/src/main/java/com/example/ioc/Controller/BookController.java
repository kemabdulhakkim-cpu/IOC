package com.example.ioc.Controller;

import com.example.ioc.Model.Book;
import com.example.ioc.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    BookService b;

    @GetMapping("books")
    public List<Book> getAllBooks() {
        return b.getAllBooks();
    }

    @GetMapping("books/{id}")
    public Book getBookById(@PathVariable("id") int id) {
        return b.getBookById(id);
    }

    @PostMapping("books")
    public String addBook(@RequestBody Book book) {
        b.addBook(book);
        return "added";
    }

    @PutMapping("books")
    public String updateBook(@RequestBody Book book) {
        return b.updateBook(book);
    }

    @DeleteMapping("books/{id}")
    public String deleteById(@PathVariable("id") int id) {
        return b.deleteBookById(id);
    }
}
