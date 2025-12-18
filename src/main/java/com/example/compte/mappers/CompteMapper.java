package com.example.compte.mappers;

import com.example.compte.dto.CompteDTO;
import com.example.compte.entities.Compte;

public class CompteMapper {

  public static CompteDTO toDTO(Compte c) {
    if (c == null) return null;
    return CompteDTO.builder()
      .id(c.getId())
      .solde(c.getSolde())
      .devise(c.getDevise())
      .type(c.getType())
      .dateCreation(c.getDateCreation())
      .build();
  }

  public static Compte toEntity(CompteDTO dto) {
    if (dto == null) return null;
    return Compte.builder()
      .id(dto.getId())
      .solde(dto.getSolde())
      .devise(dto.getDevise())
      .type(dto.getType())
      .dateCreation(dto.getDateCreation())
      .build();
  }
}
