/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.myapp;


public class Salario {
 
    private int    idSalario;
    private int    idEmpleado;
    private int    anio;
    private int    mes;
    private double salarioBruto;
 
    private static final String[] NOMBRES_MESES = {
        "", "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Setiembre", "Octubre", "Noviembre", "Diciembre"
    };
 
    public Salario() {}
 

 
    public int getIdSalario()                  { return idSalario; }
    public void setIdSalario(int id)           { this.idSalario = id; }
 
    public int getIdEmpleado()                 { return idEmpleado; }
    public void setIdEmpleado(int id)          { this.idEmpleado = id; }
 
    public int getAnio()                       { return anio; }
    public void setAnio(int anio)              { this.anio = anio; }
 
    public int getMes()                        { return mes; }
    public void setMes(int mes)                { this.mes = mes; }
 
    public double getSalarioBruto()            { return salarioBruto; }
    public void setSalarioBruto(double s)      { this.salarioBruto = s; }
 

    public String getNombreMes() {
        if (mes >= 1 && mes <= 12) return NOMBRES_MESES[mes];
        return "Desconocido";
    }
 

    public String getPeriodo() {
        return getNombreMes() + " " + anio;
    }
}
