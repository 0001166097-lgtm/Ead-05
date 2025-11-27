public class LutadorLeve extends Lutador {
    public LutadorLeve(String nome) {
        super(nome, 80, 100, 15);
    }public void atacar(Lutador oponente) {
        int dano = this.forca;
        oponente.setVida(oponente.getVida() - dano);
        System.out.println("⚔️ " + this.nome + " (Leve) atacou " + oponente.getNome() + " Dano: " + dano);
    }


    public void especial(Lutador oponente) {
        if (this.energia >= 30) {
            this.energia -= 30;
            int dano = this.forca * 2;
            oponente.setVida(oponente.getVida() - dano);
            System.out.println(this.nome + " (Leve) usa Vento Veloz! Dano: " + dano);
        } else {
            System.out.println("Energia insuficiente para o especial.");
        }

    }


}