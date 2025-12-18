package com.example.compte.dto;

import com.example.compte.entities.TypeCompte;
import lombok.*;

import java.time.Instant;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CompteDTO {
  private Long id;
  private Double solde;
  private String devise;
  private TypeCompte type;
  private Instant dateCreation;
}
