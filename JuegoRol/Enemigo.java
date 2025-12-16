import java.util.Random;

public abstract class Enemigo extends Personaje {
    public Enemigo(String nombre, int vida, int ataque, int defensa) {
        super(nombre, vida, ataque, defensa);
    }

    @Override
    public void atacar(Personaje enemigo) {
        Random random = new Random();
        int indiceAtaque = random.nextInt(ataques.size());
        usarAtaque(indiceAtaque, enemigo);
    }
}