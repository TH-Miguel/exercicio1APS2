package exercicio1;


public class DataAniversario {
    private int dia;
    private int mes;

    public DataAniversario(int dia, int mes) {
        this.dia = dia;
        this.mes = mes;
    }

    public int getMes() {
        return mes;
    }

    // usando o método equals para comparar as duas datas
    public boolean equals(Object outroObjeto) {
        // faz a verificação se o outro objeto é do tipo DataAniversario
        if (outroObjeto instanceof DataAniversario) {
            DataAniversario outraData = (DataAniversario) outroObjeto;
            //  e retorna true se o dia e o mês forem iguais
            return this.dia == outraData.dia && this.mes == outraData.mes;
        }
        return false;
    }
}