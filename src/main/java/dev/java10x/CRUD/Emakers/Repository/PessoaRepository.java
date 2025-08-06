package dev.java10x.CRUD.Emakers.Repository;

import dev.java10x.CRUD.Emakers.Model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {


    Optional<Pessoa> findByUsername(String username);
}
