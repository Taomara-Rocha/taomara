package com.projeto.emprestimo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.emprestimo.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
