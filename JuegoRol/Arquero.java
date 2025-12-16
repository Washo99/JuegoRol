
 public class Arquero extends Personaje {

         public Arquero(String nombre) {
             super(nombre, 100, 20, 10);
             agregarAtaque(new Ataque("Disparo Rápido", 10));
             agregarAtaque(new Ataque("Flecha Crítica", 20));
             agregarAtaque(new Ataque("Flecha Explosiva", 30));
    }

    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " está atacando. Selecciona un ataque:");
        
        
        for (int i = 0; i < ataques.size(); i++) {
            System.out.println((i + 1) + ". " + ataques.get(i).getNombre() + " (Poder: " + ataques.get(i).getPoder() + ")");
        }

        
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int opcion = scanner.nextInt() - 1; 

        
        if (opcion >= 0 && opcion < ataques.size()) {
            usarAtaque(opcion, enemigo);
        } else {
            System.out.println("Opción no válida, se usará el primer ataque por defecto.");
            usarAtaque(0, enemigo);
        }
    }
}
