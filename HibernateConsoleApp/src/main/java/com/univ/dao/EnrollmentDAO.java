package com.univ.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.univ.bean.Enrollment;
import com.univ.util.HibernateUtil;

public class EnrollmentDAO {

    public boolean recordEnrollment(Enrollment e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            session.save(e);   // ID auto generated using sequence
            tx.commit();
            session.close();
            return true;

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            session.close();
            return false;
        }
    }

    public boolean closeEnrollment(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Enrollment e = session.get(Enrollment.class, id);
            if (e == null) return false;

            e.setStatus("DROPPED");
            session.update(e);

            tx.commit();
            session.close();
            return true;

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            session.close();
            return false;
        }
    }
}