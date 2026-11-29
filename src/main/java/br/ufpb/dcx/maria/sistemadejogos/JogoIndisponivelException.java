package br.ufpb.dcx.maria.sistemadejogos;

public class JogoIndisponivelException extends Exception{
    public JogoIndisponivelException(String mensagem){
        super(mensagem);
    }

    public JogoIndisponivelException(){
        super("ERRO: Jogo não está disponível no sistema!");
    }
}