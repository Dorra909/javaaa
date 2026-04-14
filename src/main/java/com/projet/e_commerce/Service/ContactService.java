package com.projet.e_commerce.Service;
import com.projet.e_commerce.Entity.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {
    Contact ajouterContact(Contact contact);
    void supprimerContact(Long id);
    List<Contact> AfficherContact();
    Optional<Contact> AfficherContactById(Long id);
}
