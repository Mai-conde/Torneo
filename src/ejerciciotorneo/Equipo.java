/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciotorneo;

import java.time.LocalDateTime;

/**
 *
 * @author maite
 */
public abstract class Equipo {
    private String nombre;
    private LocalDateTime fechaCreacion;

    public Equipo(String nombre, LocalDateTime fechaCreacion) {
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    
    @Override
    public boolean equals(Object obj) {
        boolean sonIguales = false; 

        if (this == obj) {
            sonIguales = true;
        } 
        
        else if (obj != null && this.getClass() == obj.getClass()) {
            
            Equipo otroEquipo = (Equipo) obj;
            
            if (this.nombre.equalsIgnoreCase(otroEquipo.getNombre()) && 
                this.fechaCreacion.equals(otroEquipo.getFechaCreacion())) {
                
                sonIguales = true; 
            }
        }
        return sonIguales; 
    }
}
