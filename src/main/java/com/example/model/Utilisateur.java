package com.example.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 2, max = 50)
    @Column(nullable = false)
    private String nom;

    @NotBlank
    @Size(min = 2, max = 50)
    @Column(nullable = false)
    private String prenom;

    @NotBlank
    @Email
    @Column(unique = true, nullable = false)
    private String email;

    @Past
    private LocalDate dateNaissance;

    @Pattern(regexp = "^\\+?[0-9]{10,15}$")
    private String telephone;

    public Utilisateur() {}

    public Utilisateur(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    // getters + setters (identiques à ton code)

    @Override
    public String toString() {
        return nom + " " + prenom;
    }
}