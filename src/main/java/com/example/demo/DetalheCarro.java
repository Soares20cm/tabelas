package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "detalhe_carro")
public class DetalheCarro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String chassi;

    @OneToOne(mappedBy = "detalhe")
    private Carro carro;

    public DetalheCarro() {}
    public DetalheCarro(String chassi) { this.chassi = chassi; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getChassi() { return chassi; }
    public void setChassi(String chassi) { this.chassi = chassi; }
    public Carro getCarro() { return carro; }
    public void setCarro(Carro carro) { this.carro = carro; }
}
