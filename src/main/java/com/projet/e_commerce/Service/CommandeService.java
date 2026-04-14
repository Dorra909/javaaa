package com.projet.e_commerce.Service;

import com.projet.e_commerce.Entity.Commande;
import com.projet.e_commerce.Entity.CommandeReq;

import java.util.List;

public interface CommandeService {
    Commande ajouterReservation(CommandeReq commandeReq);
    List<Commande> listeReservation();
    List<Commande>GetProduitByClient(Long id);
}
