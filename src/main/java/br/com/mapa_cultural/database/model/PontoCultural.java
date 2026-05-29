package br.com.mapa_cultural.database.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="pontos_culturais")
@Data
public class PontoCultural {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )
    private Long id;

    private String nome;

    @Column(length=2000)
    private String descricao;

    private Double lat;

    private Double lng;

}