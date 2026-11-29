package br.com.lojabaozi.api.repository;

import br.com.lojabaozi.api.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {
}