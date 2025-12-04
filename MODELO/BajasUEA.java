package MODELO;

import java.io.Serializable;

import CONTROL.ServiciosEscolares;

public class BajasUEA extends ServiciosEscolares implements Serializable{
        private String nombreUEA;
        private int claveUEA;
        private String motivo;

        public BajasUEA(String servicio, String matricula, String nombre, String estadoSol, 
        String division, String carrera, String nombreUEA, int claveUEA, String motivo){
            super("Baja de UEA", matricula, nombre, estadoSol, division, carrera);
            this.nombreUEA = nombreUEA;
            this.claveUEA = claveUEA;
            this.motivo = motivo;
        }
        
        public BajasUEA(){}
        
        public void setNombreUEA(String nombreUEA) {
            this.nombreUEA = nombreUEA;
        }
        public void setClaveUEA(int claveUEA) {
            this.claveUEA = claveUEA;
        }
        public void setMotivo(String motivo) {
            this.motivo = motivo;
        }
        public String getNombreUEA() {
            return nombreUEA;
        }
        public int getClaveUEA() {
            return claveUEA;
        }
        public String getMotivo() {
            return motivo;
        }

        @Override
        public void mostrarInfo(){
            System.out.println("Baja de UEA");
            System.out.println("Nombre: " + nombre + "\nMatricula: " + matricula + "\nNombre UEA: " + nombreUEA + 
                "\nclave: " + claveUEA + "\nMotivo" + motivo);
        }

        @Override
        public String toFileString() {
            return "\tREPOSICION \n" + "NOMBRE: " + nombre + "\n" + "MATRICULA: " +matricula + "\n" + "DIVISION: " + division +
            "\n" + "CARRERA: " + carrera + "\n" + "NOMBRE UEA: " + nombreUEA + "\n" + "CLAVE UEA: " + claveUEA + "\n"+ "ESTADO: "  + estadoSol;
        }

    }
