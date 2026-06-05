import java.util.Scanner;

public class AplicacaoDados {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Quantos dados você quer sortear? (Pressione Enter para sortear apenas 1): ");
        String entrada = scanner.nextLine().trim();
        
        int quantidadeDeDados = 1; // Valor padrão caso o usuário não digite nada
        
        // Verifica se o usuário digitou alguma coisa
        if (!entrada.isEmpty()) {
            try {
                quantidadeDeDados = Integer.parseInt(entrada);
                if (quantidadeDeDados <= 0) {
                    System.out.println("Número inválido. Sorteando 1 dado por padrão.");
                    quantidadeDeDados = 1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Sorteando 1 dado por padrão.");
                quantidadeDeDados = 1;
            }
        }
        
        System.out.println("\n--- Rolando " + quantidadeDeDados + " dado(s) ---");
        
        // Loop para sortear e desenhar a quantidade de dados solicitada
        for (int i = 1; i <= quantidadeDeDados; i++) {
            // Math.random() gera um double entre 0.0 e 0.999...
            // Multiplicando por 6 temos de 0.0 a 5.999...
            // (int) converte para inteiro (0 a 5). Somando 1, temos de 1 a 6.
            int valorSorteado = (int) (Math.random() * 6) + 1;
            
            System.out.println("\nDado #" + i + " - Resultado: " + valorSorteado);
            desenharDado(valorSorteado);
        }
        
        scanner.close();
    }
    
    // Método para desenhar a face do dado de acordo com o número
    public static void desenharDado(int valor) {
        System.out.println(" +-------+ ");
        switch (valor) {
            case 1:
                System.out.println(" |       | ");
                System.out.println(" |   * | ");
                System.out.println(" |       | ");
                break;
            case 2:
                System.out.println(" | * | ");
                System.out.println(" |       | ");
                System.out.println(" |     * | ");
                break;
            case 3:
                System.out.println(" | * | ");
                System.out.println(" |   * | ");
                System.out.println(" |     * | ");
                break;
            case 4:
                System.out.println(" | * * | ");
                System.out.println(" |       | ");
                System.out.println(" | * * | ");
                break;
            case 5:
                System.out.println(" | * * | ");
                System.out.println(" |   * | ");
                System.out.println(" | * * | ");
                break;
            case 6:
                System.out.println(" | * * | ");
                System.out.println(" | * * | ");
                System.out.println(" | * * | ");
                break;
            default:
                System.out.println(" |  ???  | ");
                break;
        }
        System.out.println(" +-------+ ");
    }
}