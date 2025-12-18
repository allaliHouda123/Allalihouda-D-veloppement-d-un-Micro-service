package com.example.compte;

import com.example.compte.entities.Compte;
import com.example.compte.entities.TypeCompte;
import com.example.compte.repositories.CompteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CompteRepositoryTest {

  @Autowired
  private CompteRepository repo;

  @Test
  void shouldSaveAndFindCompte() {
    Compte c = Compte.builder()
      .solde(1000.0)
      .devise("MAD")
      .type(TypeCompte.COURANT)
      .dateCreation(Instant.now())
      .build();

    Compte saved = repo.save(c);

    assertThat(saved.getId()).isNotNull();
    assertThat(repo.findById(saved.getId())).isPresent();
    assertThat(repo.findAll()).isNotEmpty();
  }
}
