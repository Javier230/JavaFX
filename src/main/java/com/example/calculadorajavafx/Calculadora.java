package com.example.calculadorajavafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Calculadora extends Application {

    private TextField pantalla;

    private double numero1;
    private String operador = "";

    @Override
    public void start(Stage escenario) {

        pantalla = new TextField();
        pantalla.setEditable(false);
        pantalla.setAlignment(Pos.CENTER_RIGHT);
        pantalla.setStyle("-fx-font-size: 25px;");

        GridPane teclado = new GridPane();
        teclado.setAlignment(Pos.CENTER);
        teclado.setHgap(10);
        teclado.setVgap(10);

        String[][] botones = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"C", "0", "=", "+"}
        };

        for (int fila = 0; fila < 4; fila++) {

            for (int columna = 0; columna < 4; columna++) {

                String texto = botones[fila][columna];

                Button boton = new Button(texto);

                boton.setPrefSize(65, 55);
                boton.setStyle("-fx-font-size: 18px;");

                boton.setOnAction(e -> procesarBoton(texto));

                teclado.add(boton, columna, fila);
            }
        }

        VBox principal = new VBox(15, pantalla, teclado);
        principal.setPadding(new Insets(20));
        principal.setAlignment(Pos.CENTER);

        Scene escena = new Scene(principal, 330, 350);

        escenario.setTitle("Calculadora JavaFX");
        escenario.setScene(escena);
        escenario.show();
    }

    private void procesarBoton(String texto) {

        if (texto.matches("[0-9]")) {

            pantalla.setText(pantalla.getText() + texto);

        } else if (texto.equals("C")) {

            pantalla.clear();
            numero1 = 0;
            operador = "";

        } else if (texto.equals("=")) {

            if (!pantalla.getText().isEmpty() && !operador.isEmpty()) {

                double numero2 = Double.parseDouble(pantalla.getText());
                double resultado = 0;

                switch (operador) {

                    case "+":
                        resultado = numero1 + numero2;
                        break;

                    case "-":
                        resultado = numero1 - numero2;
                        break;

                    case "*":
                        resultado = numero1 * numero2;
                        break;

                    case "/":

                        if (numero2 == 0) {
                            pantalla.setText("Error");
                            operador = "";
                            return;
                        }

                        resultado = numero1 / numero2;
                        break;
                }

                pantalla.setText(String.valueOf(resultado));
                operador = "";
            }

        } else {

            if (!pantalla.getText().isEmpty()) {

                numero1 = Double.parseDouble(pantalla.getText());
                operador = texto;
                pantalla.clear();
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

