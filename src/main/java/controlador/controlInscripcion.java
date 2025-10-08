/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import modelo.Alumno;
import modelo.Inscripcion;
import modelo.Taller;

/**
 *
 * @author Edith Ramirez
 */
public class controlInscripcion {
    
    private List<Alumno> alumnos;
    private List<Taller> talleres;
    private List<Inscripcion> inscripciones;

    public controlInscripcion() {
        alumnos = new ArrayList<>();
        talleres = new ArrayList<>();
        inscripciones = new ArrayList<>();
        cargarDatos(); 
    }

    private void cargarDatos() {

        alumnos.add(new Alumno("253003", "Edith Ramirez", 5, "ISW"));
        alumnos.add(new Alumno("20AEIOU", "Maria Lopez", 7, "LEM"));
        alumnos.add(new Alumno("253311", "Juan Valencia", 5, "ISW"));
        alumnos.add(new Alumno("25ALIB", "Ana Ibarra", 5, "IIS"));
        alumnos.add(new Alumno("260175", "Emma Chaires", 5, "LP"));

        talleres.add(new Taller("T001", "Base de Datos", "Ing. Ivan Flores", new Date(), "10:00 - 12:00 Lunes-Miercoles"));
        talleres.add(new Taller("T002", "Aplicaciones Web", "Ing. Brenda Campoy", new Date(), "12:00 - 14:00 Martes-Jueves"));
        talleres.add(new Taller("T003", "Programacion Java", "Ing. Manuel Quintana", new Date(), "14:00 - 16:00 Lunes"));
        talleres.add(new Taller("T004", "Redes", "Ing. Ramon Rene Palacio", new Date(), "16:00 - 18:00 Viernes"));
        talleres.add(new Taller("T005", "Seguridad Informatica", "Lic. Domingo Ibarra", new Date(), "18:00 - 20:00 Lunes"));
    }

    public List<Taller> mostrarTalleres() {
        return talleres;
    }

    public void verDetallesTaller(String id) {
    }

    public Inscripcion registrarInscripcion(String idAlumno, String idTaller) {
        String idInscripcion = "INS" + (inscripciones.size() + 1);
        Inscripcion ins = new Inscripcion(idInscripcion, new Date());
        inscripciones.add(ins);
        return ins;
    }

    public Alumno buscarAlumnoPorID(String idAlumno) {
        for (Alumno a : alumnos) {
            if (a.getIdAlumno().equals(idAlumno)) {
                return a;
            }
        }
        return null; 
    }

    public Taller buscarTallerPorID(String idTaller) {
        for (Taller t : talleres) {
            if (t.getIdTaller().equals(idTaller)) {
                return t;
            }
        }
        return null;
    }
}