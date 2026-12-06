package com.projeto.emprestimo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto.emprestimo.model.Equipamento;
import com.projeto.emprestimo.model.TipoEquipamento;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {

    boolean existsByPatrimonio(String patrimonio);
    List<Equipamento> findByTipo(TipoEquipamento tipo);
    List<Equipamento> findByDisponivel(boolean disponivel);
    List<Equipamento> findByAndDisponivel(TipoEquipamento tipo, boolean disponivel);

}

