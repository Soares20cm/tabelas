package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner init(MarcaRepository marcaRepository,
                           AcessorioRepository acessorioRepository,
                           DetalheCarroRepository detalheRepository,
                           CarroRepository carroRepository) {
        return args -> {
            // 1. Criar e salvar uma Marca
            Marca marca = new Marca("Toyota");
            marcaRepository.save(marca);

            // 2. Criar um Acessório
            Acessorio acessorio = new Acessorio("Ar Condicionado");
            acessorioRepository.save(acessorio);

            // 3. Criar Detalhes (One-to-One)
            DetalheCarro detalhe = new DetalheCarro("Chassi XYZ123");
            detalheRepository.save(detalhe);

            // 4. Criar o Carro e associar tudo
            Carro carro = new Carro();
            carro.setModelo("Corolla");
            carro.setMarca(marca);
            carro.setDetalhe(detalhe);
            carro.setAcessorios(List.of(acessorio));
            carroRepository.save(carro);

            System.out.println(">>> Carro salvo com sucesso!");
            System.out.println(">>> Total de carros no banco: " + carroRepository.count());
        };
    }
}
