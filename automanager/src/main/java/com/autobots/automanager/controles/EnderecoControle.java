package com.autobots.automanager.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entidades.Endereco;
import com.autobots.automanager.repositorios.EnderecoRepositorio;

@RestController
@RequestMapping("/endereco")
public class EnderecoControle {

    @Autowired
    private EnderecoRepositorio repositorio;

    @GetMapping("/todos")
    public List<Endereco> obterEnderecos() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Endereco obterEndereco(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping("/cadastrar")
    public void cadastrarEndereco(@RequestBody Endereco endereco) {
        repositorio.save(endereco);
    }

    @PutMapping("/atualizar")
    public void atualizarEndereco(@RequestBody Endereco endereco) {
        repositorio.save(endereco);
    }

    @DeleteMapping("/excluir")
    public void excluirEndereco(@RequestBody Endereco endereco) {
        repositorio.delete(endereco);
    }
}