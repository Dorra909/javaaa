package com.projet.e_commerce.RestController;

import com.projet.e_commerce.Entity.Commande;
import com.projet.e_commerce.Entity.CommandeReq;
import com.projet.e_commerce.Service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin("*") //nesthakha ll front pore l ang 4200
@RequestMapping(value ="/commande")
public class CommandeRestController {
    @Autowired
    CommandeService commandeService;
    @RequestMapping(method = RequestMethod.POST)
    public Commande ajouterReservation(@RequestBody CommandeReq commandeReq){
        System.out.println("reserverRq"+commandeReq);
        return commandeService.ajouterReservation(commandeReq);
    }
    @RequestMapping("get-all-by-id-Client/{id}")
    public List<Commande> listReservationByClient(@PathVariable Long id){
        return commandeService.GetProduitByClient(id);
    }

    @RequestMapping(method = RequestMethod.GET )
    public List<Commande> afficherCommande(){
        return commandeService.listeReservation();
    }
}
