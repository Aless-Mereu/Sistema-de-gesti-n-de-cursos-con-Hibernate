package dao;

import model.Curso;
import model.Estudiante;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class EstudianteDao {

    private SessionFactory sessionFactory;
    private Session session;
    private Transaction transaction;

    public void insertarEstudiante(Estudiante estudiante){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        session.persist(estudiante);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public Estudiante getEstudiante(int id){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        Estudiante estudiante = session.find(Estudiante.class,id);
        transaction.commit();
        session.close();
        sessionFactory.close();
        return estudiante;
    }

    public void eliminarEstudiante(int id){
       Estudiante estudiante = getEstudiante(id);

        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        session.remove(estudiante);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public void actualizarEstudiante(int id, List<Curso> cursos){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();

        Estudiante estudiante = session.find(Estudiante.class,id);
        if (estudiante!=null){
            estudiante.setCursos(cursos);
            session.merge(estudiante);
        }

        transaction.commit();
        session.close();
        sessionFactory.close();
    }

}
