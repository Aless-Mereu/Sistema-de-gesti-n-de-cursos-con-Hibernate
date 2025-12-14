package main;

import dao.CursoDao;
import dao.EstudianteDao;
import dao.ProfesorDao;
import model.Curso;
import model.Estudiante;
import model.Profesor;


public class MainDao {

    public static void main(String[] args) {


        // 2 profesores
        ProfesorDao profAna = new ProfesorDao();
        profAna.insertarProfesor(new Profesor("Ana Garcia"));

        ProfesorDao profLuis = new ProfesorDao();
        profLuis.insertarProfesor(new Profesor("Luis Perez"));

        // 3 estudiantes
        EstudianteDao estJuan = new EstudianteDao();
        estJuan.insertarEstudiante(new Estudiante("Juan Lopez"));

        EstudianteDao estMaria = new EstudianteDao();
        estMaria.insertarEstudiante(new Estudiante("Maria Gonzalez"));

        EstudianteDao estPedro = new EstudianteDao();
        estPedro.insertarEstudiante(new Estudiante("Pedro Perez"));

        // 5 cursos
        CursoDao c1 = new CursoDao();
        c1.insertarCurso(new Curso("Matematicas"));
        c1.inscribirEstudianteEnCurso(1, 2);

        CursoDao c2 = new CursoDao();
        c2.insertarCurso(new Curso("Historia"));
        c2.inscribirEstudianteEnCurso(2, 1);

        CursoDao c3 = new CursoDao();
        c3.insertarCurso(new Curso("Programacion"));
        c3.inscribirEstudianteEnCurso(3, 3);

        CursoDao c4 = new CursoDao();
        c4.insertarCurso(new Curso("Fisica"));
        c4.inscribirEstudianteEnCurso(4, 2);

        CursoDao c5 = new CursoDao();
        c5.insertarCurso(new Curso("Literatura"));
        c5.inscribirEstudianteEnCurso(5, 1);
//
        CursoDao materia = new CursoDao();
       materia.asignarProfesorACurso(1, 1);
       materia.asignarProfesorACurso(2, 2);
       materia.asignarProfesorACurso(3, 1);
       materia.asignarProfesorACurso(4, 2);
       materia.asignarProfesorACurso(5, 2);
    }


}


