
import java.util.Scanner;

public class Paladin extends Personaje {

    public Paladin(String nombre) {
        super(nombre, 100, 30, 30);

        
        agregarAtaque(new Ataque("Ataque de Espada", 10));
        agregarAtaque(new Ataque("Golpe de Espada y Escudo", 20));
        agregarAtaque(new Ataque("Espada Sagrada", 30));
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
