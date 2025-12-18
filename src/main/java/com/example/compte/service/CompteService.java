package com.example.compte.service;

import com.example.compte.dto.CompteDTO;

import java.util.List;

public interface CompteService {
  CompteDTO create(CompteDTO dto);
  CompteDTO getById(Long id);
  List<CompteDTO> getAll();
  CompteDTO update(Long id, CompteDTO dto);
  void delete(Long id);
}
