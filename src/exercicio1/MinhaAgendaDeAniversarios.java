package exercicio1;

import java.util.ArrayList;
import java.util.List;


public class MinhaAgendaDeAniversarios implements AgendaDeAniversarios {


    private List<Aniversariante> aniversariantes;


    public MinhaAgendaDeAniversarios() {
        this.aniversariantes = new ArrayList<>();
    }


    @Override
    public void adicionaNovoAniversariante(String nome, int dia, int mes) {
        Aniversariante novo = new Aniversariante(nome, dia, mes);
        this.aniversariantes.add(novo);
    }

    @Override
    public ArrayList<String> obterAniversariantesDoMes(int dia, int mes) {
        ArrayList<String> nomesDosAniversariantes = new ArrayList<>();
        for (Aniversariante aniv : this.aniversariantes) {
            if (aniv.getDataAniversario().getMes() == mes) {
                nomesDosAniversariantes.add(aniv.getNome());
            }
        }
        return nomesDosAniversariantes;
    }

    @Override
    public void removerAniversariante(String nomeAniversariante) {
        Aniversariante aniversarianteParaRemover = null;
        for (Aniversariante aniv : this.aniversariantes) {
            if (aniv.getNome().equals(nomeAniversariante)) {
                aniversarianteParaRemover = aniv;
                break;
            }
        }
        if (aniversarianteParaRemover != null) {
            this.aniversariantes.remove(aniversarianteParaRemover);
        }
    }
}