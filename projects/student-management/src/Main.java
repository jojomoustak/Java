import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label title = new Label("Στοιχεία μαθητή");
        Label name = new Label("Όνομα μαθητή: ");
        Label age = new Label("Ηλικία μαθητή");
        Label firstGrade = new Label("Πρώτος βαθμός:");
        Label secondGrade = new Label("Δεύτερος βαθμός:");

        TextField nameField = new TextField();
        nameField.setPromptText("Εισάγετε όνομα");


        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        root.getChildren().addAll(title, name, age, firstGrade, secondGrade);

        Scene scene = new Scene(root, 400, 500);

        stage.setTitle("Student Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
