package javaapplication28;

import java.util.ArrayList;
import java.util.List;


public class JavaApplication28 {

    public static void main(String[] args) {
       
       
        Consultorio consultorio =
            new Consultorio("consultas.json", "medicos.json");

       
        
        

        List<Medico> medicos = new ArrayList<>();
        medicos.add(new Medico(1, "Juan", "Perez", 10));
        medicos.add(new Medico(2, "Ana", "Lopez", 7));
        medicos.add(new Medico(3, "Mario", "Gomez", 15));

        Persistencia.guardar(consultorio.getMedicos(), medicos);

        List<Consulta> consultas = new ArrayList<>();
        consultas.add(new Consulta(111, "Carlos", "Diaz", 1, 25, "Diciembre", 2024));
        consultas.add(new Consulta(112, "Maria", "Sosa", 2, 24, "Diciembre", 2024));
        consultas.add(new Consulta(113, "Pedro", "Alba", 3, 1, "Enero", 2025));
        consultas.add(new Consulta(114, "Julia", "Mena", 1, 3, "Febrero", 2024));
        consultas.add(new Consulta(115, "Leo", "Castro", 2, 10, "Marzo", 2024));
        consultas.add(new Consulta(116, "Ana", "Suarez", 3, 12, "Abril", 2024));
        consultas.add(new Consulta(117, "Luis", "Soto", 1, 15, "Mayo", 2024));
        consultas.add(new Consulta(118, "Daniel", "Rey", 2, 30, "Junio", 2024));
        consultas.add(new Consulta(119, "Ceci", "Ortiz", 3, 20, "Julio", 2024));

        Persistencia.guardar(consultorio.getConsultas(), consultas);

        System.out.println(" médicos y consultas guardados.");


        
        
        
        
        
        String nombreBaja = "Juan";
        String apellidoBaja = "Perez";

        medicos = Persistencia.cargar(consultorio.getMedicos(), Medico.class);
        consultas = Persistencia.cargar(consultorio.getConsultas(), Consulta.class);

        Medico medicoABorrar = null;
        for (Medico m : medicos) {
            if (m.getNombreMed().equals(nombreBaja) &&
                m.getApellidoMesd().equals(apellidoBaja)) {
                medicoABorrar = m;
                break;
            }
        }

        if (medicoABorrar != null) {
            int id = medicoABorrar.getIdMed();
            medicos.remove(medicoABorrar);
            consultas.removeIf(c -> c.getIdMed() == id);

            Persistencia.guardar(consultorio.getMedicos(), medicos);
            Persistencia.guardar(consultorio.getConsultas(), consultas);

            System.out.println("  médico y sus consultas eliminados.");
        }


        
        
        
        

        consultas = Persistencia.cargar(consultorio.getConsultas(), Consulta.class);

        for (Consulta c : consultas) {
            boolean navidad = c.getDia() == 25 && c.getMes().equals("Diciembre");
            boolean anioNuevo = c.getDia() == 1 && c.getMes().equals("Enero");

            if (navidad || anioNuevo) {
                c.setDia(2); 
            }
        }

        Persistencia.guardar(consultorio.getConsultas(), consultas);

        System.out.println(" consultas festivas modificadas.");
    }
    
}