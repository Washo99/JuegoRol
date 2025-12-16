public class Objeto {
    String nombre;
    String tipo;
    int efecto;

    public Objeto(String nombre, String tipo, int efecto) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.efecto = efecto;
    }

    public void usar(Personaje personaje) {
        switch (tipo) {
            case "Poción":
                personaje.vida += efecto;
                System.out.println(personaje.nombre + " usa " + nombre + " y recupera " + efecto + " de vida.");
                break;
            case "Aumento de Fuerza":
                personaje.ataque += efecto;
                System.out.println(personaje.nombre + " usa " + nombre + " y aumenta su ataque en " + efecto + ".");
                break;
            case "Aumento de Defensa":
                personaje.defensa += efecto;
                System.out.println(personaje.nombre + " usa " + nombre + " y aumenta su defensa en " + efecto + ".");
                break;
            case "Probabilidad Crítica":

                System.out.println(personaje.nombre + " usa " + nombre + " y aumenta su probabilidad de crítico.");
                break;
            default:
                System.out.println("Objeto desconocido.");
        }
    }

    
}