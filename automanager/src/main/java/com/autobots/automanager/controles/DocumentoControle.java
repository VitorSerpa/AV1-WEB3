package com.autobots.automanager.controles;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entidades.Documento;
import com.autobots.automanager.repositorios.DocumentoRepositorio;

@RestController
@RequestMapping("/documento")
public class DocumentoControle {

    @Autowired
    private DocumentoRepositorio repositorio;

    @GetMapping("/documentos")
    public List<Documento> obterDocumentos() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Documento obterDocumento(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping("/cadastrar")
    public void cadastrarDocumento(@RequestBody Documento documento) {
        repositorio.save(documento);
    }

    @PutMapping("/atualizar")
    public void atualizarDocumento(@RequestBody Documento documento) {
        repositorio.save(documento);
    }

    @DeleteMapping("/excluir")
    public void excluirDocumento(@RequestBody Documento documento) {
        repositorio.delete(documento);
    }
}