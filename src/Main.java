import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        TestFX form = new TestFX(); // use your UI
        Scene scene = new Scene(form, 350, 350);
        stage.setScene(scene);
        stage.setTitle("Loan Calculator");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}