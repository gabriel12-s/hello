package javaapplication28;


public class Medico {
    private int idMed;
    private String nombreMed;
    private String apellidoMesd;
    private int aniosExperiencia;

    public Medico(int idMed, String nombreMed, String apellidoMesd, int aniosExperiencia) {
        this.idMed = idMed;
        this.nombreMed = nombreMed;
        this.apellidoMesd = apellidoMesd;
        this.aniosExperiencia = aniosExperiencia;
    }

    public int getIdMed() { 
        return idMed; 
    }
    public String getNombreMed() { 
        return nombreMed; 
    }
    
    public String getApellidoMesd() {
        return apellidoMesd; 
    }
    public int getAniosExperiencia() { 
        return aniosExperiencia; 
    }
}
