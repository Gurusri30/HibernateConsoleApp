package com.univ.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.univ.bean.Course;
import com.univ.util.HibernateUtil;

public class CourseDAO {

    public Course findCourse(String courseID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Course course = session.get(Course.class, courseID);
        session.close();
        return course;
    }

    public List<Course> viewAllCourses() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Course> list = session
                .createQuery("FROM Course", Course.class)
                .list();
        session.close();
        return list;
    }

    public boolean insertCourse(Course c) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            session.save(c);
            tx.commit();
            session.close();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            session.close();
            return false;
        }
    }

    public boolean updateEnrolledCount(String courseID, int count) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Course c = session.get(Course.class, courseID);
            if (c == null) return false;

            c.setEnrolledCount(count);
            session.update(c);

            tx.commit();
            session.close();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            session.close();
            return false;
        }
    }

    public boolean deleteCourse(String courseID) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Course c = session.get(Course.class, courseID);
            if (c == null) return false;

            session.delete(c);

            tx.commit();
            session.close();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            session.close();
            return false;
        }
    }
}