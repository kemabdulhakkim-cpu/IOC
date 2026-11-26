package com.example.ioc.Service;

import com.example.ioc.Model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class BookService {
    List<Book> list = new ArrayList<>(
            Arrays.asList(new Book(1, "Clean Code", "Robert Martin"), new Book(2, "Spring in Action", "Craig Walls")));

    public List<Book> getAllBooks() {
        return list;
    }

    public Book getBookById(int id) {
        int in = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                in = i;
            }
        }
        return list.get(in);
    }

    public void addBook(Book book) {
        list.add(book);
    }

    public String updateBook(Book book) {
        int in = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == book.getId()) {
                in = i;
            }
        }
        list.set(in, book);
        return "updated";
    }

    public String deleteBookById(int id) {
        int in = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                in = i;
            }
        }
        list.remove(in);
        return "deleted";
    }
}
