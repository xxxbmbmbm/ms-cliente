package com.pub.cliente.config;

import com.pub.cliente.model.Cliente;
import com.pub.cliente.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor

public class DataInitializer implements CommandLineRunner {

    private final ClienteRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            log.info(">>> Clientes cargados. Omite la inicializacion. <<<");
            return;
        }
        log.info(">>> Cargando clientes iniciales. <<<");
        repository.save(new Cliente(null, "Marina", "Escobar", "18784246-9", "+56912345678", "ma.escobar@gmail.com", null));
        repository.save(new Cliente(null, "Maximiliano", "Reyes", "21754276-K", "+56987654321", "maxkings@hotmail.com", null));
        repository.save(new Cliente(null, "Keznit", "Deus", "10777999-1", "+56929401600", "keznitdeus@envy.com", null));
        repository.save(new Cliente(null, "Peka", "Parra", "28327666-9", "+56987235746", "peka.pa@hotmail.cl", null));
        repository.save(new Cliente(null, "Damaris", "Poblete", "20996782-4", "+56923155847", "damanutri@upla.cl", null));
        repository.save(new Cliente(null, "Krystel", "Pinilla", "21998334-K", "+56919284037", "kpflowers@gmail.com", null));
        repository.save(new Cliente(null, "Josafat", "Mencia", "25213246-6", "+56928306593", "jos.mencia@duocuc.cl", null));
        repository.save(new Cliente(null, "Felipe", "Vilches", "27997263-2", "+56918276345", "fe.vilchesa@duocuc.cl", null));
        repository.save(new Cliente(null, "Paula", "Valdebenito", "14544982-K", "+56969420561", "pauvluna@gmail.com", null));
        repository.save(new Cliente(null, "Jesus", "Cristo", "00000000-1", "+56919823748", "jesus_cristo@pucv.cl", null));
    }

}
