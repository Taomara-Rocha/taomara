package com.projeto.emprestimo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.projeto.emprestimo.model.Recado;
import com.projeto.emprestimo.repository.RecadoRepository;

@Service
public class RecadoService {

    private final RecadoRepository repository;

    public RecadoService(RecadoRepository repository) {
        this.repository = repository;
    }
    
    public List<Recado> listar() {
        return repository.findAll();
    }

    public Recado cadastrar(Recado recado) {
        return repository.save(recado);
    }
}
