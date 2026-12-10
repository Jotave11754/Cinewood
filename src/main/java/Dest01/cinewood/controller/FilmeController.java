package Dest01.cinewood.controller;

import Dest01.cinewood.entities.Filme;
import Dest01.cinewood.repository.FilmeRepository;
import Dest01.cinewood.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    Dest01.cinewood.repository.FilmeRepository repository;

    @GetMapping
    public List<Filme> mostrar() {
        return repository.findAll();
    }

    @PostMapping
    public Filme criar(@RequestBody Filme filme) {
        return repository.save(filme);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable int id) {
        repository.deleteById(id);
        return "Deletado com sucesso!";
    }

    @PutMapping("/{id}")
    public Filme alterar(@PathVariable int id, @RequestBody Filme f) {
        Filme filme = repository.getReferenceById(id);
        filme.setTitulo(f.getTitulo());
        filme.setDiretor(f.getDiretor());
        filme.setGenero(f.getGenero());
        filme.setDuracao(f.getDuracao());
        filme.setValorIngresso(f.getValorIngresso());
        return repository.save(filme);
    }
}