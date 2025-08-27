package exercicio2;

public class ProgramaDeFiguras {
    public static void main(String[] args) {
        GerenteDeFiguras gerente = new GerenteDeFiguras();

        // Adicionando triângulo
        Triangulo t1 = new Triangulo(2.0, 3.0);
        gerente.adicionaFigura(t1);

        // Adicionando losangos
        Losango l1 = new Losango(4.0, 5.0);
        Losango l2 = new Losango(6.0, 3.0);
        gerente.adicionaFigura(l1);
        gerente.adicionaFigura(l2);

        // Imprimindo os nomes das figuras
        System.out.println("Figuras cadastradas:");
        gerente.imprimeFiguras();

        // Imprimindo área total
        double areaTotal = gerente.calculaAreaTotal();
        System.out.println("Área total das figuras: " + areaTotal);

        // Imprimindo maior área entre as figuras
        double maiorArea = gerente.getMaiorAreaDeFigura();
        System.out.println("Maior área entre as figuras: " + maiorArea);
    }
}
