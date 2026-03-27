package com.autobots.automanager.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entidades.Telefone;
import com.autobots.automanager.repositorios.TelefoneRepositorio;

@RestController
@RequestMapping("/telefone")
public class TelefoneController {

    @Autowired
    private TelefoneRepositorio repositorio;

    @GetMapping("/todos")
    public List<Telefone> obterTelefones() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Telefone obterTelefone(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping("/cadastrar")
    public void cadastrarTelefone(@RequestBody Telefone telefone) {
        repositorio.save(telefone);
    }

    @PutMapping("/atualizar")
    public void atualizarTelefone(@RequestBody Telefone telefone) {
        repositorio.save(telefone);
    }

    @DeleteMapping("/excluir")
    public void excluirTelefone(@RequestBody Telefone telefone) {
        repositorio.delete(telefone);
    }
}