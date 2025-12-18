package com.example.compte;

import com.example.compte.entities.Compte;
import com.example.compte.entities.TypeCompte;
import com.example.compte.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Instant;

@SpringBootApplication
public class CompteMicroserviceApplication {

  public static void main(String[] args) {
    SpringApplication.run(CompteMicroserviceApplication.class, args);
  }

  @Bean
  CommandLineRunner init(CompteRepository repo) {
    return args -> {
      if (repo.count() == 0) {
        repo.save(Compte.builder().solde(1200.0).devise("MAD").type(TypeCompte.COURANT).dateCreation(Instant.now()).build());
        repo.save(Compte.builder().solde(8000.0).devise("EUR").type(TypeCompte.EPARGNE).dateCreation(Instant.now()).build());
        repo.save(Compte.builder().solde(450.0).devise("USD").type(TypeCompte.COURANT).dateCreation(Instant.now()).build());
      }
    };
  }
}
