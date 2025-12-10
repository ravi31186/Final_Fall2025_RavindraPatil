package application;
	
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;


public class MyMainApplication extends Application {
	@Override
	public void start(Stage primaryStage) {
		GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setHgap(10);
        root.setVgap(10);

        Label lblName = new Label("Full Name:");
        TextField txtName = new TextField();

        Label lblContact = new Label("Contact No:");
        TextField txtContact = new TextField();

        Label lblEdu = new Label("Education:");
        ComboBox<String> cmbEdu = new ComboBox<>();
        cmbEdu.getItems().addAll("Masters", "Bachelors", "College Diploma");

        Label lblDate = new Label("Date:");
        DatePicker dpDate = new DatePicker();

        Label lblSalary = new Label("Salary:");
        TextField txtSalary = new TextField();

        Button btnSubmit = new Button("Submit");
        
        root.add(lblName, 0, 0);
        root.add(txtName, 1, 0);

        root.add(lblContact, 0, 1);
        root.add(txtContact, 1, 1);

        root.add(lblEdu, 0, 2);
        root.add(cmbEdu, 1, 2);

        root.add(lblDate, 0, 3);
        root.add(dpDate, 1, 3);

        root.add(lblSalary, 0, 4);
        root.add(txtSalary, 1, 4);

        root.add(btnSubmit, 1, 5);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
