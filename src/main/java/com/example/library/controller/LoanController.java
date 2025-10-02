package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.User;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/loans")
public class LoanController {

    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    public LoanController(LoanRepository loanRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.loanRepo = loanRepo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String list(Model model) {
        List<Loan> active = loanRepo.findByReturnDateIsNull();
        model.addAttribute("loans", active);
        return "loans/list";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("loan", new Loan());
        model.addAttribute("books", bookRepo.findByStatus(Book.Status.AVAILABLE));
        model.addAttribute("users", userRepo.findAll());
        return "loans/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Loan loan, BindingResult res, Model model) {
        if (res.hasErrors()) {
            model.addAttribute("books", bookRepo.findByStatus(Book.Status.AVAILABLE));
            model.addAttribute("users", userRepo.findAll());
            return "loans/form";
        }
        if (!loan.getDueDate().isAfter(loan.getLoanDate())) {
            res.rejectValue("dueDate", "error.loan", "Data de devolução deve ser posterior à data de retirada");
            model.addAttribute("books", bookRepo.findByStatus(Book.Status.AVAILABLE));
            model.addAttribute("users", userRepo.findAll());
            return "loans/form";
        }
        Book b = bookRepo.findById(loan.getBook().getId()).orElseThrow();
        b.setStatus(Book.Status.LOANED);
        bookRepo.save(b);
        loanRepo.save(loan);
        return "redirect:/loans";
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        Loan loan = loanRepo.findById(id).orElseThrow();
        loan.setReturnDate(LocalDate.now());
        Book b = loan.getBook();
        b.setStatus(Book.Status.AVAILABLE);
        bookRepo.save(b);
        loanRepo.save(loan);
        return "redirect:/loans";
    }
}
