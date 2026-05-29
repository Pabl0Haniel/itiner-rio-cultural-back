package br.com.mapa_cultural.service;

import br.com.mapa_cultural.database.model.PontoCultural;
import br.com.mapa_cultural.database.repository.PontoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PontoService {

    private final
    PontoRepository repository;

    public void salvar(
            PontoCultural ponto
    ){

        repository.save(
                ponto
        );

    }

    public List<PontoCultural> listar(){

        return repository.findAll();

    }

}