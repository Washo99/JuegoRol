import java.util.Scanner;

public class Guerrero extends Personaje {
      public Guerrero(String nombre) {
             super(nombre, 120, 40, 5);
             agregarAtaque(new Ataque("Golpe Fuerte", 10));
             agregarAtaque(new Ataque("Golpe de Hacha", 20));
            agregarAtaque(new Ataque("Berserker", 30));
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " está atacando. Selecciona un ataque:");
        
        
        for (int i = 0; i < ataques.size(); i++) {
            System.out.println((i + 1) + ". " + ataques.get(i).getNombre() + " (Poder: " + ataques.get(i).getPoder() + ")");
        }

       
        Scanner scanner = new Scanner(System.in);
        int opcion = scanner.nextInt() - 1; 

       
        if (opcion >= 0 && opcion < ataques.size()) {
            usarAtaque(opcion, enemigo);
        } else {
            System.out.println("Opción no válida, se usará el primer ataque por defecto.");
            usarAtaque(0, enemigo);
        }
    }
}
   