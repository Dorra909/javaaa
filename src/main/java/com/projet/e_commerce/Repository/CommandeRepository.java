package com.projet.e_commerce.Repository;

import com.projet.e_commerce.Entity.Commande;
import com.projet.e_commerce.Entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande,Long> {
    List<Commande> findByClientId(Long id);

}
