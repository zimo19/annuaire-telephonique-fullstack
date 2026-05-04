package org.monentreprise.controller;

import org.monentreprise.dto.ContactDTO;
import org.monentreprise.model.Contact;
import org.monentreprise.model.Utilisateur;
import org.monentreprise.service.ContactService;
import org.monentreprise.service.UtilisateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;
    private final UtilisateurService utilisateurService;

    public ContactController(ContactService contactService, UtilisateurService utilisateurService) {
        this.contactService = contactService;
        this.utilisateurService = utilisateurService;
    }

     @GetMapping
    public List<Contact> all(){
        return contactService.findAll();
     }

     @GetMapping("/{id}")
    public ResponseEntity<Contact> get(@PathVariable Long id) {
         return contactService.findById(id)
                 .map(ResponseEntity::ok)
                 .orElse(ResponseEntity.notFound().build());
     }

     @GetMapping("/search")
    public List<Contact> search(@PathVariable String q){

        return contactService.searchByNom(q);
     }

     @PostMapping("/create")
    public ResponseEntity<Contact> create(@RequestBody ContactDTO dto){
         Utilisateur owner = utilisateurService.findByID(dto.getUtilisateurId())
                 .orElseThrow(() -> new IllegalArgumentException("utilisateur introuvable"));
         Contact c = new Contact();

         c.setNom(dto.getNom());
         c.setPrenom(dto.getPrenom());
         c.setTelephone(dto.getTelephone());
         c.setEmail(dto.getEmail());
         c.setPoste(dto.getPoste());
         c.setBureau(dto.getBureau());
         c.setDirection(dto.getDirection());
         c.setUtilisateur(owner);

         Contact created = contactService.create(c);
        return ResponseEntity.created(URI.create("/api/contacts/"+created.getId())).body(created);
     }

     @PutMapping("/{id}")
    public ResponseEntity<Contact> update(@PathVariable Long id, @RequestBody ContactDTO dto){
        return contactService.findById(id)
                .map(existing ->{
                    existing.setNom(dto.getNom());
                    existing.setPrenom(dto.getPrenom());
                    existing.setTelephone(dto.getTelephone());
                    existing.setEmail(dto.getEmail());
                    existing.setPoste(dto.getPoste());
                    existing.setDirection(dto.getDirection());
                    existing.setBureau(dto.getBureau());

                    if(dto.getUtilisateurId() != null){
                        Utilisateur owner = utilisateurService
                                .findByID(dto.getUtilisateurId())
                                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));
                        existing.setUtilisateur(owner);
                    }
                    return ResponseEntity.ok(contactService.update(id, existing));
                })
                .orElse(ResponseEntity.notFound().build());
     }

     @DeleteMapping({"/{id}"})
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(contactService.findById(id).isEmpty())
            return ResponseEntity.notFound().build();
        contactService.delete(id);
        return ResponseEntity.noContent().build();
     }

}
