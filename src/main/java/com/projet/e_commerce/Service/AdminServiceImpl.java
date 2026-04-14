package com.projet.e_commerce.Service;

import com.projet.e_commerce.Entity.Admin;
import com.projet.e_commerce.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service //besh yaaref ellu hedha service nkhdm alih f projet
public class AdminServiceImpl implements AdminService
{
    @Autowired
    AdminRepository adminRepository;
    @Override
    public Admin ajouterAdmin(Admin admin) {
        return adminRepository.save(admin); //BESH NAAYET LEL CLASSE BAAD ;
    }

    @Override
    public Admin modifierAdmin(Admin admin) {
        return adminRepository.save(admin) ;
    }

    @Override
    public void supprimerAdmin(Long id){
        adminRepository.deleteById(id);

    }

    @Override
    public List<Admin> AfficherAdmin() {
        return adminRepository.findAll();
    }

    @Override
    public Optional<Admin> AfficherAdminById(Long id) {
        return adminRepository.findById(id);
    }
}
