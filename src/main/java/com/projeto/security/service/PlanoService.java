package com.projeto.security.service;

import com.projeto.security.DTOS.PlanoDTO;
import com.projeto.security.entities.Plano;
import com.projeto.security.exception.PlanoNaoEncontradoException;
import com.projeto.security.repositories.PlanoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PlanoService {
    @Autowired
    private PlanoRepository repository;

    public PlanoDTO createPlan(PlanoDTO dados){
        Plano plano = new Plano();
        BeanUtils.copyProperties(dados, plano);
        repository.save(plano);
        return dados;
    }

    public PlanoDTO putPlan(UUID id, PlanoDTO dados){
        Plano plano = repository.findById(id).orElseThrow(()->new PlanoNaoEncontradoException("Plano não encontrado!"));
        BeanUtils.copyProperties(dados, plano);
        repository.save(plano);
        return dados;
    }

    public void deletePlan(UUID id){
        Plano plano = repository.findById(id).orElseThrow(()-> new PlanoNaoEncontradoException("Plano não encontrado!"));
        repository.delete(plano);
    }

    public List<PlanoDTO> getPlano(){
        return repository.findAll().stream().map((plano)-> new PlanoDTO(plano.getNome(), plano.getDescricao(), plano.getPreco(), plano.getIntervaloCobranca()))
                .collect(Collectors.toList());
    }
}
