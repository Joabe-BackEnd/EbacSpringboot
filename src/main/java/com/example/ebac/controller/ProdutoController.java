package com.example.ebac.controller;

import com.example.ebac.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private static List<Produto> produtos = new ArrayList<>();
    private static Integer contadorId = 1;

    // 🔹 GET - listar todos
    @GetMapping
    public List<Produto> listar() {
        return produtos;
    }

    // 🔹 GET - buscar por id
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Integer id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    // 🔹 POST - adicionar
    @PostMapping
    public Produto adicionar(@RequestBody Produto produto) {
        produto.setId(contadorId++);
        produtos.add(produto);
        return produto;
    }

    // 🔹 PATCH - atualizar
    @PatchMapping("/{id}")
    public Produto atualizar(@PathVariable Integer id, @RequestBody Produto dados) {
        Produto produto = buscarPorId(id);

        if (dados.getNome() != null) {
            produto.setNome(dados.getNome());
        }

        if (dados.getPreco() != null) {
            produto.setPreco(dados.getPreco());
        }

        return produto;
    }

    // 🔹 DELETE - remover
    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Integer id) {
        Produto produto = buscarPorId(id);
        produtos.remove(produto);
        return "Produto removido com sucesso!";
    }
}