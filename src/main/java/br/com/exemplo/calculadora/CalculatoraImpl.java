package br.com.exemplo.calculadora;

/**
 * Classe responsável por realizar os cálculos da calculadora.
 *
 * Essa classe é separada da interface gráfica (GUI) para deixar o código
 * mais organizado e fácil de entender. Assim, a interface apenas coleta
 * os dados (números e operador), e esta classe faz a conta.
 */
public class CalculatoraImpl {

    /**
     * Realiza o cálculo com base no operador e nos dois números fornecidos.
     *
     * @param operador       o símbolo da operação (por exemplo: "+", "-", "*", "/")
     * @param primeiroNumero o primeiro número da operação
     * @param segundoNumero  o segundo número da operação
     * @return o resultado da operação matemática
     */
    public static double calcular(String operador, double primeiroNumero, double segundoNumero) {
        return 0;
    }
}
