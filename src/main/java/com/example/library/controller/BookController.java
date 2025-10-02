package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepo;

    public BookController(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookRepo.findAll());
        return "books/list";
    }

    @GetMapping("/available")
    public String available(Model model) {
        model.addAttribute("books", bookRepo.findByStatus(Book.Status.AVAILABLE));
        return "books/list";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Book book, BindingResult res) {
        if (res.hasErrors()) return "books/form";
        if (book.getStatus() == null) book.setStatus(Book.Status.AVAILABLE);
        bookRepo.save(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        var b = bookRepo.findById(id).orElseThrow();
        model.addAttribute("book", b);
        return "books/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        bookRepo.deleteById(id);
        return "redirect:/books";
    }
}
