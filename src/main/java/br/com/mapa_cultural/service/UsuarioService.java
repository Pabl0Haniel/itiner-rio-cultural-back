package br.com.mapa_cultural.service;

import br.com.mapa_cultural.database.model.Usuario;
import br.com.mapa_cultural.database.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){
        this.repository = repository;
    }

    public Usuario salvar(Usuario usuario){
        return repository.save(usuario);
    }
}
