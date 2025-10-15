package br.com.esg.cidades.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.esg.cidades.domain.City;

public interface CityRepository extends JpaRepository<City, Long> {}
