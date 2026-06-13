package com.example.demo;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "carro")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;
    private int ano;

    // Many carros -> One marca (coluna marca_id em carro)
    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    // One carro -> One detalhe (coluna detalhe_id em carro)
    @OneToOne
    @JoinColumn(name = "detalhe_id")
    private DetalheCarro detalhe;

    // Many carros <-> Many acessorios (tabela intermediária carro_acessorio)
    @ManyToMany
    @JoinTable(
        name = "carro_acessorio",
        joinColumns = @JoinColumn(name = "carro_id"),
        inverseJoinColumns = @JoinColumn(name = "acessorio_id")
    )
    private List<Acessorio> acessorios;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }
    public DetalheCarro getDetalhe() { return detalhe; }
    public void setDetalhe(DetalheCarro detalhe) { this.detalhe = detalhe; }
    public List<Acessorio> getAcessorios() { return acessorios; }
    public void setAcessorios(List<Acessorio> acessorios) { this.acessorios = acessorios; }
}
