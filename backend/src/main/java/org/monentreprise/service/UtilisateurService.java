package org.monentreprise.service;

import org.monentreprise.model.Utilisateur;
import org.monentreprise.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface UtilisateurService {
    List<Utilisateur> findAll();
    Optional<Utilisateur> findByID(Long id);
    Utilisateur create(Utilisateur u);


}
