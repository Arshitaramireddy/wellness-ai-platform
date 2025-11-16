package com.wellness.profiles.controller;

import com.wellness.profiles.dto.GoalsDTO;
import com.wellness.profiles.facade.GoalsFacade;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/goals")
@RequiredArgsConstructor
public class GoalController implements CrudController<GoalsDTO, UUID>{
    private final GoalsFacade goalsFacade;

    @Override
   public  ResponseEntity<GoalsDTO> create(@RequestBody GoalsDTO goalsDTO){
            GoalsDTO created=goalsFacade.create(goalsDTO);
                    return ResponseEntity.ok(created);

    }
    @Override
    public ResponseEntity<GoalsDTO> getById(UUID id) {
        GoalsDTO getById=goalsFacade.getById(id);
        return ResponseEntity.ok(getById);
    }
    @Override
    public ResponseEntity<List<GoalsDTO>> getAll(){
        ResponseEntity<List<GoalsDTO>> getAll=goalsFacade.getAll();
        return getAll;
    }
    @Override
    public ResponseEntity<GoalsDTO> update(UUID id, GoalsDTO goalsDTO) {
        GoalsDTO update=goalsFacade.update(id);
        return ResponseEntity.ok(update);
    }
    @Override
    public ResponseEntity<GoalsDTO> delete(UUID id) {
        GoalsDTO delete=goalsFacade.delete(id);
        return ResponseEntity.ok(delete);
    }


}
