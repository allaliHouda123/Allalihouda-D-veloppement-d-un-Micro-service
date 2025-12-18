package com.example.compte.projections;

import com.example.compte.entities.Compte;
import com.example.compte.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

import java.time.Instant;

@Projection(name = "p1", types = Compte.class)
public interface CompteProjection {
  Long getId();
  Double getSolde();
  String getDevise();
  TypeCompte getType();
  Instant getDateCreation();
}
