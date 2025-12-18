/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package com.jakartamissionudbl.missionjakarta.beans;

import com.jakartamissionudbl.missionjakarta.business.UtilisateurEntrepriseBean;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Named("utilisateurBean")
@RequestScoped
public class UtilisateurBean {

    // =========================
    // Injection du Bean métier
    // =========================
    @Inject
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;

    // =========================
    // Attributs + validations
    // =========================
    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Size(min = 3, max = 50, message = "Le nom d'utilisateur doit avoir entre 3 et 50 caractères")
    private String username;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
    @Pattern(
        regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$",
        message = "Le mot de passe doit contenir au moins une majuscule, un chiffre et un caractère spécial"
    )
    private String password;

    @NotBlank(message = "Veuillez confirmer votre mot de passe")
    private String confirmPassword;

    private String description;

    // =========================
    // Getters et Setters
    // =========================
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // =========================
    // Méthode Ajouter Utilisateur
    // =========================
    public void ajouterUtilisateur() {
        FacesContext context = FacesContext.getCurrentInstance();

        // Vérification des mots de passe
        if (!password.equals(confirmPassword)) {
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Les mots de passe ne correspondent pas", null));
            return;
        }

        // Vérification si username ou email existe déjà
        if (utilisateurEntrepriseBean.trouverUtilisateurParUsernameOuEmail(username, email) != null) {
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Ce nom d'utilisateur et cette adresse existent mail déjà.", null));
            return;
        }

        try {
            // Ajout via la couche métier (hachage inclus)
            utilisateurEntrepriseBean.ajouterUtilisateurEntreprise(username, email, password, description);

            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Utilisateur ajouté avec succès", null));

            // Réinitialisation des champs
            username = "";
            email = "";
            password = "";
            confirmPassword = "";
            description = "";

        } catch (Exception e) {
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Erreur technique lors de l'ajout de l'utilisateur", null));
        }
    }
}
