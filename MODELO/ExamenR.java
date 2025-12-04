package MODELO;

import java.io.Serializable;

import CONTROL.ServiciosEscolares;

public class ExamenR extends ServiciosEscolares implements Serializable {
    private int codUEA;
    private String nombreUEA;
    private Fecha fechaExam;
    private double pago;

    public ExamenR (String servicio, String matricula, String nombre, String estadoSol, String division, String carrera, 
    int codUEA, String nombreUEA, Fecha fechaExam, double pago){
        super(servicio, matricula, nombre, estadoSol, division, carrera);
        this.codUEA = codUEA;
        this.nombreUEA = nombreUEA;
        this.fechaExam = fechaExam;
        this.pago = pago;
    }

    public ExamenR(){}

    public void setCodUEA(int codUEA) {
        this.codUEA = codUEA;
    }
    public void setNombreUEA(String nombreUEA) {
        this.nombreUEA = nombreUEA;
    }
    public void setFechaExam(Fecha fechaExam) {
        this.fechaExam = fechaExam;
    }
    public void setPago(double pago) {
        this.pago = pago;
    }

    public int getCodUEA() {
        return codUEA;
    }
    public String getNombreUEA() {
        return nombreUEA;
    }
    public Fecha getFechaExam() {
        return fechaExam;
    }
    public double getPago() {
        return pago;
    }

    
    @Override
    public void mostrarInfo() {
         System.out.println("Examen de Recuperacion");
        System.out.println("Nombre: " + nombre + "\nMatricula: " + matricula + "\nClave UEA: " + codUEA + 
            "\nNombre UEA: " + nombreUEA + "\nFecha de aplicacion: " + fechaExam + "\nPago: " + pago );
    }

    @Override
    public String toFileString() {
        return "\tEXAMEN RECUPERACION \n" + nombre + "\n" + matricula + "\n" + division +
        "\n" + carrera + "\n"  + "\n" + pago + "\n"+ fechaExam + "\n" + estadoSol;
    }

    
}
