/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciotorneo;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author maite
 */
public class Torneo <T extends Equipo> {
    private String nombreTorneo;
    private ArrayList<T> equipos;

    public Torneo(String nombreTorneo) {
        this.nombreTorneo = nombreTorneo;
        this.equipos = new ArrayList<>();
    }
    
    public void inscribirEquipo(T nuevoEquipo) {
        equipos.add(nuevoEquipo);
        System.out.println("Se inscribió a: " + nuevoEquipo.getNombre());
    }
    
    public void mostrarEquipos() {
        System.out.println(" ------- Equipos del " + nombreTorneo + "-------");
        for (T equipo : equipos) {
            System.out.println(" - " + equipo.getNombre());
        }
    }
    
    public boolean agregar(T nuevoEquipo) {
        boolean exito = false; //flag

        // con el override del equals el contains ya lo reconoce
        if (!equipos.contains(nuevoEquipo)) {
            equipos.add(nuevoEquipo);
            exito = true; 
        }
        return exito; 
    }
    
    public String mostrar() {
        StringBuilder datos = new StringBuilder();
        
        datos.append("Torneo: ").append(this.nombreTorneo).append("\n");
        datos.append("Equipos participantes:\n");
        
        if (equipos.isEmpty()) {
            datos.append(" - Aún no hay equipos inscritos.\n");
        } else {
            for (T equipo : equipos) {
                datos.append(" - ").append(equipo.getNombre()).append("\n");
            }
        }
        
        return datos.toString(); 
    }
    
    
    private String calcularPartido(T equipo1, T equipo2) {
        Random random = new Random();
    
        int resultado1 = random.nextInt(6); //entre 0 y 5 goles
        int resultado2 = random.nextInt(6); 
        
        return "[" + equipo1.getNombre() + "][" + resultado1 + "] - [" + resultado2 + "][" + equipo2.getNombre() + "]";
    }
    
    public String jugarPartido() {
        if (equipos.size() < 2) {
            return "Error: Se necesitan al menos 2 equipos inscritos para jugar un partido.";
        }
        
        Random random = new Random();
        
        int indiceEquipo1 = random.nextInt(equipos.size());
        
        // 3. Elegimos el índice del segundo equipo (y nos aseguramos de que no sea el mismo que el primero)
        int indiceEquipo2;
        do {
            indiceEquipo2 = random.nextInt(equipos.size());
           } while (indiceEquipo1 == indiceEquipo2); 

        T equipo1 = equipos.get(indiceEquipo1);
        T equipo2 = equipos.get(indiceEquipo2);

        return calcularPartido(equipo1, equipo2);
    }
    
    
    
}
