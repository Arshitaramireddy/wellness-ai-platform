package com.wellness.profiles.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface CrudController <T,ID>{
    @PostMapping
    ResponseEntity<T> create(@RequestBody T Entity );

    @GetMapping("/{id}")
    ResponseEntity<T> getById(@PathVariable ID id);

    @GetMapping()
    ResponseEntity<List<T>> getAll();

    @PutMapping("{id}")
    ResponseEntity<T> update(@PathVariable ID id, @RequestBody T Entity);

    @DeleteMapping("{id}")
    ResponseEntity<T> delete(@PathVariable ID id);

}
