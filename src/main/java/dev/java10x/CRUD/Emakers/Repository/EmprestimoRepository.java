package dev.java10x.CRUD.Emakers.Repository;

import dev.java10x.CRUD.Emakers.Model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
