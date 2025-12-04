package MODELO;
import CONTROL.ServiciosEscolares;

public class Bajas extends ServiciosEscolares {
    private String tipoBaja;
    private String periodo;

    public Bajas(String matricula, String nombre, String estadoSol, String division, String carrera, String tipoBaja, String periodo){
        super("Bajas", matricula, nombre, estadoSol, division, carrera);
        this.tipoBaja = tipoBaja;
        this.periodo = periodo;
    }

    public Bajas(){}
    
    public void setTipoBaja(String tipoBaja) {
        this.tipoBaja = tipoBaja;
    }
    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
    public String getTipoBaja() {
        return tipoBaja;
    }
    public String getPeriodo() {
        return periodo;
    }

     @Override
    public void mostrarInfo(){
        System.out.println("Bajas");
        System.out.println("Nombre: " + nombre + "\nMatricula: " + matricula + "\nTipo de Baja: " + tipoBaja + 
            "\nPeriodo de la baja: " + periodo);
    }

    @Override
    public String toFileString() {
        return "\tBAJAS \n" + "NOMBRE: " + nombre + "\n" + "MATRICULA: " +matricula + "\n" + "DIVISION: " + division +
        "\n" + "CARRERA: " + carrera + "\n" + "TIPO DE BAJA: " +tipoBaja + "\n" + "PERIODO: " + periodo + "\n" + "ESTADO DE LA SOLICITUD: " + estadoSol;
    }
}
