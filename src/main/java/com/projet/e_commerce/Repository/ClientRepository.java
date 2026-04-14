package com.projet.e_commerce.Repository;

import com.projet.e_commerce.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClientRepository extends JpaRepository<Client,Long>{

    boolean existsByEmail(String email);

    Client findClientByEmail(String email);


    Client findByEmail(String email);
}
