package com.projeto.emprestimo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projeto.emprestimo.model.Tarefa;
import com.projeto.emprestimo.repository.TarefaRepository;

@Service
public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public List<Tarefa> listar() {
        return repository.findAll();
    }

    public Tarefa cadastrar(Tarefa tarefa) {
        return repository.save(tarefa);
    }
}

