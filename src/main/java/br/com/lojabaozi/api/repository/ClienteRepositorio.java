package br.com.lojabaozi.api.repository;

import br.com.lojabaozi.api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
}