public class Dragon extends Enemigo {
    public Dragon() {
        super("Dragón", 100, 30, 10);
        agregarAtaque(new Ataque("Mordisco", 20));
        agregarAtaque(new Ataque("Garras de Fuego", 30));
        agregarAtaque(new Ataque("Llamarada", 40));
    }
}
