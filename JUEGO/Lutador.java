import java.util.Random;

public abstract class Lutador {
    protected String nome;
    protected int vida;
    protected int energia;
    protected int forca;
    public Lutador(String nome, int vida, int energia, int forca) {
        this.nome = nome;
        this.vida = vida;
        this.energia = energia;
        this.forca = forca;
    }
    public abstract void atacar(Lutador oponente);
    public abstract void especial(Lutador oponente);
    public void defender() {
        System.out.println("🛡️ " + this.nome + " defendeu e recuperou energia.");

        this.energia += 10;
        if (this.energia > 100) this.energia = 100;

    }public void mostrarStatus() {
        System.out.println("===Status de " + this.nome + " ---");
        System.out.println("Vida: " + this.vida);
        System.out.println(" Energia: " + this.energia);

    }public boolean estaVivo() {
        return this.vida > 0;
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = vida; }
    public int getEnergia() { return energia; }
}