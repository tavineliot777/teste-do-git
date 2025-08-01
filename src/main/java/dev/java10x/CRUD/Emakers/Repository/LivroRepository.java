package dev.java10x.CRUD.Emakers.Repository;

import dev.java10x.CRUD.Emakers.Model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
