import java.util.ArrayList;

public abstract class Personaje {
    protected String nombre;
    protected int vida;
    protected int ataque;
    protected int defensa;
    protected int experiencia;
    protected int nivel;
    protected ArrayList<Objeto> inventario;
    protected ArrayList<Ataque> ataques;

    public Personaje(String nombre, int vida, int ataque, int defensa) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.experiencia = 0;
        this.nivel = 1;
        this.inventario = new ArrayList<>();
        this.ataques = new ArrayList<>();
    }

    public abstract void atacar(Personaje enemigo);

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void mostrarEstado() {
        System.out.println("Nombre: " + nombre + ", Vida: " + vida + ", Ataque: " + ataque + ", Defensa: " + defensa + ", Experiencia: " + experiencia + ", Nivel: " + nivel);
        System.out.println("Inventario: ");
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println(i + 1 + ". " + inventario.get(i).nombre);
        }
    }

    public void usarObjeto(int indice) {
        if (indice >= 0 && indice < inventario.size()) {
            Objeto objeto = inventario.get(indice);
            objeto.usar(this);
            inventario.remove(indice);
        } else {
            System.out.println("Índice de objeto no válido.");
        }
    }

    public void agregarObjeto(Objeto objeto) {
        inventario.add(objeto);
    }

    public void ganarExperiencia(int cantidad) {
        experiencia += cantidad;
        System.out.println(nombre + " gana " + cantidad + " de experiencia.");
        verificarNivel();
    }

    private void verificarNivel() {
        if (experiencia >= nivel * 100) {
            nivel++;
            ataque += 5;
            defensa += 2;
            vida += 10;
            System.out.println(nombre + " ha subido al nivel " + nivel + "!");
        }
    }

    public void agregarAtaque(Ataque ataque) {
        ataques.add(ataque);
    }

    public void usarAtaque(int indice, Personaje enemigo) {
        if (indice >= 0 && indice < ataques.size()) {
            Ataque ataque = ataques.get(indice);
            int dano = ataque.getPoder() + this.ataque - enemigo.defensa;
            if (dano > 0) {
                enemigo.vida -= dano;
                System.out.println(this.nombre + " usa " + ataque.getNombre() + " contra " + enemigo.getNombre() + " y causa " + dano + " de daño.");
            } else {
                System.out.println(enemigo.nombre + " se defiende completamente.");
            }
        } else {
            System.out.println("Índice de ataque no válido.");
        }
    }

    public ArrayList<String> getAtaquesDisponibles() {
        ArrayList<String> listaAtaques = new ArrayList<>();
        for (Ataque ataque : ataques) {
            listaAtaques.add(ataque.getNombre());
        }
        return listaAtaques;
    }

    private boolean defendiendo = false;

    
    public void defender() {
        this.defendiendo = true;
        System.out.println(this.getNombre() + " se está defendiendo. El próximo ataque recibirá menos daño.");
    }

   
    public void recibirDaño(int daño) {
        if (defendiendo) {
            daño = Math.max(daño / 2, 1); 
            System.out.println(this.getNombre() + " se defiende y recibe " + daño + " de daño.");
            defendiendo = false; 
        } else {
            System.out.println(this.getNombre() + " recibe " + daño + " de daño.");
        }
        this.vida -= daño;
        if (this.vida < 0) {
            this.vida = 0;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public int getNivel() {
        return nivel;
    }

    public ArrayList<Objeto> getInventario() {
        return inventario;
    }

    public ArrayList<Ataque> getAtaques() {
        return ataques;
    }
}
