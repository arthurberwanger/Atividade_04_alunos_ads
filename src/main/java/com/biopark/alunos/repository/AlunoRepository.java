package com.biopark.alunos.repository;

import com.biopark.alunos.model.Aluno;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AlunoRepository {

    private final Map<Long, Aluno> alunos = new LinkedHashMap<>();
    private Long nextId = 1L;

    public Aluno save(Aluno aluno) {
        if (aluno.getId() == null) {
            aluno.setId(nextId++);
        }

        alunos.put(aluno.getId(), aluno);
        return aluno;
    }

    public List<Aluno> findAll() {
        return new ArrayList<>(alunos.values());
    }

    public Optional<Aluno> findById(Long id) {
        return Optional.ofNullable(alunos.get(id));
    }

    public void deleteById(Long id) {
        alunos.remove(id);
    }
}
