
import java.util.Scanner;
import java.util.Random;

public class Juego {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        do {
            Personaje[] personajes = new Personaje[2];

            
            Objeto pocion = new Objeto("Poción", "Poción", 10);
            Objeto aumentoFuerza = new Objeto("Aumento de Fuerza", "Aumento de Fuerza", 5);
            Objeto aumentoDefensa = new Objeto("Aumento de Defensa", "Aumento de Defensa", 5);
            Objeto probabilidadCritica = new Objeto("Probabilidad Crítica", "Probabilidad Crítica", (100)*20);

            System.out.println("¿Cuántos jugadores? (1 o 2): ");
            int numJugadores = scanner.nextInt();
            scanner.nextLine(); 

            for (int i = 0; i < numJugadores; i++) {
                boolean validSelection = false;
                while (!validSelection) {
                    System.out.println("Jugador " + (i + 1) + ", elige tu personaje:");
                    System.out.println("1. Guerrero, 2. Mago, 3. Arquero, 4. Asesino, 5. Paladin");
                    int eleccion = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Ingresa el nombre de tu personaje: ");
                    String nombre = scanner.nextLine();

                    switch (eleccion) {
                        case 1 -> personajes[i] = new Guerrero(nombre);
                        case 2 -> personajes[i] = new Mago(nombre);
                        case 3 -> personajes[i] = new Arquero(nombre);
                        case 4 -> personajes[i] = new Asesino(nombre);
                        case 5 -> personajes[i] = new Paladin(nombre);
                        default -> {
                            System.out.println("Selección no válida. Por favor, elige 1, 2, 3, 4 o 5.");
                            continue;
                        }
                    }
                    validSelection = true;

                   
                    personajes[i].agregarObjeto(pocion);
                    personajes[i].agregarObjeto(aumentoFuerza);
                    personajes[i].agregarObjeto(aumentoDefensa);
                    personajes[i].agregarObjeto(probabilidadCritica);
                }
            }

            
            Enemigo enemigo = generarEnemigoAleatorio(random);

           
            while (personajes[0].estaVivo() && (numJugadores == 2 ? personajes[1].estaVivo() : true) && enemigo.estaVivo()) {
                for (int i = 0; i < numJugadores; i++) {
                    if (!personajes[i].estaVivo()) continue;

                    Personaje atacante = personajes[i];
                    Personaje defensor = enemigo;

                    System.out.println("\nTurno de " + atacante.getNombre());
                    atacante.mostrarEstado();
                    defensor.mostrarEstado();

                    
                    System.out.println("Elige una acción: 1. Ataque 2. Usar objeto 3. Defenderse");
                    int accion = scanner.nextInt();
                    scanner.nextLine(); 

                    switch (accion) {
                        case 1 -> atacante.atacar(defensor); 
                        case 2 -> {
                            System.out.println("Selecciona el objeto a usar:");
                            for (int j = 0; j < atacante.getInventario().size(); j++) {
                                System.out.println((j + 1) + ". " + atacante.getInventario().get(j).nombre);
                            }
                            int indiceObjeto = scanner.nextInt() - 1;
                            scanner.nextLine(); 
                            if (indiceObjeto >= 0 && indiceObjeto < atacante.getInventario().size()) {
                                atacante.usarObjeto(indiceObjeto);
                            } else {
                                System.out.println("Objeto no válido.");
                            }
                        }
                        case 3 -> atacante.defender(); 
                        default -> System.out.println("Acción no válida.");
                    }

                   
                    if (defensor.estaVivo()) {
                        defensor.atacar(atacante);
                    }

                    
                    if (!defensor.estaVivo()) {
                        System.out.println("¡" + atacante.getNombre() + " ha derrotado a " + defensor.getNombre() + "!");
                        atacante.ganarExperiencia(50);
                        break;
                    }
                }
            }

            
            boolean todosDerrotados = true;

            for (Personaje personaje : personajes) {
                if (personaje != null && personaje.estaVivo()) {
                    todosDerrotados = false;
                } else if (personaje != null) {
                    System.out.println(personaje.getNombre() + " ha sido derrotado.");
                }
            }

            if (todosDerrotados) {
                System.out.println("Todos los personajes han sido derrotados. Fin del juego.");
            } else if (enemigo.estaVivo()) {
                System.out.println("El enemigo ha ganado. Fin del juego.");
            }

            
            System.out.println("¿Quieres continuar con otro combate? (s/n): ");
            char continuar = scanner.next().charAt(0);
            scanner.nextLine(); 

            if (continuar != 's' && continuar != 'S') {
                break;
            }

        } while (true);

        System.out.println("Gracias por jugar!");
        scanner.close();
    }

    private static Enemigo generarEnemigoAleatorio(Random random) {
        int tipoEnemigo = random.nextInt(3);
        return switch (tipoEnemigo) {
            case 0 -> new Goblin();
            case 1 -> new Orco();
            case 2 -> new Dragon();
            default -> null;
        };
    }
}


 
 