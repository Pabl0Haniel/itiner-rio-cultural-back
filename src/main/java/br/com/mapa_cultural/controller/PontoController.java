package br.com.mapa_cultural.controller;

import br.com.mapa_cultural.database.model.PontoCultural;
import br.com.mapa_cultural.service.PontoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/pontos")
@CrossOrigin(
        origins = {
                "http://127.0.0.1:5500",
                "http://localhost:5500"
        }
)
@RequiredArgsConstructor
public class PontoController {

    private final
    PontoService service;

    @PostMapping
    public String cadastrar(

            @RequestParam String nome,

            @RequestParam String descricao,

            @RequestParam Double lat,

            @RequestParam Double lng,

            @RequestParam(
                    required=false
            )
            MultipartFile[] fotos

    ){

        PontoCultural ponto =
                new PontoCultural();

        ponto.setNome(nome);

        ponto.setDescricao(
                descricao
        );

        ponto.setLat(lat);

        ponto.setLng(lng);

        service.salvar(
                ponto
        );

        return "Ponto enviado!";
    }

    @GetMapping
    public List<PontoCultural> listar(){

        return service.listar();

    }

}
