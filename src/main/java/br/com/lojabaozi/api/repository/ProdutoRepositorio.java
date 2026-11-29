package br.com.lojabaozi.api.repository;

import br.com.lojabaozi.api.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepositorio extends JpaRepository<Produto, Long> {
}