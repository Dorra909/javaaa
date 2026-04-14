package com.projet.e_commerce.Service;
import com.projet.e_commerce.Entity.Client;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Optional;

public interface ClientService {
    ResponseEntity<?> ajouterClient(Client client);//trajaa pls return
    Client modifierClient(Client client);
    void supprimerClient(Long id);
    List<Client> AfficherClient();
    Optional<Client> AfficherClientById(Long id);

    ResponseEntity<?> confirmEmail(String confirmationToken);//respo khatr andi barsha returns f methode wahdaaa

    Optional<Client> GetClientById(Long idClient);
}
