package com.projet.e_commerce.RestController;

import com.projet.e_commerce.Entity.Contact;
import com.projet.e_commerce.Repository.ContactRepository;
import com.projet.e_commerce.Service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("*") //nesthakha ll front pore l ang 4200
@RequestMapping(value ="/contact")
public class ContactRestController {
    @Autowired
    ContactRepository contactRepository;
    @Autowired
    ContactService contactService;
    @RequestMapping(method = RequestMethod.POST )
    public Contact AjouterContact (@RequestBody Contact contact){

        return contactService.ajouterContact(contact);

    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE )

    public void suppContact(@PathVariable("id") Long id){
        contactService.supprimerContact(id);

    }
    @RequestMapping(method = RequestMethod.GET )
    public List<Contact> afficherContact(){
        return contactService.AfficherContact();

    }


    @RequestMapping(value = "/{id}" , method = RequestMethod.GET)
    public Optional<Contact> getContactById(@PathVariable("id") Long id){

        Optional<Contact> contact = contactService.AfficherContactById(id);
        return contact;
    }

}
