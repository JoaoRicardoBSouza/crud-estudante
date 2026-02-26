package com.bs.school.services;


import com.bs.school.model.AlunoModel;
import com.bs.school.repositories.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public AlunoModel criarAluno(AlunoModel alunoModel){
        return alunoRepository.save(alunoModel);
    }

    public List<AlunoModel> findAll(){
        return alunoRepository.findAll();
    }

    public Optional<AlunoModel> findId(Long id){
        return alunoRepository.findById(id);
    }

    public void deletarAluno(Long id){
        alunoRepository.deleteById(id);
    }

}
