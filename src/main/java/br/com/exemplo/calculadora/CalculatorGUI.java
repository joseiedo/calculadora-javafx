package br.com.exemplo.calculadora;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * Uma calculadora simples feita com JavaFX, criada totalmente via código.
 *
 * Este exemplo mostra como:
 * - Criar uma janela (Stage)
 * - Montar o layout dos botões com GridPane
 * - Controlar as ações dos botões
 *
 * Tudo está escrito de forma simples para facilitar o entendimento.
 */
public class CalculatorGUI extends Application {

    // Campo onde aparecem os números e resultados
    private TextField visor;

    // Guarda o primeiro número antes da operação
    private double primeiroNumero = 0;

    // Guarda o operador atual (+, -, *, /)
    private String operador = "";

    // Indica se o próximo número digitado deve começar do zero
    private boolean iniciarNovoNumero = true;

    /**
     * Ponto de entrada da aplicação JavaFX.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Método principal chamado automaticamente quando o app inicia.
     * Aqui criamos toda a interface da calculadora.
     */
    @Override
    public void start(Stage palco) {
        criarVisor();
        GridPane grade = criarGrade();
        criarBotoes(grade);
        mostrarJanela(palco, grade);
    }

    /**
     * Cria o campo de texto (visor) onde os números e resultados aparecem.
     */
    private void criarVisor() {
        visor = new TextField();
        visor.setEditable(false); // Impede digitação manual
        visor.setPrefHeight(50);
    }

    /**
     * Cria a grade que organiza os botões e o visor.
     */
    private GridPane criarGrade() {
        GridPane grade = new GridPane();
        grade.setAlignment(Pos.CENTER);
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setPadding(new Insets(10));
        grade.add(visor, 0, 0, 4, 1); // O visor ocupa 4 colunas
        return grade;
    }

    /**
     * Cria todos os botões da calculadora e adiciona à grade.
     */
    private void criarBotoes(GridPane grade) {
        // Botões organizados em linhas e colunas
        String[][] botoes = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"0", "C", "=", "+"}
        };

        for (int linha = 0; linha < botoes.length; linha++) {
            for (int coluna = 0; coluna < botoes[linha].length; coluna++) {
                String texto = botoes[linha][coluna];
                Button botao = new Button(texto);
                botao.setPrefSize(60, 60);
                botao.setOnAction(e -> tratarClique(texto));
                grade.add(botao, coluna, linha + 1);
            }
        }
    }

    /**
     * Mostra a janela principal com a calculadora.
     */
    private void mostrarJanela(Stage palco, GridPane grade) {
        palco.setScene(new Scene(grade, 300, 350));
        palco.setTitle("Calculadora JavaFX (Programática)");
        palco.show();
    }

    /**
     * Trata o clique de um botão, de acordo com o texto nele.
     */
    private void tratarClique(String texto) {
        if (ehNumero(texto)) {
            tratarNumero(texto);
        } else if (ehOperador(texto)) {
            tratarOperador(texto);
        } else if (texto.equals("=")) {
            calcularResultado();
        } else if (texto.equals("C")) {
            limparTudo();
        }
    }

    /**
     * Verifica se o botão representa um número.
     */
    private boolean ehNumero(String texto) {
        return texto.equals("0") || texto.equals("1") || texto.equals("2") ||
                texto.equals("3") || texto.equals("4") || texto.equals("5") ||
                texto.equals("6") || texto.equals("7") || texto.equals("8") ||
                texto.equals("9");
    }

    /**
     * Verifica se o botão representa um operador matemático.
     */
    private boolean ehOperador(String texto) {
        return texto.equals("+") || texto.equals("-") ||
                texto.equals("*") || texto.equals("/");
    }

    /**
     * Quando o usuário digita um número.
     */
    private void tratarNumero(String numero) {
        if (iniciarNovoNumero) {
            visor.clear();
            iniciarNovoNumero = false;
        }
        visor.appendText(numero);
    }

    /**
     * Quando o usuário escolhe um operador (+, -, *, /).
     */
    private void tratarOperador(String op) {
        if (!visor.getText().isEmpty()) {
            primeiroNumero = Double.parseDouble(visor.getText());
            operador = op;
            iniciarNovoNumero = true;
        }
    }

    /**
     * Quando o usuário pressiona o botão "=".
     */
    private void calcularResultado() {
        if (operador.isEmpty() || visor.getText().isEmpty()) return;

        double segundoNumero = Double.parseDouble(visor.getText());
        double resultado = CalculatoraImpl.calcular(operador, primeiroNumero, segundoNumero);

        visor.setText(String.valueOf(resultado));
        operador = "";
        iniciarNovoNumero = true;
    }

    /**
     * Limpa o visor e reinicia o estado da calculadora.
     */
    private void limparTudo() {
        visor.clear();
        primeiroNumero = 0;
        operador = "";
        iniciarNovoNumero = true;
    }
}
