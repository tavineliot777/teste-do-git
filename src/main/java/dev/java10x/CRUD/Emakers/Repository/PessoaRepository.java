package dev.java10x.CRUD.Emakers.Repository;

import dev.java10x.CRUD.Emakers.Model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
