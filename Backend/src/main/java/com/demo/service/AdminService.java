package com.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.demo.entity.Admin;
import com.demo.repo.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repo;

    @Value("${admin.default.id}")
    private String defaultAdminId;

    @Value("${admin.default.password}")
    private String defaultAdminPassword;

    private Admin currentAdmin = null;

    // Create default admin automatically
    public void createDefaultAdmin() {

        // check if already exists
    	if (repo.findById(defaultAdminId).isPresent()) {
    	    System.out.println("✔ Default admin already exists");
    	    return;
    	}

        // create new admin
        Admin ad = new Admin();
        ad.setAdminId(defaultAdminId);
        ad.setPassword(defaultAdminPassword);

        repo.save(ad);

        System.out.println("✔ Default admin created: " + defaultAdminId);
    }

    public Admin login(String adminId, String password) {
        Admin admin = repo.findByAdminIdAndPassword(adminId, password);
        if (admin != null) currentAdmin = admin;
        return admin;
    }

    public Admin getCurrentAdmin() {
        return currentAdmin;
    }

    public void logout() {
        currentAdmin = null;
    }
}
