/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package com.jakartamissionudbl.missionjakarta.business;

import com.jakartamissionudbl.missionjakarta.entities.Lieu;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
@LocalBean
public class LieuEntrepriseBean {

    @PersistenceContext
    private EntityManager em;

    // Ajouter un nouveau lieu
    @Transactional
    public void ajouterLieuEntreprise(String nom, String description, double latitude, double longitude) {
        Lieu lieu = new Lieu(nom, description, latitude, longitude);
        em.persist(lieu);
    }

    // Lister tous les lieux
    public List<Lieu> listerTousLesLieux() {
        return em.createQuery("SELECT l FROM Lieu l", Lieu.class).getResultList();
    }

    // Supprimer un lieu
    @Transactional
    public void supprimerLieuEntreprise(Lieu lieu) {
        if (lieu != null) {
            Lieu l = em.find(Lieu.class, lieu.getId());
            if (l != null) {
                em.remove(l);
            }
        }
    }

    // Modifier un lieu
    @Transactional
    public void modifierLieuEntreprise(Lieu lieu) {
        if (lieu != null) {
            em.merge(lieu);
        }
    }

    // Trouver un lieu par ID (utile si besoin)
    public Lieu trouverLieuParId(int id) {
        return em.find(Lieu.class, id);
    }
}
