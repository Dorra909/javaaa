package com.projet.e_commerce.Repository;

import com.projet.e_commerce.Entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact,Long> {
}

