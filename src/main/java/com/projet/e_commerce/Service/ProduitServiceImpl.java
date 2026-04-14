package com.projet.e_commerce.Service;

import com.projet.e_commerce.Entity.Produit;
import com.projet.e_commerce.Repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public  class ProduitServiceImpl implements ProduitService{
    @Autowired
    ProduitRepository produitRepository;
    @Override
    public Produit ajouterProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public Produit modifierProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public void supprimerProduit(Long id) {
        produitRepository.deleteById(id);

    }

    @Override
    public List<Produit> AfficherProduit() {
        return produitRepository.findAll();
    }

    @Override
    public Optional<Produit> AfficherProduitById(Long id) {
        return produitRepository.findById(id);
    }

    @Override
    public Optional<Produit> GetProduitById(Long idProduit) {
        return produitRepository.findById(idProduit);
    }
}
