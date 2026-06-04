package br.com.infnet.escudodomestre.services;

import br.com.infnet.escudodomestre.model.Ficha;
import br.com.infnet.escudodomestre.model.Mesa;
import br.com.infnet.escudodomestre.repositories.FichaRepository;
import br.com.infnet.escudodomestre.repositories.MesaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FichaService {

    private final FichaRepository fichaRepository;
    private final MesaRepository mesaRepository;

    public FichaService(FichaRepository fichaRepository, MesaRepository mesaRepository) {
        this.fichaRepository = fichaRepository;
        this.mesaRepository = mesaRepository;
    }

    public Ficha cadastrar(Ficha ficha, Long mesaId) {
        ficha.setMesa(encontrarMesa(mesaId));

        return this.fichaRepository.save(ficha);
    }

    public List<Ficha> listarPorMesa(Long mesaId) {
        return encontrarMesa(mesaId).getJogadores();
    }

    public Ficha buscarPorId(Long id) {
        return this.fichaRepository.findById(id)
                .orElseThrow(this::notFound);
    }

    public Ficha atualizar(Long id, Ficha ficha) {
        this.buscarPorId(id);

        return this.fichaRepository.save(ficha);
    }

    public void remover(Long id) {
        this.buscarPorId(id);

        this.fichaRepository.deleteById(id);
    }

    private Mesa encontrarMesa(Long mesaId) {
        return mesaRepository.findById(mesaId)
                .orElseThrow(this::notFound);
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Recurso não encontrado");
    }
}
