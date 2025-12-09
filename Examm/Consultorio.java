package javaapplication28;


public class Consultorio {
    private String consultas; 
    private String medicos;  

    public Consultorio(String consultas, String medicos) {
        this.consultas = consultas;
        this.medicos = medicos;
    }

    public String getConsultas() { return consultas; }
    public String getMedicos() { return medicos; }
}