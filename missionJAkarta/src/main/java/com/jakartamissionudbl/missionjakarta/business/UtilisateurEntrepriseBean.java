package com.jakartamissionudbl.missionjakarta.business;

import com.jakartamissionudbl.missionjakarta.entities.Utilisateur;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

@Stateless
public class UtilisateurEntrepriseBean {

    @PersistenceContext
    private EntityManager em;

    // =========================
    // Ajouter un utilisateur avec mot de passe haché
    // =========================
    @Transactional
    public void ajouterUtilisateurEntreprise(String username, String email, String password, String description) {
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        Utilisateur utilisateur = new Utilisateur(username, email, hashedPassword, description);
        em.persist(utilisateur);
    }

    // =========================
    // Vérifier si username OU email existe déjà
    // =========================
    public Utilisateur trouverUtilisateurParUsernameOuEmail(String username, String email) {
        try {
            return em.createQuery(
                "SELECT u FROM Utilisateur u WHERE u.username = :username OR u.email = :email",
                Utilisateur.class
            )
            .setParameter("username", username)
            .setParameter("email", email)
            .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    // =========================
    // Lister tous les utilisateurs
    // =========================
    public List<Utilisateur> listerTousLesUtilisateurs() {
        return em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class)
                 .getResultList();
    }

    // =========================
    // Supprimer un utilisateur par ID
    // =========================
    @Transactional
    public void supprimerUtilisateur(Long id) {
        Utilisateur utilisateur = em.find(Utilisateur.class, id);
        if (utilisateur != null) {
            em.remove(utilisateur);
        }
    }

    // =========================
    // Trouver utilisateur par ID
    // =========================
    public Utilisateur trouverUtilisateurParId(Long id) {
        return em.find(Utilisateur.class, id);
    }

    // =========================
    // Trouver utilisateur par email
    // =========================
    public Utilisateur trouverUtilisateurParEmail(String email) {
        try {
            return em.createQuery(
                "SELECT u FROM Utilisateur u WHERE u.email = :email",
                Utilisateur.class
            )
            .setParameter("email", email)
            .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    // =========================
    // Vérifier un mot de passe
    // =========================
    public boolean verifierMotDePasse(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }
}
