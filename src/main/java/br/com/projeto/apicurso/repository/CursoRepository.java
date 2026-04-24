package br.com.projeto.apicurso.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.projeto.apicurso.entity.Curso;

public interface CursoRepository extends JpaRepository <Curso, UUID> {
	List<Curso> findByName(String name);

	List<Curso> findByCategory(String category);

	List<Curso> findByNameAndCategory(String name, String category);

}
