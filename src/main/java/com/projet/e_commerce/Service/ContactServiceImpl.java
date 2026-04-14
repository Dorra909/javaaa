package com.projet.e_commerce.Service;
import com.projet.e_commerce.Entity.Contact;
import com.projet.e_commerce.Repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ContactServiceImpl implements ContactService {
    @Autowired
    ContactRepository contactRepository;
    @Override
    public Contact ajouterContact(Contact contact) {

        return contactRepository.save(contact);
    }

    @Override
    public void supprimerContact(Long id) {
        contactRepository.deleteById(id);

    }

    @Override
    public List<Contact> AfficherContact() {
        return contactRepository.findAll();
    }

    @Override
    public Optional<Contact> AfficherContactById(Long id) {
        return contactRepository.findById(id);
    }
}
