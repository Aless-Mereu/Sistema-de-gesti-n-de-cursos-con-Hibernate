package dao;

import model.Curso;
import model.Estudiante;
import model.Profesor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CursoDao {

    private SessionFactory sessionFactory;
    private Session session;
    private Transaction transaction;

    public void insertarCurso(Curso curso){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        session.persist(curso);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public Curso getCurso(int id){
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        Curso curso = session.find(Curso.class,id);
        transaction.commit();
        session.close();
        sessionFactory.close();
        return curso;
    }

    public void eliminarCurso(int id){
       Curso curso = getCurso(id);

        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();
        session.remove(curso);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public void inscribirEstudianteEnCurso(int cursoId, int estudianteId) {
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();

        Curso curso = session.find(Curso.class, cursoId);
        Estudiante estudiante = session.find(Estudiante.class, estudianteId);

        if (curso != null && estudiante != null) {
            if (!curso.getEstudiantes().contains(estudiante)) {
                curso.getEstudiantes().add(estudiante);
            }
            if (!estudiante.getCursos().contains(curso)) {
                estudiante.getCursos().add(curso);
            }
            session.merge(curso);
        }

        transaction.commit();
        session.close();
        sessionFactory.close();
    }

    public void asignarProfesorACurso(int cursoId, int profesorId) {
        sessionFactory = new Configuration().configure().buildSessionFactory();
        session = sessionFactory.openSession();
        transaction = session.beginTransaction();

        Curso curso = session.find(Curso.class, cursoId);
        Profesor profesor = session.find(Profesor.class, profesorId);

        if (curso != null && profesor != null) {
            curso.setProfesor(profesor);              // lado dueño (esto es lo que manda en BD)
            profesor.getCursos().add(curso);          // consistencia en memoria
            session.merge(curso);                     // guarda FK profesor_id en cursos
        }

        transaction.commit();
        session.close();
        sessionFactory.close();
    }

}



