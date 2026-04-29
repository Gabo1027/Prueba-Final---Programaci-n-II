/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.myapp;


public class Empleado {
 
    private int    idEmpleado;
    private String cedula;
    private String nombre;
    private String apellido;
    private String fechaIngreso;
    private String estado;
 
    public Empleado() {}
 
    public Empleado(int idEmpleado, String cedula, String nombre, String apellido, String fechaIngreso, String estado) {
        this.idEmpleado  = idEmpleado;
        this.cedula      = cedula;
        this.nombre      = nombre;
        this.apellido    = apellido;
        this.fechaIngreso = fechaIngreso;
        this.estado      = estado;
    }
 

 
    public int getIdEmpleado()            { return idEmpleado; }
    public void setIdEmpleado(int id)     { this.idEmpleado = id; }
 
    public String getCedula()             { return cedula; }
    public void setCedula(String cedula)  { this.cedula = cedula; }
 
    public String getNombre()             { return nombre; }
    public void setNombre(String nombre)  { this.nombre = nombre; }
 
    public String getApellido()                  { return apellido; }
    public void setApellido(String apellido)     { this.apellido = apellido; }
 
    public String getFechaIngreso()              { return fechaIngreso; }
    public void setFechaIngreso(String f)        { this.fechaIngreso = f; }
 
    public String getEstado()                    { return estado; }
    public void setEstado(String estado)         { this.estado = estado; }
 
    
    public String getNombreCompleto() {
        return apellido + ", " + nombre;
    }
}
