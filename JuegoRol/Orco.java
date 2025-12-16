public class Orco extends Enemigo {
    public Orco() {
        super("Orco", 50, 15, 5);
        agregarAtaque(new Ataque("Fuerza Bruta", 10));
        agregarAtaque(new Ataque("Garras Afiladas", 20));
        agregarAtaque(new Ataque("Embestida", 30));
    }
    }

    
