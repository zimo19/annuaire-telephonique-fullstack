package org.monentreprise.controller;

import org.monentreprise.model.Utilisateur;
import org.monentreprise.repository.UtilisateurRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    private final UtilisateurRepository utilisateurRepository;

    public TestController(UtilisateurRepository utilisateurRepository){
        this.utilisateurRepository = utilisateurRepository;
    }

    @GetMapping("/test")
    public String testDatabase(){

        Utilisateur u = new Utilisateur("apprendreac", "apprendreac@test.com", "1234");
        utilisateurRepository.save(u);

        return "Utilisateur sauvegardé avec id:" + u.getId();
    }
}
