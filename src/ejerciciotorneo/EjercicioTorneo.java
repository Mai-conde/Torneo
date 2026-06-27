
package ejerciciotorneo;

import java.time.LocalDateTime;


public class EjercicioTorneo {

    public static void main(String[] args) {
        System.out.println("=== INICIANDO SISTEMA DE TORNEOS ===\n");

        // PUNTO A: Generar dos torneos, uno de Futbol y otro de Basquet.
        Torneo<EquipoFutbol> torneoFutbol = new Torneo<>("Torneo de Primera Division");
        Torneo<EquipoBasquet> torneoBasquet = new Torneo<>("Liga Nacional de Basquet");

        // PUNTO B: Crear 3 equipos de cada tipo.
        // Primero creamos un par de fechas para usar de ejemplo (Año, Mes, Día, Hora, Minuto)
        LocalDateTime fecha1 = LocalDateTime.of(1905, 4, 3, 0, 0);
        LocalDateTime fecha2 = LocalDateTime.of(1901, 5, 25, 0, 0);
        LocalDateTime fecha3 = LocalDateTime.of(1989, 11, 23, 0, 0);

        // Equipos de Fútbol
        EquipoFutbol f1 = new EquipoFutbol("Boca Juniors", fecha1);
        EquipoFutbol f2 = new EquipoFutbol("Racing", fecha2);
        EquipoFutbol f3 = new EquipoFutbol("Independiente", fecha1);

        // Equipos de Básquet
        EquipoBasquet b1 = new EquipoBasquet("Chicago Bulls", fecha1);
        EquipoBasquet b2 = new EquipoBasquet("Spurs", fecha2);
        EquipoBasquet b3 = new EquipoBasquet("Lakers", fecha3);

        // PUNTO C: Agregar los equipos en tantos torneos como se pueda.
        // Agregamos los de fútbol a su torneo
        torneoFutbol.agregar(f1);
        torneoFutbol.agregar(f2);
        torneoFutbol.agregar(f3);
        
        // Agregamos los de básquet a su torneo
        torneoBasquet.agregar(b1);
        torneoBasquet.agregar(b2);
        torneoBasquet.agregar(b3);

        System.out.println(torneoFutbol.mostrar());
        System.out.println("-------------------------------------------------");
        System.out.println(torneoBasquet.mostrar());
        
        // PUNTO 6: Llamar al menos 3 veces a jugarPartido de cada torneo
        
        System.out.println("\n=================================================");
        System.out.println("   SIMULACION DE PARTIDOS DE FUTBOL    ");
        System.out.println("=================================================");
        // Usamos un ciclo for para repetir la acción 3 veces
        for (int i = 1; i <= 3; i++) {
            System.out.println("Encuentro " + i + ": " + torneoFutbol.jugarPartido());
        }

        System.out.println("\n=================================================");
        System.out.println("    SIMULACION DE PARTIDOS DE BASQUET    ");
        System.out.println("=================================================");
        // Usamos otro ciclo for para el básquet
        for (int i = 1; i <= 3; i++) {
            System.out.println("Encuentro " + i + ": " + torneoBasquet.jugarPartido());
        }
        
    }

    
    
}
