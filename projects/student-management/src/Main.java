import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.scene.control.Button;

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
        TextField ageField = new TextField();
        ageField.setPromptText("Εισάγετε την ηλικία");
        TextField firstGradeField = new TextField();
        firstGradeField.setPromptText("Εισάγετε τον πρώτο βαθμό");
        TextField secondGradeField = new TextField();
        secondGradeField.setPromptText("Εισάγετε τον δεύτερο βαθμό");


        Label resultLabel = new Label();

        title.setStyle("-fx-font-size: 24px;");
        title.setStyle(
                "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;"
        );

        Button calculateButton = new Button("Υπολογισμός");


            calculateButton.setOnAction(event -> {
            try {
                // Input
                String studentName = nameField.getText();
                int studentAge = Integer.parseInt(ageField.getText());
                double grade1 = Double.parseDouble(firstGradeField.getText());
                double grade2 = Double.parseDouble(secondGradeField.getText());

                //Validation

                if (studentName.isBlank()) {
                    resultLabel.setText("Παρακαλώ εισάγετε όνομα.");
                    return;
                }
                if (studentAge <= 0) {
                    resultLabel.setText("Μη έγκυρη ηλικία.");
                    return;
                }
                if (grade1 < 0 || grade1 > 20 || grade2 < 0 || grade2 > 20) {
                    resultLabel.setText("Παρακαλώ εισάγετε έγκυρους βαθμούς");
                    return;
                }

                // Process
                double averageGrade = (grade1 + grade2) / 2;

                String studentPassed;

                if (averageGrade >= 10) {
                    studentPassed = "Ο μαθητής πέρασε!";
                } else {
                    studentPassed = "Ο μαθητής δεν πέρασε.";
                }

                // Output
                resultLabel.setText(
                        "Όνομα: " + studentName +
                                "\nΗλικία: " + studentAge +
                                "\nΠρώτος βαθμός: " + grade1 +
                                "\nΔεύτερος βαθμός: " + grade2 +
                                "\nΜέσος όρος: " + averageGrade +
                                "\n" + studentPassed
                );
            } catch (NumberFormatException e) {

                resultLabel.setText("Παρακαλώ εισάγετε έγκυρα στοιχεία.");
            }
            });



        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                title,
                name, nameField,
                age, ageField,
                firstGrade, firstGradeField,
                secondGrade, secondGradeField,
                calculateButton, resultLabel
        );

        Scene scene = new Scene(root, 400, 500);

        stage.setTitle("Student Management System");
        stage.setScene(scene);
        stage.show();
    }

    static void main(String[] args) {
        launch(args);
    }
}
