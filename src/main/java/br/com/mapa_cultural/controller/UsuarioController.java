package br.com.mapa_cultural.controller;

import br.com.mapa_cultural.database.model.Usuario;
import br.com.mapa_cultural.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service){
        this.service = service;
    }

    @PostMapping
    public String cadastrar(@RequestBody Usuario usuario){
        service.salvar(usuario);
        return "Usuário cadastrado com sucesso!";
    }
}
