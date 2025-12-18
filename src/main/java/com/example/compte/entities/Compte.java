package com.example.compte.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "comptes")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Compte {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Double solde;

  private String devise;

  @Enumerated(EnumType.STRING)
  private TypeCompte type;

  private Instant dateCreation;
}
