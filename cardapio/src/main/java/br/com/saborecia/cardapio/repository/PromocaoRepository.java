package br.com.saborecia.cardapio.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.saborecia.cardapio.model.Promocao;

/**
 * CAMADA DE PERSISTÊNCIA - Acesso aos dados das promoções.
 */
public interface PromocaoRepository extends JpaRepository<Promocao, Long> {

    List<Promocao> findAllByOrderByDataInicioDescIdDesc();

    // Promoções vigentes em uma data: início <= data e término >= data
    List<Promocao> findByDataInicioLessThanEqualAndDataFimGreaterThanEqual(LocalDate inicio, LocalDate fim);
}
