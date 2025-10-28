package org.example;

import java.util.ArrayList;
import java.util.Date;

public class Estudiante {
    private String nombre;
    private String apellido;
    private int curso;
    private Date fecha_nac;
    private String mascota;
    private String especie;
    private String casa;
    private ArrayList<String> asignaturas;

    public Estudiante(String nombre, String apellido, int curso, Date fecha_nac) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.fecha_nac = fecha_nac;
    }

    public Estudiante() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getCurso() {
        return curso;
    }

    public void setCurso(int curso) {
        this.curso = curso;
    }

    public Date getFecha_nac() {
        return fecha_nac;
    }

    public void setFecha_nac(Date fecha_nac) {
        this.fecha_nac = fecha_nac;
    }

    public String getMascota() {
        return mascota;
    }

    public void setMascota(String mascota) {
        this.mascota = mascota;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getCasa() {
        return casa;
    }

    public void setCasa(String casa) {
        this.casa = casa;
    }

    public ArrayList<String> getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(ArrayList<String> asignaturas) {
        this.asignaturas = asignaturas;
    }


    public static String toString(Estudiante estudiante) {
        String respuesta = estudiante.getNombre() + " " + estudiante.getApellido();
        respuesta += estudiante.getCurso() + " " + estudiante.getFecha_nac();
        respuesta += estudiante.getMascota() + " " + estudiante.getEspecie();
        respuesta += estudiante.getCasa();
        return respuesta;
    }
}
