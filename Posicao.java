public class Posicao {
    private String nome;
    private Jogador jogador;
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Jogador getJogador() {
        return jogador;
    }
    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }
    
    public Posicao(String nome, Jogador jogador) {
        this.nome = nome;
        this.jogador = jogador;
    }

}
