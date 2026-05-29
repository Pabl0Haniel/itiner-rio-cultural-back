package br.com.mapa_cultural.database.repository;

import br.com.mapa_cultural.database.model.PontoCultural;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PontoRepository
        extends JpaRepository<
                PontoCultural,
                Long> {

}
