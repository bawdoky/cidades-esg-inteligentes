package br.com.esg.cidades.domain;

import jakarta.persistence.*;

@Entity
public class City {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String state;
    private Integer esgScore;

    public City() {}
    public City(String name, String state, Integer esgScore) {
        this.name = name; this.state = state; this.esgScore = esgScore;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getState() { return state; }
    public Integer getEsgScore() { return esgScore; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setState(String state) { this.state = state; }
    public void setEsgScore(Integer esgScore) { this.esgScore = esgScore; }
}
