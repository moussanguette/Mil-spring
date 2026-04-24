package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity

public class Etudiant {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long id;

	private String prenom;

	private String nom;

	private String dateNaissance;

}
