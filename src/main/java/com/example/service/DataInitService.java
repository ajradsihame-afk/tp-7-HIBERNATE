package com.example.service;

import com.example.model.Auteur;
import com.example.model.Categorie;
import com.example.model.Livre;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.util.Arrays;
import java.util.List;

public class DataInitService {

    private final EntityManagerFactory emf;

    public DataInitService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void initData() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            // Création des catégories
            Categorie roman = new Categorie("Roman", "Œuvres de fiction narrative");
            Categorie scienceFiction = new Categorie("Science-Fiction", "Œuvres spéculatives basées sur des innovations scientifiques");
            Categorie fantasy = new Categorie("Fantasy", "Œuvres mettant en scène un univers imaginaire");
            Categorie policier = new Categorie("Policier", "Œuvres centrées sur la résolution d'une enquête");
            Categorie biographie = new Categorie("Biographie", "Récits de vie de personnalités");

            em.persist(roman);
            em.persist(scienceFiction);
            em.persist(fantasy);
            em.persist(policier);
            em.persist(biographie);

            // Création des auteurs et de leurs livres
            Auteur auteur1 = new Auteur("Hugo", "Victor", "victor.hugo@example.com");
            Livre livre1 = new Livre("Les Misérables", 1862, "9782253096344");
            livre1.setResume("L'histoire de Jean Valjean, un ancien forçat qui tente de se racheter.");
            livre1.addCategorie(roman);

            Livre livre2 = new Livre("Notre-Dame de Paris", 1831, "9782253096337");
            livre2.setResume("L'histoire de Quasimodo, le sonneur de cloches bossu de Notre-Dame.");
            livre2.addCategorie(roman);

            auteur1.addLivre(livre1);
            auteur1.addLivre(livre2);

            Auteur auteur2 = new Auteur("Ajrad", "Sihame", "ajradsihame@example.com");
            Livre livre3 = new Livre("le pauvre", 1951, "97820704157");
            livre3.setResume("le pauvre est aussi un homme faut le respecter");
            livre3.addCategorie(scienceFiction);

            Livre livre4 = new Livre("le riche", 1950, "97822900520");
            livre4.setResume("faut jamais oublier les origines");
            livre4.addCategorie(scienceFiction);

            auteur2.addLivre(livre3);
            auteur2.addLivre(livre4);

            Auteur auteur3 = new Auteur("Malak", "Oubaha", "oubahamalak@example.com");
            Livre livre5 = new Livre("les freres", 1954, "9770612888");
            livre5.setResume("L'épopée de Frodon Sacquet pour détruire l'Anneau Unique.");
            livre5.addCategorie(fantasy);

            Livre livre6 = new Livre("L'HOMME", 1937, "975134156");
            livre6.setResume("LHOMME COMME ETRE VIVANT");
            livre6.addCategorie(fantasy);

            auteur3.addLivre(livre5);
            auteur3.addLivre(livre6);

            Auteur auteur4 = new Auteur("ChristiNA", "POELE", "poelechristie@example.com");
            for (int i = 1; i <= 20; i++) {
                Livre livre = new Livre("Mystère " + i, 1920 + i, "978020000000" + i);
                livre.setResume("Un mystère à résoudre par Hercule Poirot ou Miss Marple.");
                livre.addCategorie(policier);
                auteur4.addLivre(livre);
            }

            em.persist(auteur1);
            em.persist(auteur2);
            em.persist(auteur3);
            em.persist(auteur4);

            em.getTransaction().commit();
            System.out.println("Données initialisées avec succès !");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Auteur> getAuteurs() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT a FROM Auteur a", Auteur.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Categorie> getCategories() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categorie c", Categorie.class).getResultList();
        } finally {
            em.close();
        }
    }
}