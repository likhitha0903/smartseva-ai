package com.demo.service;

import com.demo.entity.Complaint;
import com.demo.repo.ComplaintRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {

//    private final ComplaintRepository repo;
    @Autowired
    private ComplaintRepository repo;
    public ComplaintService(ComplaintRepository repo) {
        this.repo = repo;
    }

    public Complaint save(Complaint c) {
        return repo.save(c);
    }

    public List<Complaint> getAll() {
        return repo.findAll();
    }

    public List<Complaint> getByUserId(Long userId) {
        return repo.findByUserId(userId);
    }
    public Optional<Complaint> getById(Long id) {
        return repo.findById(id);
    }
    public Complaint resolveComplaint(Long complaintId) {
        Complaint c = repo.findById(complaintId).orElse(null);
        if (c == null) return null;

        c.setStatus("RESOLVED");

        String category = c.getCategory() == null ? "" : c.getCategory().toLowerCase().trim();

        switch (category) {
            case "child":
                c.setResolutionImage("/pics/cl-nok.jpg");
                break;
            case "road":
                c.setResolutionImage("/pics/ph-nok.jpg");
                break;
            case "garbage":
                c.setResolutionImage("/pics/gb-nok.jpg");
                break;
            default:
                c.setResolutionImage("pics/gb-nok.jpg");
        }

        return repo.save(c);
    }


}
