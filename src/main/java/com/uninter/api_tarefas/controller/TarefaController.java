package com.uninter.api_tarefas.controller;

import com.uninter.api_tarefas.model.Tarefa;
import com.uninter.api_tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
	
	@Autowired
	private TarefaRepository tarefaRepository;
	
	@PostMapping
	public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa novaTarefa) {
		Tarefa tarefaSalva = tarefaRepository.save(novaTarefa);
		return new ResponseEntity<>(tarefaSalva, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Tarefa>> listarTarefas() {
		List<Tarefa> tarefas = tarefaRepository.findAll();
		return new ResponseEntity<>(tarefas, HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa detalhesTarefa) {
		Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);
		
		if (tarefaOptional.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		Tarefa tarefaExistente = tarefaOptional.get();
		tarefaExistente.setNome(detalhesTarefa.getNome());
		tarefaExistente.setDataEntrega(detalhesTarefa.getDataEntrega());
		tarefaExistente.setResponsavel(detalhesTarefa.getResponsavel());
		
		final Tarefa tarefaAtualizada = tarefaRepository.save(tarefaExistente);
		return new ResponseEntity<>(tarefaAtualizada, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluirTarefa(@PathVariable Long id) {
		
		if (!tarefaRepository.existsById(id)) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		tarefaRepository.deleteById(id);
		
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
}
