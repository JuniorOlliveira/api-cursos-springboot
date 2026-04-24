package br.com.projeto.apicurso.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.projeto.apicurso.entity.Curso;
import br.com.projeto.apicurso.repository.CursoRepository;

@RestController
@RequestMapping("/cursos")
public class CursoController {
	
	private final CursoRepository repository;
	
	public CursoController(CursoRepository repository) {
		this.repository = repository;
	}
	
	@GetMapping
	public List<Curso> listar(
		
		@RequestParam(required = false) String name,
		@RequestParam(required = false) String category
		
){
	if (name != null && category != null) {
		return repository.findByNameAndCategory(name, category);
	}
	
	if (name != null) {
		return repository.findByName(name);
	}
	
	if(category != null) {
		return repository.findByCategory(category);
	}
	
	return repository.findAll();
}
	
	
	
	@PostMapping
	public Curso criar(@RequestBody Curso curso) {
		return repository.save(curso);
	}
	
	
	@PutMapping("/{id}")
	public Curso atualizar(@PathVariable UUID id, @RequestBody Curso dados) {
		
			Curso curso = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Curso não encontrado"));
		
		if(dados.getName() !=null) {
			curso.setName(dados.getName());
		
	}
		
		if (dados.getProfessor() !=null) {
			curso.setProfessor(dados.getProfessor());
		}
		
		if (dados.getCategory() !=null) {
			curso.setCategory(dados.getCategory());
		}
		
		curso.setActive(dados.isActive());
		
		return repository.save(curso);
		
	}
	
	@PatchMapping("/{id}/active")
	public Curso toggleActive(@PathVariable UUID id) {
		
		Curso curso = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Curso não Encontrado"));
		curso.setActive(!curso.isActive());
		return repository.save(curso);
	}
	
	@DeleteMapping("/{id}")
	public void deletar(@PathVariable UUID id) {
		Curso curso = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Curso não encontrado"));
		
		repository.delete(curso);
	
	
	}

}
