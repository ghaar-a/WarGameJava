// Missao.java
// Tipo abstrato de dados para missões. Interface para polimorfismo e extensibilidade.
// Diferentes tipos de missão podem implementar esta interface.

public interface Mission {
    boolean estaCompleta(Player jogador); // Verifica condição de vitória da missão
    String getDescricao();                // Descrição da missão
}

// Exemplo de implementação: Conquistar certo número de territórios
class MissaoConquistarTerritorios implements Mission {
    private int territoriosAlvo;

    public MissaoConquistarTerritorios(int alvo) {
        this.territoriosAlvo = alvo;
    }

    @Override
    public boolean estaCompleta(Player jogador) {
        return jogador.getTerritorios().size() >= territoriosAlvo;
    }

    @Override
    public String getDescricao() {
        return "Conquistar pelo menos " + territoriosAlvo + " territórios.";
    }
}

// Outro exemplo: Eliminar um jogador específico
class MissaoEliminarJogador implements Mission {
    private Player jogadorAlvo;

    public MissaoEliminarJogador(Player alvo) {
        this.jogadorAlvo = alvo;
    }

    @Override
    public boolean estaCompleta(Player jogador) {
        return !jogadorAlvo.estaAtivo();
    }

    @Override
    public String getDescricao() {
        return "Eliminar o jogador " + jogadorAlvo.getNome() + ".";
    }
}