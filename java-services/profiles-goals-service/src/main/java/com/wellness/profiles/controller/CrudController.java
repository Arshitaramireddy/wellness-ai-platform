package com.wellness.profiles.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import java.util.List;

/**
 * CrudController interface provides CRUD operations for entities.
 *
 * @param <T>  entity or DTO type
 * @param <ID> ID type (e.g., UUID)
 */
public interface CrudController <T,ID>{
    @Operation(summary = "Create a new entity")
    @PostMapping
    ResponseEntity<T> create(@RequestBody T entity);

    @Operation(summary = "Get entity by ID")
    @GetMapping("/{id}")
    ResponseEntity<T> getById(@Parameter(required = true) @PathVariable ID id);

    @Operation(summary = "Get all entities")
    @GetMapping()
    ResponseEntity<List<T>> getAll();

    @Operation(summary = "Update an entity by ID")
    @PutMapping("{id}")
    ResponseEntity<T> update(@Parameter(required = true) @PathVariable ID id, @RequestBody T updatedEntity);

    @Operation(summary = "Delete an entity by ID")
    @DeleteMapping("{id}")
    ResponseEntity<T> delete(@PathVariable ID id);

}
