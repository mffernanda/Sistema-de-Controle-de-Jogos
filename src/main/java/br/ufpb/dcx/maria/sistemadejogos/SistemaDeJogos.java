package br.ufpb.dcx.maria.sistemadejogos;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaDeJogos implements SistemaControleDeJogos {
    private List<Jogo> jogos;

    public SistemaDeJogos() {
        this.jogos = new ArrayList<>();
    }

    @Override
    public void cadastrarJogo(String codigoJogo, String nomeJogo, double precoJogo, String categoriaJogo, String jogoDisponivel) throws JogoJaExisteException {
        for(Jogo j: jogos){
            if(j.getCodigoJogo().equals(codigoJogo)){
                throw new JogoJaExisteException("Jogo já existe no sistema!");
            }
        }
        jogos.add(new Jogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel));
    }

    public List<Jogo> pesquisarJogosPorCategoria(String categoriaJogo) {
        List<Jogo> jogosPorCategoria = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getCategoriaJogo().equals(categoriaJogo)) {
                return jogosPorCategoria;
            }
        }
    }

    public List<Jogo> pesquisarJogosPorNome(String nomeJogo) {
        List<Jogo> jogosPorNome = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getNomeJogo().equals(nomeJogo)) {
                return jogosPorNome;
            }
        }
    }

    public List<Jogo> pesquisarJogosPorPreco(double precoJogo) {
        List<Jogo> jogosPorPreco = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getPrecoJogo() == precoJogo){
                jogosPorPreco.add(j);
            }
        }
        return jogosPorPreco;
    }

    public String pesquisarSeJogoEstaDisponivel(String jogoDisponivel) throws JogoIndisponivelException {
        for (Jogo j : this.jogos) {
            if (j.getJogoDisponivel().equalsIgnoreCase("sim")) {
                return jogoDisponivel;
            } else
                throw new JogoIndisponivelException("O jogo não está disponível");
            }
        }
    }
}