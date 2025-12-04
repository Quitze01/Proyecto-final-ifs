package CONTROL;
import java.io.Serializable;

public abstract class ServiciosEscolares {
    protected String servicio;
    protected String matricula;
    protected String nombre;
    protected String estadoSol;
    protected String division;
    protected String carrera;

    public ServiciosEscolares (String servicio, String matricula, String nombre, String estadoSol, String division, String carrera){
        this.servicio = servicio;
        this.matricula = matricula;
        this.nombre = nombre;
        this.estadoSol = estadoSol;
        this.division = division;
        this.carrera = carrera;
    }
    public ServiciosEscolares(){}

  public void setCarrera(String carrera) {
      this.carrera = carrera;
  }
  public void setDivision(String division) {
      this.division = division;
  }
  public void setEstadoSol(String estadoSol) {
      this.estadoSol = estadoSol;
  }
  public void setMatricula(String matricula) {
      this.matricula = matricula;
  }
  public void setNombre(String nombre) {
      this.nombre = nombre;
  }
  public void setServicio(String servicio) {
      this.servicio = servicio;
  }
  public String getCarrera() {
      return carrera;
  }
  public String getDivision() {
      return division;
  }
  public String getEstadoSol() {
      return estadoSol;
  }
  public String getMatricula() {
      return matricula;
  }
  public String getNombre() {
      return nombre;
  }
  public String getServicio() {
      return servicio;
  }

    public abstract void mostrarInfo();
    public abstract String toFileString();    
}