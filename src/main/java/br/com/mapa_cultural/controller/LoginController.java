package br.com.mapa_cultural.controller;

import br.com.mapa_cultural.database.model.Usuario;
import br.com.mapa_cultural.database.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class LoginController {
    private final UsuarioRepository repository;

    public LoginController(UsuarioRepository repository){
        this.repository = repository;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Usuario usuario){

        Usuario user = repository.findByEmail(usuario.getEmail());

        if(user != null && user.getSenha().equals((usuario.getSenha()))){
            return ResponseEntity.ok("Login OK");
        }

        return ResponseEntity.status(401).body("Erro");
    }
}
