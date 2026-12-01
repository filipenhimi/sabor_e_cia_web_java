package br.com.saborecia.cardapio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.saborecia.cardapio.model.Prato;

public interface PratoRepository extends JpaRepository<Prato, Long> {

    List<Prato> findAllByOrderByNomeAsc();

    boolean existsByNomeIgnoreCase(String nome);

    boolean existsByNomeIgnoreCaseAndIdNot(String nome, Long id);
}
