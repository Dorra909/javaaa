package com.projet.e_commerce.Service;

import com.projet.e_commerce.Entity.Client;
import com.projet.e_commerce.Entity.Produit;

import java.util.List;
import java.util.Optional;

public interface ProduitService {
  

    Produit ajouterProduit(Produit produit);
    Produit modifierProduit(Produit produit);
    void supprimerProduit(Long id);
    List<Produit> AfficherProduit();
    Optional<Produit> AfficherProduitById(Long id);

    Optional<Produit> GetProduitById(Long idProduit);
}
