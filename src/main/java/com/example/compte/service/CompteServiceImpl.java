package com.example.compte.service;

import com.example.compte.dto.CompteDTO;
import com.example.compte.entities.Compte;
import com.example.compte.mappers.CompteMapper;
import com.example.compte.repositories.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class CompteServiceImpl implements CompteService {

  private final CompteRepository repo;

  public CompteServiceImpl(CompteRepository repo) {
    this.repo = repo;
  }

  @Override
  public CompteDTO create(CompteDTO dto) {
    Compte entity = CompteMapper.toEntity(dto);
    if (entity.getDateCreation() == null) entity.setDateCreation(Instant.now());
    entity.setId(null);
    return CompteMapper.toDTO(repo.save(entity));
  }

  @Override
  public CompteDTO getById(Long id) {
    return repo.findById(id).map(CompteMapper::toDTO)
      .orElseThrow(() -> new RuntimeException("Compte not found: " + id));
  }

  @Override
  public List<CompteDTO> getAll() {
    return repo.findAll().stream().map(CompteMapper::toDTO).toList();
  }

  @Override
  public CompteDTO update(Long id, CompteDTO dto) {
    Compte existing = repo.findById(id)
      .orElseThrow(() -> new RuntimeException("Compte not found: " + id));

    existing.setSolde(dto.getSolde());
    existing.setDevise(dto.getDevise());
    existing.setType(dto.getType());
    if (dto.getDateCreation() != null) existing.setDateCreation(dto.getDateCreation());

    return CompteMapper.toDTO(repo.save(existing));
  }

  @Override
  public void delete(Long id) {
    if (!repo.existsById(id)) throw new RuntimeException("Compte not found: " + id);
    repo.deleteById(id);
  }
}
