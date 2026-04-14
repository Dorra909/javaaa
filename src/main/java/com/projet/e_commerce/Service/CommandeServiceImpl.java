package com.projet.e_commerce.Service;
import com.projet.e_commerce.Entity.Client;
import com.projet.e_commerce.Entity.Commande;
import com.projet.e_commerce.Entity.CommandeReq;
import com.projet.e_commerce.Entity.Produit;
import com.projet.e_commerce.Repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CommandeServiceImpl implements CommandeService {
    @Autowired
    ProduitService produitService;
    @Autowired
    ClientService clientService;
    @Autowired
    CommandeRepository commandeRepository;
    @Override
    public Commande ajouterReservation(CommandeReq commandeReq) {
        Optional<Produit> produit = produitService.GetProduitById(commandeReq.getIdProduit());
        Optional<Client> client = clientService.GetClientById(commandeReq.getIdClient());

        if (produit.isPresent() && client.isPresent()) {
            Commande reservation = new Commande();
            reservation.setProduit(produit.get());
            reservation.setClient(client.get());

            return commandeRepository.save(reservation);
        }
        else
        {
            return null;
        }
    }

    @Override
    public List<Commande> listeReservation() {
        return commandeRepository.findAll();
    }

    @Override
    public List<Commande> GetProduitByClient(Long id) {
        return commandeRepository.findByClientId(id);
    }

}
