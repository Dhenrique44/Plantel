public class Formacao {
    private Posicao[] posicoes;
    private String codigo;

    public Formacao(Posicao[] posicoes, String codigo) {
        this.posicoes = posicoes;
        this.codigo = codigo;
    }

    public Posicao[] getPosicoes() {
        return posicoes;
    }

    public void setPosicoes(Posicao[] posicoes) {
        this.posicoes = posicoes;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
