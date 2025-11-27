public class LutadorPesado extends Lutador {
    public LutadorPesado(String nome) {
        super(nome, 120, 100, 25); // maior vida, maior dano
    }public void atacar(Lutador oponente) {
        int dano = this.forca;
        oponente.setVida(oponente.getVida() - dano);
        System.out.println("⚔️ " + this.nome + " (Pesado) atacou " + oponente.getNome() + " Dano:" + dano);
    }public void especial(Lutador oponente) {
        if (this.energia >= 50) {
            this.energia -= 50;

            int dano = this.forca * 3;
            oponente.setVida(oponente.getVida() - dano);
            System.out.println(this.nome + " (Pesado) usa Esmagador! Dano: " + dano);
        } else {

            System.out.println("Energia insuficiente para o especial!");

         }
    }

}