public class Jogador {
    private String nome;
    private int ger;
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getGer() {
        return ger;
    }
    public void setGer(int ger) {
        this.ger = ger;
    }

    public Jogador(String nome, int ger) {
        this.nome = nome;
        this.ger = ger;
    }
}
