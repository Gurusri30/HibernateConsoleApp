package com.univ.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.univ.bean.*;
import com.univ.util.HibernateUtil;

import java.util.Date;

public class EnrollmentService {

    public boolean enrollStudent(String courseID,
                                 String studentID,
                                 String studentName) throws Exception {

        if (courseID.isEmpty() || studentID.isEmpty() || studentName.isEmpty())
            throw new Exception("Invalid Input");

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Course course = session.get(Course.class, courseID);
            if (course == null) return false;

            if (course.getEnrolledCount() >= course.getCapacity())
                throw new Exception("Course Full");

            course.setEnrolledCount(course.getEnrolledCount() + 1);
            session.update(course);

            Enrollment e = new Enrollment();
            e.setCourseID(courseID);
            e.setStudentID(studentID);
            e.setStudentName(studentName);
            e.setEnrollmentDate(new Date());
            e.setStatus("ENROLLED");

            session.save(e);

            tx.commit();
            session.close();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            session.close();
            return false;
        }
    }

    public boolean dropEnrollment(int enrollmentID) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Enrollment e = session.get(Enrollment.class, enrollmentID);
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