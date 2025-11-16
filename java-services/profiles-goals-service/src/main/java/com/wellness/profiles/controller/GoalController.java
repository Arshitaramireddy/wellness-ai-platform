package com.wellness.profiles.controller;

import com.wellness.profiles.dto.GoalsDTO;
import com.wellness.profiles.facade.GoalsFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/goals")
@RequiredArgsConstructor
public class GoalController implements CrudController<GoalsDTO, UUID> {

    private final GoalsFacade goalsFacade;

    @Override
    public ResponseEntity<GoalsDTO> create(@RequestBody GoalsDTO goalsDTO) {
        GoalsDTO created = goalsFacade.create(goalsDTO);
        return ResponseEntity.ok(created);
    }

    @Override
    public ResponseEntity<GoalsDTO> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(goalsFacade.getById(id));
    }

    @Override
    public ResponseEntity<List<GoalsDTO>> getAll() {
        return ResponseEntity.ok(goalsFacade.getAll());
    }

    @Override
    public ResponseEntity<GoalsDTO> update(
            @PathVariable("id") UUID id, @RequestBody GoalsDTO goalsDTO) {
        return ResponseEntity.ok(goalsFacade.update(id, goalsDTO));
    }

    @Override
    public ResponseEntity<GoalsDTO> delete(@PathVariable("id") UUID id) {
        goalsFacade.delete(id);
        return ResponseEntity.noContent().build();
    }
}
