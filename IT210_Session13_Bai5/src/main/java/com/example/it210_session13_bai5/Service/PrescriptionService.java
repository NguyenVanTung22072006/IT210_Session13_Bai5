package com.example.it210_session13_bai5.Service;

import com.example.it210_session13_bai5.Repository.PrescriptionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository repo;

    public List<Prescription> getAll() {
        return repo.findAll();
    }

    public void save(Prescription p) {
        repo.save(p);
    }

    public List<Prescription> search(String patientId) {
        return repo.findByPatientId(patientId);
    }
}