package br.ufpb.dcx.maria.sistemadejogos;

import java.util.ArrayList;
import java.util.List;

public abstract class SistemaDeJogos implements SistemaControleDeJogos  {
    private List<Jogo> jogos;

    public SistemaDeJogos() {
        this.jogos = new ArrayList<>();
    }

    @Override
    public void cadastrarJogo(String codigoJogo, String nomeJogo, double precoJogo, String categoriaJogo, String jogoDisponivel) throws JogoJaExisteException {
        for (Jogo j : jogos) {
            if (j.getCodigoJogo().equals(codigoJogo)) {
                throw new JogoJaExisteException("Jogo já existe no sistema!");
            }
        }
        jogos.add(new Jogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel));
    }

    public List<Jogo> pesquisarJogosPorCategoria(String categoriaJogo) {
        List<Jogo> jogosPorCategoria = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getCategoriaJogo().equals(categoriaJogo)) {
                jogosPorCategoria.add(j);
            }
        }
        return jogosPorCategoria;
    }

    public List<Jogo> pesquisarJogosPorNome(String nomeJogo) {
        List<Jogo> jogosPorNome = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getNomeJogo().equals(nomeJogo)) {
                jogosPorNome.add(j);
            }
        }
        return jogosPorNome;
    }

    public List<Jogo> pesquisarJogosPorPreco(double precoJogo) {
        List<Jogo> jogosPorPreco = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getPrecoJogo() == precoJogo) {
                jogosPorPreco.add(j);
            }
        }
        return jogosPorPreco;
    }

    public String pesquisarSeJogoEstaDisponivel(String nomeJogo, String jogoDisponivel) throws JogoNaoExisteException {
        for (Jogo j : this.jogos) {
            if (j.getNomeJogo().equalsIgnoreCase(nomeJogo)) {
                if ("sim".equalsIgnoreCase(j.getJogoDisponivel())) {
                    return "O jogo" + j.getNomeJogo() + "está disponível";
                } else {
                    return "O jogo" + j.getNomeJogo() + "não está disponível";
                }
            }
        }
        throw new JogoNaoExisteException("ERRO: O jogo não existe no sistema!");
    }
}