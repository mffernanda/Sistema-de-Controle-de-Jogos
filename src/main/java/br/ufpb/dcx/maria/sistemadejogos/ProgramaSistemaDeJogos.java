package br.ufpb.dcx.maria.sistemadejogos;

import java.util.List;
import java.util.Scanner;

public class ProgramaSistemaDeJogos {
    public static void main(String[] args) {
        SistemaDeJogos sistema = new SistemaDeJogos();

        Scanner leitor = new Scanner(System.in);
        boolean continuar = true;
        while(continuar){
            System.out.println("Digite uma opção:\n1.Cadastrar Jogo\n2.Pesquisar Jogo Por Categoria\n" +
                    "3.Pesquisar Jogo Por Nome\n4.Pesquisar Jogo Por Preço\n5.Pesquisar Se Jogo está Disponível\n" +
                    "6.Listar Jogos Cadastrados\n7.Sair");
            String opcao = leitor.nextLine();
            switch (opcao) {
                case "1":
                    System.out.println("Digite o código do jogo");
                    String codigoJogo = leitor.nextLine();
                    System.out.println("Digite o nome do jogo");
                    String nomeJogo = leitor.nextLine();
                    System.out.println("Digite o preço do jogo");
                    double precoJogo = Double.parseDouble(leitor.nextLine());
                    System.out.println("Digite a categoria do jogo");
                    String categoriaJogo = leitor.nextLine();
                    boolean jogoDisponivel = true;
                    try {
                        sistema.cadastrarJogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel);
                        System.out.println("Jogo Cadastrado Com Sucesso!");
                    } catch (JogoJaExisteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    System.out.println("Qual a categoria do jogo?");
                    String categoriaApesquisar = leitor.nextLine();
                    List<Jogo> jogosEncontrados = sistema.pesquisarJogosPorCategoria(categoriaApesquisar);
                    if (jogosEncontrados == null) {
                        System.out.println("Categoria não encontrada!");
                    } else {
                        for(Jogo j: jogosEncontrados){
                            System.out.println(j);
                            System.out.println();
                        }
                    }
                    break;
                case "3":
                    System.out.println("Qual o nome do jogo?");
                    String nomeApesquisar = leitor.nextLine();
                    List<Jogo> nomeEncontrado = sistema.pesquisarJogosPorNome(nomeApesquisar);
                    if (nomeEncontrado == null) {
                        System.out.println("Nome de Jogo Não Encontrado!");
                    } else {
                        System.out.println(nomeEncontrado.toString());
                    }
                    break;
                case "4":
                    System.out.println("Qual preço você deseja pesquisar?");
                    double precoApesquisar = Double.parseDouble(leitor.nextLine());
                    List<Jogo> precoEncontrado = sistema.pesquisarJogosPorPreco(precoApesquisar);
                    if (precoEncontrado == null) {
                        System.out.println("Preço de Jogo Não Encontrado!");
                    } else {
                        System.out.println(precoEncontrado.toString());
                    }
                    break;
                case "5":
                    try {
                        System.out.println("Digite o nome do jogo: ");
                        String nomeDoJogoApesquisar = leitor.nextLine();
                        sistema.pesquisarSeJogoEstaDisponivel(nomeDoJogoApesquisar);
                    } catch (JogoNaoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "7":
                    continuar = false;
            }
        }
    }
}







//        boolean sair = false;
//        while(!sair){
//                String opcao = JOptionPane.showInputDialog("SISTEMA DE CONTROLE DE JOGOS\nDigite uma das opções:\n" +
//                        "1.Cadastrar Jogo\n2.Pesquisar Jogo Por Categoria\n3.Pesquisar Jogo Por Nome\n4.Pesquisar Jogo Por Preço\n" +
//                        "5.Pesquisar Se Jogo está Disponível\n6.Sair");
//                if (opcao.equals("1")) {
//                    String codigoJogo = JOptionPane.showInputDialog("Digite o código do jogo");
//                    String nomeJogo = JOptionPane.showInputDialog("Digite o nome do jogo");
//                    double precoJogo = Double.parseDouble(JOptionPane.showInputDialog("Digite o preco do jogo"));
//                    String categoriaJogo = JOptionPane.showInputDialog("Digite a categoria do jogo");
//                    String jogoDisponivel = JOptionPane.showInputDialog("Digite se o jogo " +
//                            "está disponível/indisponível");
//                    try {
//                        sistema.cadastrarJogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel);
//                    } catch (JogoJaExisteException e) {
//                        throw new RuntimeException(e);
//                    }
//                    JOptionPane.showMessageDialog(null, "Jogo Cadastrado!");
//                } else if (opcao.equals("2")) {
//                    String categoriaApesquisar = JOptionPane.showInputDialog("Qual categoria do jogo?");
//                    List<Jogo> categoriaEncontrada = sistema.pesquisarJogosPorCategoria(categoriaApesquisar);
//                    if (categoriaEncontrada == null) {
//                        JOptionPane.showMessageDialog(null, "Categoria Não Encontrada!");
//                    } else {
//                        JOptionPane.showMessageDialog(null, categoriaEncontrada.toString());
//                    }
//                } else if (opcao.equals("3")) {
//                    String nomeApesquisar = JOptionPane.showInputDialog("Qual jogo você deseja pesquisar?");
//                    List<Jogo> nomeEncontrado = sistema.pesquisarJogosPorNome(nomeApesquisar);
//                    if (nomeEncontrado == null) {
//                        JOptionPane.showMessageDialog(null, "Jogo Não Encontrada!");
//                    } else {
//                        JOptionPane.showMessageDialog(null, nomeEncontrado.toString());
//                    }
//                } else if (opcao.equals("4")) {
//                    String precoApesquisar = JOptionPane.showInputDialog("Qual preço você deseja pesquisar?");
//                    List<Jogo> precoEncontrado = sistema.pesquisarJogosPorNome(precoApesquisar);
//                    if (precoApesquisar == null) {
//                        JOptionPane.showMessageDialog(null, "Valor Não Encontrado!");
//                    } else {
//                        JOptionPane.showMessageDialog(null, precoEncontrado.toString());
//                    }
//                } else if (opcao.equals("5")) {
//                    String resposta = JOptionPane.showInputDialog("Disponível? Sim/Não)");
//                    String estaDisponivel = sistema.pesquisarSeJogoEstaDisponivel(resposta);
//                    if (resposta == null) {
//                        JOptionPane.showMessageDialog(null, "Não foi possível obter sua informação");
//                    } else {
//                        JOptionPane.showMessageDialog(null, estaDisponivel.toString());
//                    }
//                } else if (opcao.equals("6")) {
//                    sair = true;
//                } else {
//                    JOptionPane.showMessageDialog(null, "Erro! Tente novamente..");
//                }
//            }
//        }
//    }
//}