package dao;

import model.Curso;
import model.Profesor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class ProfesorDao {

    private SessionFactory sessionFactory;
    private Session session;
    private Transaction transaction;

    public void insertarProfesor(Profesor profesor){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        session.persist(profesor);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public Profesor getProfesor(int id){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        Profesor profesor = session.find(Profesor.class,id);
        transaction.commit();
        session.close();
        sessionFactory.close();
        return profesor;
    }

    public void eliminarProfesor(int id){
       Profesor profesor = getProfesor(id);

        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        session.remove(profesor);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public void actualizarProfesor(int id, List<Curso> cursos){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        Profesor profesorDao = session.find(Profesor.class,id);
        if(profesorDao !=null){
            profesorDao.setCursos(cursos);
            session.merge(profesorDao);
        }
        transaction.commit();
        session.close();
        sessionFactory.close();
    }



}
