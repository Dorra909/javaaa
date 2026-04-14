package com.projet.e_commerce.RestController;
import com.projet.e_commerce.Entity.Produit;
import com.projet.e_commerce.Service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("*") //nesthakha ll front pore l ang 4200
@RequestMapping(value ="/Produit")
public class ProduitRestController {

    @Autowired
    ProduitService produitService;
    @RequestMapping(method = RequestMethod.POST )
    public Produit AjouterProduit (@RequestBody Produit produit){

        return produitService.ajouterProduit(produit);

    }

    @RequestMapping(value = "/{id}" ,method = RequestMethod.PUT)
    public Produit  modifierProduit(@PathVariable("id")Long id, @RequestBody Produit produit){

        Produit newProduit = produitService.modifierProduit(produit);
        return newProduit;
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE )

    public void suppProduit(@PathVariable("id") Long id){
        produitService.supprimerProduit(id);

    }
    @RequestMapping(method = RequestMethod.GET )
    public List<Produit> afficherProduit(){
        return produitService.AfficherProduit();

    }


    @RequestMapping(value = "/{id}" , method = RequestMethod.GET)
    public Optional<Produit> getProduittById(@PathVariable("id") Long id){

        Optional<Produit> produit = produitService.AfficherProduitById(id);
        return produit;
    }

}
