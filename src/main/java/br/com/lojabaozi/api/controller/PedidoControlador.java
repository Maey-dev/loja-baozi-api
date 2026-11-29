package br.com.lojabaozi.api.controller;

import br.com.lojabaozi.api.model.Cliente;
import br.com.lojabaozi.api.model.Produto;
import br.com.lojabaozi.api.model.Pedido;
import br.com.lojabaozi.api.repository.ClienteRepositorio;
import br.com.lojabaozi.api.repository.ProdutoRepositorio;
import br.com.lojabaozi.api.repository.PedidoRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoControlador {

    private final PedidoRepositorio repositorio;
    private final ClienteRepositorio clienteRepositorio;
    private final ProdutoRepositorio produtoRepositorio;

    public PedidoControlador(
            PedidoRepositorio repositorio,
            ClienteRepositorio clienteRepositorio,
            ProdutoRepositorio produtoRepositorio
    ) {
        this.repositorio = repositorio;
        this.clienteRepositorio = clienteRepositorio;
        this.produtoRepositorio = produtoRepositorio;
    }

    @PostMapping
    public ResponseEntity<Pedido> cadastrar(@RequestBody Pedido pedido) {
        if (pedido.getCliente() == null ||
                pedido.getCliente().getId() == null ||
                pedido.getProduto() == null ||
                pedido.getProduto().getId() == null ||
                pedido.getQuantidade() == null ||
                pedido.getQuantidade() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        Cliente cliente = clienteRepositorio
                .findById(pedido.getCliente().getId())
                .orElse(null);

        Produto produto = produtoRepositorio
                .findById(pedido.getProduto().getId())
                .orElse(null);

        if (cliente == null || produto == null) {
            return ResponseEntity.notFound().build();
        }

        pedido.setId(null);
        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        Pedido pedidoCadastrado = repositorio.save(pedido);

        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoCadastrado);
    }

    @GetMapping
    public List<Pedido> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!repositorio.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repositorio.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}