package br.com.infnet.escudodomestre.repositories;

import br.com.infnet.escudodomestre.model.Ficha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FichaRepository extends JpaRepository<Ficha, Long> {
}
