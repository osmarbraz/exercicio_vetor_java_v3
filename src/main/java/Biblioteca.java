
import javax.swing.JOptionPane;

/**
 * Classe biblioteca. 
 */
public class Biblioteca {
    /**
     * Verifica se um valor existe no vetor.
     *
     * @param numeros
     * @param n
     */
    public static void verificaExistenciaValor(int[] numeros, int n) {
        int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor:"));
        for (int i = 0; i < n; i++) {
            if (numeros[i] == valor) {
                System.out.println("O valor " + valor + " existe no vetor.");
            }
        }
    }

    /**
     * Encontra a posição de um valor
     *
     * @param numeros
     * @param n
     */
    public static void encontraPosicaoValor(int[] numeros, int n) {
        int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor:"));
        for (int i = 0; i < n; i++) {
            if (numeros[i] == valor) {
                System.out.println("O valor " + valor + " foi encontrado na posição: " + i);
            }
        }
    }

    /**
     * Conta a ocorrêcia de um valor no vetor.
     *
     * @param numeros
     * @param n
     */
    public static void contaOcorrenciaoValor(int[] numeros, int n) {
        int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor:"));
        int cont = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] == valor) {
                cont++;
            }
        }
        System.out.println("O valor " + valor + " possui " + cont + " ocorrências");
    }

    /**
     * Encontra o menor valor do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void encontraMenorValor(int[] numeros, int n) {
        int menor = 0;
        for (int i = 1; i < n; i++) {
            if (numeros[i] < numeros[menor]) {
                menor = i;
            }
        }
        System.out.println("O menor valor é " + numeros[menor] + " na posição " + menor);
    }

    /**
     * Encontra o maior valor do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void encontraMaiorValor(int[] numeros, int n) {
        int maior = 0;
        for (int i = 1; i < n; i++) {
            if (numeros[i] > numeros[maior]) {
                maior = i;
            }
        }
        System.out.println("O maior valor é " + numeros[maior] + " na posição " + maior);
    }

    /**
     * Encontra o maior valor do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraValorCentral(int[] numeros, int n) {
        int meio = -1;
        if ((n % 2 == 0)) {
            meio = (n / 2 - 1);
        } else {
            meio = (n / 2);
        }
        System.out.println("Valor central e: " + numeros[meio] + " ná posição " + meio);
    }

    /**
     * Mostra o produto dos valores do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraProduto(int[] numeros, int n) {
        long produto = 1;
        for (int i = 0; i < n; i++) {
            produto *= numeros[i];
        }
        System.out.println("Produto do vetor é : " + produto);
    }

    /**
     * Mostra a soma dos valores positivos do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraSomaPositivo(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] > 0) {
                soma += numeros[i];
            }
        }
        System.out.println("Soma dos valores positivos do vetor: " + soma);
    }

    /**
     * Mostra a soma dos valores negativos do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraSomaNegativo(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] < 0) {
                soma += numeros[i];
            }
        }
        System.out.println("A soma dos valores negativos do vetor: " + soma);
    }

    /**
     * Mostra a soma dos valores pares do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraSomaPares(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) {
                soma += numeros[i];
            }
        }
        System.out.println("A soma dos valores pares do vetor: " + soma);
    }

    /**
     * Mostra a soma dos valores ímpares do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraSomaImpares(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 != 0) {
                soma += numeros[i];
            }
        }
        System.out.println("A soma dos valores ímpares do vetor: " + soma);
    }

    /**
     * Mostra a soma dos valores do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraSoma(int[] numeros, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += numeros[i];
        }
        System.out.println("A soma total dos valores do vetor: " + soma);
    }

    /**
     * Mostra a média dos valores do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraMedia(int[] numeros, int n) {
        double soma = 0;
        for (int i = 0; i < n; i++) {
            soma += numeros[i];
        }
        double media = soma / n;
        System.out.println("A média aritimética dos valores do vetor: " + media);
    }

    /**
     * Mostra valores maiores que a média dos valores do vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraMaioresMedia(int[] numeros, int n) {
        double soma = 0;
        for (int i = 0; i < n; i++) {
            soma += numeros[i];
        }
        double media = soma / n;

        System.out.println("Valores do vetor maiores que a média:");
        for (int i = 0; i < n; i++) {
            if (numeros[i] > media) {
                System.out.println(numeros[i]);
            }
        }
    }

    /**
     * Mostra vetor inverso.
     *
     * @param numeros
     * @param n
     */
    public static void mostraInverso(int[] numeros, int n) {
        System.out.println("Vetor inverso:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.println(numeros[i]);
        }
    }

    /**
     * Mostra vetor ordenado.
     *
     * @param numeros
     * @param n
     */
    public static void mostraOrdenado(int[] numeros, int n) {
        //Ordena o vetor
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int aux = numeros[i];
                numeros[i] = numeros[j];
                numeros[j] = aux;
            }
        }
        System.out.println("Vetor ordenado:");
        for (int i = 0; i < n; i++) {
            System.out.println(numeros[i]);
        }
    }

    /**
     * Mostra vetor.
     *
     * @param numeros
     * @param n
     */
    public static void mostraVetor(int[] numeros, int n) {
        System.out.println("Vetor:");
        for (int i = 0; i < n; i++) {
            System.out.println(numeros[i]);
        }
    }
}
