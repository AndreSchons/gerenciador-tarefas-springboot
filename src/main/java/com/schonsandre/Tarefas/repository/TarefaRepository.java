package com.schonsandre.Tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.schonsandre.Tarefas.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
