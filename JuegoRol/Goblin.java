public class Goblin extends Enemigo {
    public Goblin() {
        super("Goblin", 30, 10, 3);
        agregarAtaque(new Ataque("Golpe de Garrote", 5));
        agregarAtaque(new Ataque("Pedrada", 8));
        agregarAtaque(new Ataque("Golpe con Garra", 10));

        }
    }

   
