/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Edith Ramirez
 */
public class Inscripcion {
    private String idInscripcion;
    private Date fechaInscripcion;
    
    public Inscripcion(){
        
    }
    
    public Inscripcion(String idInscripcion, Date fechaInscripcion) {
        this.idInscripcion = idInscripcion;
        this.fechaInscripcion = fechaInscripcion;
    }
    
    public void generarTicket(String nombreAlumno, String idAlumno, String nombreTaller, String fechaTaller, String horaTaller){
        System.out.println("TICKET");
        System.out.println("Alumno: " + nombreAlumno + " (" + idAlumno + ")");
        System.out.println("Taller: " + nombreTaller);
        System.out.println("Fecha: " + fechaTaller + " Horario: " + horaTaller);
    }

    public String getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(String idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public Date getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(Date fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
    
    
}

