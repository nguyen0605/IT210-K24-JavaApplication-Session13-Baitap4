package com.re.ss13.bt4.repository;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.re.ss13.bt4.entity.Medicine;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "from Medicine m where m.expiryDate < :currentDate",
                            Medicine.class)
                    .setParameter("currentDate", currentDate)
                    .getResultList();
        }
    }

    public List<Medicine> findExpiredMedicinesInTransaction(LocalDate currentDate) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            List<Medicine> medicines = session.createQuery(
                            "select m from Medicine m where m.expiryDate < :currentDate order by m.expiryDate asc",
                            Medicine.class)
                    .setParameter("currentDate", currentDate)
                    .getResultList();
            transaction.commit();
            return medicines;
        } catch (RuntimeException exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw exception;
        }
    }
}
