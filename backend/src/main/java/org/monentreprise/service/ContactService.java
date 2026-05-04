package org.monentreprise.service;

import org.monentreprise.model.Contact;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public interface ContactService {

    List<Contact> findAll();
    Optional<Contact> findById(Long id);
    Contact create(Contact contcat);
    Contact update(Long id, Contact contact);
    void delete(Long id);
    List<Contact> searchByNom(String nom);
}
