// Classe principal (consumidor)
public class consumidor {
    public static void main(String[] args) {

        CadeiaDeAprovacao cadeia = new CadeiaDeAprovacao();

        System.out.println("=== Teste 1 ===");
        cadeia.processarRequisicao(300);

        System.out.println("\n=== Teste 2 ===");
        cadeia.processarRequisicao(1500);

        System.out.println("\n=== Teste 3 ===");
        cadeia.processarRequisicao(8000);

        System.out.println("\n=== Teste 4 ===");
        cadeia.processarRequisicao(20000);
    }
}

