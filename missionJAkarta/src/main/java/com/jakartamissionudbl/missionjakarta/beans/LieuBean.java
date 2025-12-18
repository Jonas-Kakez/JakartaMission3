/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartamissionudbl.missionjakarta.beans;

import com.jakartamissionudbl.missionjakarta.business.LieuEntrepriseBean;
import com.jakartamissionudbl.missionjakarta.entities.Lieu;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("lieuBean")
@RequestScoped
public class LieuBean implements Serializable {

    private String nom;
    private String description;
    private double longitude;
    private double latitude;

    private Lieu lieuSelectionne; // pour modification

    @Inject
    private LieuEntrepriseBean lieuEntrepriseBean;

    // Getters & Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public Lieu getLieuSelectionne() { return lieuSelectionne; }
    public void setLieuSelectionne(Lieu lieuSelectionne) { this.lieuSelectionne = lieuSelectionne; }

    // Liste des lieux
    public List<Lieu> getLieux() {
        return lieuEntrepriseBean.listerTousLesLieux();
    }

    // Ajouter un lieu
    public String enregistrer() {
        if (nom != null && !nom.isEmpty() && description != null && !description.isEmpty()) {
            lieuEntrepriseBean.ajouterLieuEntreprise(nom, description, latitude, longitude);
            resetChamps();
        }
        return null;
    }

    // Supprimer un lieu
    public String supprimer(Lieu lieu) {
        if (lieu != null) {
            lieuEntrepriseBean.supprimerLieuEntreprise(lieu);
        }
        return null;
    }

    // Préparer la modification
    public String preparerModification(Lieu lieu) {
        if (lieu != null) {
            this.lieuSelectionne = lieu;
            this.nom = lieu.getNom();
            this.description = lieu.getDescription();
            this.latitude = lieu.getLatitude();
            this.longitude = lieu.getLongitude();
        }
        return null;
    }

    // Modifier un lieu
    public String modifier() {
        if (lieuSelectionne != null) {
            lieuSelectionne.setNom(nom);
            lieuSelectionne.setDescription(description);
            lieuSelectionne.setLatitude(latitude);
            lieuSelectionne.setLongitude(longitude);
            lieuEntrepriseBean.modifierLieuEntreprise(lieuSelectionne);
            resetChamps();
        }
        return null;
    }

    // Méthode unique pour le bouton JSF
    public String enregistrerOuModifier() {
        if (lieuSelectionne == null) {
            return enregistrer(); // ajoute un nouveau lieu
        } else {
            return modifier();   // modifie le lieu existant
        }
    }

    // Réinitialiser les champs après ajout ou modification
    private void resetChamps() {
        lieuSelectionne = null;
        nom = "";
        description = "";
        latitude = 0;
        longitude = 0;
    }
}

