package org.monentreprise.dto;

public class ContactDTO {

    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String poste;
    private String direction;
    private String bureau;
    private Long utilisateurId;

    public ContactDTO(String nom, String prenom, String telephone, String email, String poste, String direction, String bureau, Long utilisateurId) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.poste = poste;
        this.direction = direction;
        this.bureau = bureau;
        this.utilisateurId = utilisateurId;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public String getPoste() {
        return poste;
    }

    public String getDirection() {
        return direction;
    }

    public String getBureau() {
        return bureau;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPoste(String intitulePoste) {
        this.poste = poste;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public void setBureau(String bureau) {
        this.bureau = bureau;
    }

    public void setUtilisateurId(Long utilisateur) {
        this.utilisateurId = utilisateurId;
    }
}
