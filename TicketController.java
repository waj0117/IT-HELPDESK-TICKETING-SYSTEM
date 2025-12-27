package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @RequestMapping("/{id}")
    public String get(@PathVariable Long id) {
        return "Ticket " + id;
    }
}

