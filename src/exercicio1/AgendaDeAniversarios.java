package exercicio1;

import java.util.ArrayList;


public interface AgendaDeAniversarios {

    void adicionaNovoAniversariante(String nome, int dia, int mes);

    ArrayList<String> obterAniversariantesDoMes(int dia, int mes);

    void removerAniversariante(String nomeAniversariante);

}