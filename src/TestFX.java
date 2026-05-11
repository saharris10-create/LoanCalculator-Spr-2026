import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;

public class TestFX extends GridPane {

    // Labels
    private Label lblRate = new Label("Interest Rate (%):");
    private Label lblPayment = new Label("Payment Amount:");
    private Label lblPeriod = new Label("Loan Period (months):");
    private Label lblAmount = new Label("Loan Amount:");

    // TextFields
    private TextField txtRate = new TextField();
    private TextField txtPayment = new TextField();
    private TextField txtPeriod = new TextField();
    private TextField txtAmount = new TextField();

    // Button
    private Button btnCalculate = new Button("Calculate");
    private Button btnClear= new Button("Clear");

    // Constructor
    public TestFX() {
        setHgap(10);
        setVgap(20);

        setPadding(new Insets(20, 20, 20, 20)); // set padding
        txtPayment.setEditable(false); // payment is output only

        // Place elements in grid
        add(lblRate, 0, 0);
        add(txtRate, 1, 0);
        add(lblPeriod, 0, 1);
        add(txtPeriod, 1, 1);
        add(lblAmount, 0, 2);
        add(txtAmount, 1, 2);
        add(lblPayment, 0, 3);
        add(txtPayment, 1, 3);
        add(btnCalculate, 1, 4);
        add(btnClear, 1, 5);

        // Button action
        btnCalculate.setOnAction(e -> calculatePayment());

        MyHandler myHandler = new MyHandler();
        btnClear.setOnAction(myHandler);
    }

    private void calculatePayment() {
        try {
            double rate = Double.parseDouble(txtRate.getText()) / 100;
            int months = Integer.parseInt(txtPeriod.getText());
            double amount = Double.parseDouble(txtAmount.getText());

            double monthlyRate = rate / 12;
            double payment = (amount * monthlyRate) / (1 - Math.pow(1 + monthlyRate, -months));

            txtPayment.setText(String.format("%.2f", payment));
        } catch (NumberFormatException e) {
            txtPayment.setText("Invalid input");
        }
    }
    public void clearForm(){
        txtRate.setText("");
        txtPayment.setText("");
        txtPeriod.setText("");
        txtAmount.setText("");
    }

    public class MyHandler implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent e) {
            clearForm();
        }
    }

}