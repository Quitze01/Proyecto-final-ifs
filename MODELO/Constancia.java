package MODELO;

import java.io.Serializable;

import CONTROL.ServiciosEscolares;

public class Constancia extends ServiciosEscolares implements Serializable {
    private String tipoConst;

    public Constancia(String matricula, String nombre, String estadoSol, String division, String carrera, String tipoConst){
        super("Constancia",matricula, nombre, estadoSol, division, carrera);
        this.tipoConst = tipoConst;
    }

    public Constancia(){}
    
    public void setTipoConst(String tipoConst) {
        this.tipoConst = tipoConst;
    }
    public String getTipoConst() {
        return tipoConst;
    }

     @Override
    public void mostrarInfo(){
        System.out.println("Constancia");
        System.out.println("Nombre: " + nombre + "\nMatricula: " + matricula + "\nTipo de constancia " + tipoConst);
    }

    @Override
    public String toFileString() {
        return "\tCONSTANCIA \n" + "NOMBRE: " + nombre + "\n" + "MATRICULA: " +matricula + "\n" + "DIVISION: " +division +"\n" + 
        "CARRERA: " + carrera + "\n" + "TIPO DE CONSTANCIA: " + tipoConst + "\n" + "ESTADO: " + estadoSol;
    }
}
