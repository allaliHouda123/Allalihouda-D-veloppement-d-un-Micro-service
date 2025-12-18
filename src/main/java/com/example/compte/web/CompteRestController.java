package com.example.compte.web;

import com.example.compte.dto.CompteDTO;
import com.example.compte.service.CompteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@Tag(name = "Comptes API", description = "API RESTful pour gérer les comptes")
public class CompteRestController {

  private final CompteService service;

  public CompteRestController(CompteService service) {
    this.service = service;
  }

  @GetMapping
  @Operation(summary = "Lister tous les comptes")
  public List<CompteDTO> all() {
    return service.getAll();
  }

  @GetMapping("/{id}")
  @Operation(summary = "Récupérer un compte par ID")
  public CompteDTO one(@PathVariable Long id) {
    return service.getById(id);
  }

  @PostMapping
  @Operation(summary = "Créer un compte")
  public CompteDTO create(@RequestBody CompteDTO dto) {
    return service.create(dto);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Mettre à jour un compte")
  public CompteDTO update(@PathVariable Long id, @RequestBody CompteDTO dto) {
    return service.update(id, dto);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Supprimer un compte")
  public void delete(@PathVariable Long id) {
    service.delete(id);
  }
}
