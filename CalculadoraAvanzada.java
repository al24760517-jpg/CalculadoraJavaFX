import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculadoraAvanzada extends Application {
    private TextField pantalla = new TextField();
    private double valor1 = 0;
    private String operador = "";
    private boolean nuevoNumero = true;

    @Override
    public void start(Stage primaryStage) {
        pantalla.setEditable(false);
        pantalla.setAlignment(Pos.CENTER_RIGHT);
        pantalla.setStyle("-fx-font-size: 22px;");

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(20));

        String[] botones = {"7","8","9","/", "4","5","6","*", "1","2","3","-", "0","C","=","+"};
        int f = 0, c = 0;
        for (String t : botones) {
            Button btn = new Button(t);
            btn.setPrefSize(60, 60);
            btn.setOnAction(e -> manejarEntrada(t));
            grid.add(btn, c, f);
            c++; if (c > 3) { c = 0; f++; }
        }

        VBox layout = new VBox(15, pantalla, grid);
        layout.setAlignment(Pos.CENTER);
        Scene scene = new Scene(layout, 320, 450);
        primaryStage.setTitle("Calculadora ITE");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void manejarEntrada(String t) {
        if ("0123456789".contains(t)) {
            if (nuevoNumero) { pantalla.clear(); nuevoNumero = false; }
            pantalla.appendText(t);
        } else if (t.equals("C")) {
            pantalla.clear(); valor1 = 0; nuevoNumero = true;
        } else if (t.equals("=")) {
            double valor2 = Double.parseDouble(pantalla.getText());
            pantalla.setText(String.valueOf(operar(valor1, valor2, operador)));
            nuevoNumero = true;
        } else {
            operador = t;
            valor1 = Double.parseDouble(pantalla.getText());
            nuevoNumero = true;
        }
    }

    private double operar(double a, double b, String op) {
        switch(op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return b != 0 ? a / b : 0;
            default: return 0;
        }
    }

    public static void main(String[] args) { launch(args); }
}
