package com.br.hodrics.store.users.controllers;

import com.br.hodrics.deps.dtos.user.UserDTO;
import com.br.hodrics.store.users.services.MsUserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/store/users")
public class UserController {
    private final MsUserService service;

    public UserController(MsUserService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> findAll() {
        return ResponseEntity.ok().body(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok().body(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<UserDTO> save(@Valid @RequestBody UserDTO userDTO) {
        final UserDTO newUser = service.create(userDTO);
        return ResponseEntity.created(ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(newUser.getId()).toUri()).build();
    }

    @PutMapping(value = "{id}")
    public ResponseEntity<UserDTO> update(
            @Valid @RequestBody UserDTO userDTO,
            @Valid @PathVariable String id) {
        return ResponseEntity.ok(service.update(id, userDTO));
    }

    @DeleteMapping(value = "{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
