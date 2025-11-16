package com.wellness.profiles.controller;

import com.wellness.profiles.dto.ProfileDTO;
import com.wellness.profiles.facade.ProfileFacade;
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
@RequestMapping("/profiles")
@RequiredArgsConstructor
public class ProfileController implements CrudController<ProfileDTO, UUID> {

    private final ProfileFacade profileFacade;

    @Override
    public ResponseEntity<ProfileDTO> create(@RequestBody ProfileDTO profileDTO) {
        return ResponseEntity.ok(profileFacade.create(profileDTO));
    }

    @Override
    public ResponseEntity<ProfileDTO> getById(@PathVariable("id") UUID userId) {
        return ResponseEntity.ok(profileFacade.getByUserId(userId));
    }

    @Override
    public ResponseEntity<List<ProfileDTO>> getAll() {
        return ResponseEntity.ok(profileFacade.getAll());
    }

    @Override
    public ResponseEntity<ProfileDTO> update(
            @PathVariable("id") UUID userId, @RequestBody ProfileDTO profileDTO) {
        return ResponseEntity.ok(profileFacade.update(userId, profileDTO));
    }

    @Override
    public ResponseEntity<ProfileDTO> delete(@PathVariable("id") UUID userId) {
        profileFacade.delete(userId);
        return ResponseEntity.noContent().build();
    }
}
