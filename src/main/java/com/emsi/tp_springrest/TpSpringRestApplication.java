package com.emsi.tp_springrest;


import com.emsi.tp_springrest.Enums.Genre;
import com.emsi.tp_springrest.Model.Etudiant;
import com.emsi.tp_springrest.Repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
public class TpSpringRestApplication implements CommandLineRunner {

        public static void main(String[] args) {
            SpringApplication.run(TpSpringRestApplication.class, args);
        }
        @Autowired
        EtudiantRepository etudiantRepository;
        @Override
        public void run(String... args) throws Exception {
            Etudiant et1=Etudiant.builder()
                    .nom("Adnani")
                    .prenom("Morad")
                    .genre(Genre.Homme)
                    .build();
            etudiantRepository.save(et1);

        }
    }

