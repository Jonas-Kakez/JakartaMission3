/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartamissionudbl.missionjakarta.beans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.IOException;

/**
 *
 * @author jeank
 */

@RequestScoped
@Named("navigationController")
public class NavigationBean {
    
    // Navigation vers a_propos.xhtml
    public void voirApropos() {
        try {
            FacesContext.getCurrentInstance().getExternalContext()
                    .redirect("pages/a_propos.xhtml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Navigation vers lieu.xhtml (nouvelle page)
    public void voirLieu() {
        try {
            FacesContext.getCurrentInstance().getExternalContext()
                    .redirect("lieux/lieu.xhtml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}