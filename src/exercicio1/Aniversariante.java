package exercicio1;

public class Aniversariante {
    private String nome;
    private DataAniversario dataAniversario;


    public Aniversariante(String nome, int dia, int mes) {
        this.nome = nome;
        this.dataAniversario = new DataAniversario(dia, mes);
    }


    public Aniversariante(String nome, DataAniversario dataAniversario) {
        this.nome = nome;
        this.dataAniversario = dataAniversario;
    }


    public String getNome() {
        return nome;
    }

    public DataAniversario getDataAniversario() {
        return dataAniversario;
    }


    @Override
    public boolean equals(Object outroObjeto) {

        if (this == outroObjeto) {
            return true;
        }


        if (outroObjeto == null || !(outroObjeto instanceof Aniversariante)) {
            return false;
        }


        Aniversariante outroAniversariante = (Aniversariante) outroObjeto;

        boolean nomesSaoIguais = this.nome.equals(outroAniversariante.nome);
        boolean datasSaoIguais = this.dataAniversario.equals(outroAniversariante.dataAniversario);

        return nomesSaoIguais && datasSaoIguais;
    }
}