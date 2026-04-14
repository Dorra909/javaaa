package com.projet.e_commerce.Service;

import com.projet.e_commerce.Entity.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    Admin ajouterAdmin(Admin admin);
    Admin modifierAdmin(Admin admin);
    void supprimerAdmin(Long id);
    List<Admin> AfficherAdmin();
    Optional<Admin> AfficherAdminById(Long id); //optionnelle bsh tjibli admin elli hashti byh
}
