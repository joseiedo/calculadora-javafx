module br.com.exemplo.calculadora {
    requires javafx.controls;
    requires javafx.fxml;


    opens br.com.exemplo.calculadora to javafx.fxml;
    exports br.com.exemplo.calculadora;
}