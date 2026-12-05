package br.ufpb.dcx.maria.sistemadejogos;
import javax.swing.*;
import java.util.List;

public class ProgramaSistemaDeJogos {
    public static void main(String[] args) throws JogoJaExisteException, JogoNaoExisteException {
        SistemaDeJogos sistema = new SistemaDeJogos() {

            boolean sair = false;
        while(!sair){
                String opcao = JOptionPane.showInputDialog("SISTEMA DE CONTROLE DE JOGOS\nDigite uma das opções:\n" +
                        "1.Cadastrar Jogo\n2.Pesquisar Jogo Por Categoria\n3.Pesquisar Jogo Por Nome\n4.Pesquisar Jogo Por Preço\n" +
                        "5.Pesquisar Se Jogo está Disponível\n6.Sair");
                if (opcao.equals("1")) {
                    String codigoJogo = JOptionPane.showInputDialog("Digite o código do jogo");
                    String nomeJogo = JOptionPane.showInputDialog("Digite o nome do jogo");
                    double precoJogo = Double.parseDouble(JOptionPane.showInputDialog("Digite o preco do jogo"));
                    String categoriaJogo = JOptionPane.showInputDialog("Digite a catgoria do jogo");
                    String jogoDisponivel = JOptionPane.showInputDialog("Digite se o jogo " +
                            "está disponível/indisponível");
                    sistema.cadastrarJogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel);
                    JOptionPane.showMessageDialog(null, "Jogo Cadastrado!");
                } else if (opcao.equals("2")) {
                    String categoriaApesquisar = JOptionPane.showInputDialog("Qual categoria do jogo?");
                    List<Jogo> categoriaEncontrada = sistema.pesquisarJogosPorCategoria(categoriaApesquisar);
                    if (categoriaEncontrada == null) {
                        JOptionPane.showMessageDialog(null, "Categoria Não Encontrada!");
                    } else {
                        JOptionPane.showMessageDialog(null, categoriaEncontrada.toString());
                    }
                } else if (opcao.equals("3")) {
                    String nomeApesquisar = JOptionPane.showInputDialog("Qual jogo você deseja pesquisar?");
                    List<Jogo> nomeEncontrado = sistema.pesquisarJogosPorNome(nomeApesquisar);
                    if (nomeEncontrado == null) {
                        JOptionPane.showMessageDialog(null, "Jogo Não Encontrada!");
                    } else {
                        JOptionPane.showMessageDialog(null, nomeEncontrado.toString());
                    }
                } else if (opcao.equals("4")) {
                    String precoApesquisar = JOptionPane.showInputDialog("Qual preço você deseja pesquisar?");
                    List<Jogo> precoEncontrado = sistema.pesquisarJogosPorNome(precoApesquisar);
                    if (precoApesquisar == null) {
                        JOptionPane.showMessageDialog(null, "Valor Não Encontrado!");
                    } else {
                        JOptionPane.showMessageDialog(null, precoEncontrado.toString());
                    }
                } else if (opcao.equals("5")) {
                    String resposta = JOptionPane.showInputDialog("Disponível? Sim/Não)");
                    String estaDisponivel = sistema.pesquisarSeJogoEstaDisponivel(resposta);
                    if (resposta == null) {
                        JOptionPane.showMessageDialog(null, "Não foi possível obter sua informação");
                    } else {
                        JOptionPane.showMessageDialog(null, estaDisponivel.toString());
                    }
                } else if (opcao.equals("6")) {
                    sair = false;
                } else {
                    JOptionPane.showMessageDialog(null, "Erro! Tente novamente..");
                }
            }
        };
    }
}