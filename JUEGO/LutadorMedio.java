public class LutadorMedio extends Lutador {
    public LutadorMedio(String nome) {
        super(nome, 100, 100, 20);
    }
    public void atacar(Lutador oponente) {
        int dano = this.forca;
        oponente.setVida(oponente.getVida() - dano);
        System.out.println("⚔️ " + this.nome + " (Médio) atacou " + oponente.getNome() + " Dano: " + dano);
    }public void especial(Lutador oponente) {
        if (this.energia >= 40) {
            this.energia -= 40;
            int dano = this.forca * 2 + 10;
            oponente.setVida(oponente.getVida() - dano);
            System.out.println( this.nome + " (Médio) usa Punho Forte! Dano: " + dano);
        } else {
            System.out.println("Energia insuficiente para o especial.");

        }
    }

}