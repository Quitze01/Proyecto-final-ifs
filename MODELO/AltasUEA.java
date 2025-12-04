package MODELO;
import java.io.Serializable;

import CONTROL.ServiciosEscolares;

public class AltasUEA extends ServiciosEscolares implements Serializable {
    private String nombreUEA;
    private int claveUEA;

    public AltasUEA(String matricula, String nombre, String estadoSol, String division, String carrera,
    String nombreUEA, int claveUEA){
        super("Altas UEA",matricula, nombre, estadoSol, division, carrera);
        this.nombreUEA = nombreUEA;
        this.claveUEA = claveUEA;
    }

    public AltasUEA(){}

    public void setNombreUEA(String nombreUEA) {
        this.nombreUEA = nombreUEA;
    }
    public void setClaveUEA(int claveUEA) {
        this.claveUEA = claveUEA;
    }
    public String getNombreUEA() {
        return nombreUEA;
    }
    public int getClaveUEA() {
        return claveUEA;
    }

     @Override
    public void mostrarInfo(){
        System.out.println("Alta de UEA");
        System.out.println("Nombre: " + nombre + "\nMatricula: " + matricula + "\nNombre de la UEA: " + nombreUEA + 
            "\nClave UEA" + claveUEA);
    }

    @Override
    public String toFileString() {
        return "\tALTA UEA \n" + "NOMBRE: " + nombre + "\n" +"MATRICULA: " + matricula + "\n" + "DIVISION: " + division +
        "\n" + "CARRERA: " +carrera + "\n" + "NOMBRE UEA: " + nombreUEA + "\n" + "CLAVE: " +claveUEA + "\n" + "ESTADO DE LA SOLICITUD: " +estadoSol;
    }
}
