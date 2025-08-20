package com.schonsandre.Tarefas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schonsandre.Tarefas.model.Tarefa;
import com.schonsandre.Tarefas.repository.TarefaRepository;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

	@Autowired
	private TarefaRepository tarefaRepository;
	
	@GetMapping
	public List<Tarefa> getAllTarefas() {
		return tarefaRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Tarefa getTarefaById(@PathVariable Long id) {
		return tarefaRepository.findById(id).orElse(null);
	}
	
	@PostMapping
	public Tarefa createTarefa(@RequestBody Tarefa tarefa) {
		return tarefaRepository.save(tarefa);
	}
	
	@PutMapping("/{id}")
	public Tarefa updateTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
		return tarefaRepository.findById(id).map(tarefa -> {
			tarefa.setTitulo(tarefaAtualizada.getTitulo());
			tarefa.setDescricao(tarefaAtualizada.getDescricao());
			tarefa.setConcluida(tarefaAtualizada.isConcluida());
			return tarefaRepository.save(tarefa);
		}).orElse(null);
	}
	
	@DeleteMapping("/{id}")
	public void deleteTarefa(@PathVariable Long id) {
		tarefaRepository.deleteById(id);
	}
}
