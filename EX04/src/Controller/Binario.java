package Controller;

public class Binario {

    // Construtor
    public Binario() {
        super();
    }

    public String converterParaBinario(int n) {

        /*
         * Quando n for menor que 2 (0 ou 1),
         * já temos o último dígito da conversão.
         */
        if (n < 2) {
            return String.valueOf(n);
        }

        /*
         * O binário de n é igual ao:
         * binário de (n / 2)
         * +
         * resto da divisão (n % 2).
         */
        return converterParaBinario(n / 2) + String.valueOf(n % 2);
    }
}