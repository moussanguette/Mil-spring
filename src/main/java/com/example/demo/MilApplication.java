package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Date;
@SpringBootApplication
public class MilApplication implements CommandLineRunner {
@Autowired
private EtudiantRepository etudiantRepository;

public static void main(String[] args) {
    SpringApplication.run(MilApplication.class, args);
}

@Override
public void run(String... args) throws Exception {
    // Ajout d'étudiants de démonstration
	Etudiant et = new Etudiant( null,"Max1","Dubois",new Date());
    // Sauvegarde des étudiantsss
    etudiantRepository.save(et);
    
    System.out.println("=== Liste des étudiants au démarrage ===");
    etudiantRepository.findAll().forEach(System.out::println);
}
}