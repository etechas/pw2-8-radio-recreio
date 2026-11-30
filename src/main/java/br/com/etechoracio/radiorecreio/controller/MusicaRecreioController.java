package br.com.etechoracio.radiorecreio.controller;

import br.com.etechoracio.radiorecreio.entity.MusicaRecreio;
import br.com.etechoracio.radiorecreio.service.MusicaRecreioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/musicas-recreio")
public class MusicaRecreioController {

    private final MusicaRecreioService service;

    public MusicaRecreioController(MusicaRecreioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MusicaRecreio>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MusicaRecreio> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<MusicaRecreio> cadastrar(@Valid @RequestBody MusicaRecreio musica) {
        MusicaRecreio novaMusica = service.cadastrar(musica);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaMusica);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MusicaRecreio> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody MusicaRecreio musica) {
        return ResponseEntity.ok(service.atualizar(id, musica));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/votar")
    public ResponseEntity<MusicaRecreio> votar(@PathVariable Long id) {
        return ResponseEntity.ok(service.votar(id));
    }
}