package com.example.it210_session13_bai5.Repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "SELECT DISTINCT p FROM Prescription p LEFT JOIN FETCH p.details",
                Prescription.class
        ).getResultList();
    }

    public void save(Prescription p) {
        sessionFactory.getCurrentSession().saveOrUpdate(p);
    }

    public List<Prescription> findByPatientId(String patientId) {
        String hql = "FROM Prescription p WHERE p.patientId = :pid";

        return sessionFactory.getCurrentSession()
                .createQuery(hql, Prescription.class)
                .setParameter("pid", patientId)
                .getResultList();
    }
}