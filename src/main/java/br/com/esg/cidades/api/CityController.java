package br.com.esg.cidades.api;

import org.springframework.web.bind.annotation.*;
import br.com.esg.cidades.repo.CityRepository;
import br.com.esg.cidades.domain.City;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CityController {
    private final CityRepository repo;
    public CityController(CityRepository repo){ this.repo = repo; }

    @GetMapping("/health")
    public String health(){ return "ok"; }

    @GetMapping("/cities")
    public List<City> all(){ return repo.findAll(); }
}
