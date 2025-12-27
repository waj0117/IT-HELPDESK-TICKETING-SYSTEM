package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Category;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private static final List<Category> categoryList = new ArrayList<>();
    private static long idCounter = 1;

    @PostMapping
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        category.setCategoryId(idCounter++);
        categoryList.add(category);
        return new ResponseEntity<>(category, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        return new ResponseEntity<>(categoryList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        return new ResponseEntity<>(categoryList.get(0), HttpStatus.OK);
    }
}

