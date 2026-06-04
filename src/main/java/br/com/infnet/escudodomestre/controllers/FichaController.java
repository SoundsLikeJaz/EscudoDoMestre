package br.com.infnet.escudodomestre.controllers;

import br.com.infnet.escudodomestre.model.Ficha;
import br.com.infnet.escudodomestre.services.FichaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fichas")
@CrossOrigin(origins = "http://localhost:5173")
public class FichaController {

    private final FichaService fichaService;

    public FichaController(FichaService fichaService) {
        this.fichaService = fichaService;
    }

    @PostMapping("/{mesaId}")
    public ResponseEntity<Ficha> criarFicha(@RequestBody Ficha ficha, @PathVariable Long mesaId) {
        return ResponseEntity.ok(fichaService.cadastrar(ficha, mesaId));
    }

    @GetMapping("/mesa/{mesaId}")
    public ResponseEntity<List<Ficha>> listarFichasPorMesa(@PathVariable Long mesaId) {
        return ResponseEntity.ok(fichaService.listarPorMesa(mesaId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ficha> buscarFichaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(fichaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ficha> atualizarFicha(@PathVariable Long id, @RequestBody Ficha ficha) {
        return ResponseEntity.ok(fichaService.atualizar(id, ficha));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
        this.fichaService.remover(id);

        return ResponseEntity.noContent().build();
    }
}
