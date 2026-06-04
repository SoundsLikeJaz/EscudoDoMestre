package br.com.infnet.escudodomestre.controllers;

import br.com.infnet.escudodomestre.model.Mesa;
import br.com.infnet.escudodomestre.services.MesaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mesas")
@CrossOrigin(origins = "http://localhost:5173")
public class MesaController {

    private final MesaService mesaService;

    public MesaController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    @PostMapping("/")
    public ResponseEntity<Mesa> criarMesa(@RequestBody Mesa mesa) {
        return ResponseEntity.ok(mesaService.criar(mesa));
    }

    @GetMapping("/")
    public ResponseEntity<List<Mesa>> listarMesas() {
        return ResponseEntity.ok(mesaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mesa> buscarMesaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mesaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mesa> atualizarMesa(@PathVariable Long id, @RequestBody Mesa mesa) {
        return ResponseEntity.ok(mesaService.atualizar(id, mesa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMesa(@PathVariable Long id) {
        this.mesaService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
