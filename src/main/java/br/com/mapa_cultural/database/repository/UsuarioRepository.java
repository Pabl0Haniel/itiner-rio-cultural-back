package br.com.mapa_cultural.database.repository;

import br.com.mapa_cultural.database.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    Usuario findByEmail(String email);

}
