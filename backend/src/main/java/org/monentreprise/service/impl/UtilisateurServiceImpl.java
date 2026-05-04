package org.monentreprise.service.impl;

import org.monentreprise.model.Utilisateur;
import org.monentreprise.repository.UtilisateurRepository;
import org.monentreprise.service.UtilisateurService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    private UtilisateurRepository repo;

    public UtilisateurServiceImpl(UtilisateurRepository repo){
        this.repo = repo;
    }
    @Override
    public List<Utilisateur> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Utilisateur> findByID(Long id) {
        return repo.findById(id);
    }

    @Override
    public Utilisateur create(Utilisateur u) {
        if (repo.existsByEmail(u.getEmail())){
            throw new IllegalArgumentException("Email déja utilisé");
        }
        return repo.save(u);
    }
}
