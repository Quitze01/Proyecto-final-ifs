package MODELO;

import java.io.Serializable;

import CONTROL.ServiciosEscolares;

public class ReposCredencial extends ServiciosEscolares implements Serializable{
    private String motivoRep;
    private double pago;
    private Fecha fechaEntrega; 

    public ReposCredencial(String matricula, String nombre, String estadoSol, String division, String carrera, String motivoRep, double pago, Fecha fechaEntrega ){
        super("Reposicion credencial", matricula, nombre, estadoSol, division, carrera);
        this.motivoRep = motivoRep;
        this.pago = pago;
        this.fechaEntrega = fechaEntrega; 
    }

    public ReposCredencial(){}
    
    public void setMotivoRep(String motivoRep) {
        this.motivoRep = motivoRep;
    }
    public void setPago(double pago) {
        this.pago = pago;
    }
    public void setFechaEntrega(Fecha fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getMotivoRep() {
        return motivoRep;
    }
    public double getPago() {
        return pago;
    }
    public Fecha getFechaEntrega() {
        return fechaEntrega;
    }

    @Override
    public void mostrarInfo(){
        System.out.println("Reposicion de credencial");
        System.out.println("Nombre: " + nombre + "\nMatricula: " + matricula + "\nMotivo de reposicion: " + motivoRep + 
            "\nPago: $ " + pago + "\nFecha de entrega: " + fechaEntrega);
    }

    @Override
    public String toFileString() {
    return "REPOSICION" + "\n" +
            nombre + "\n" +
            matricula + "\n" +
            division + "\n" +
            carrera + "\n" +
            motivoRep + "\n" +
            pago + "\n" +
            fechaEntrega.getDia() + "/" +
            fechaEntrega.getMes() + "/" +
            fechaEntrega.getAño() + "\n" +
            estadoSol;}
}
