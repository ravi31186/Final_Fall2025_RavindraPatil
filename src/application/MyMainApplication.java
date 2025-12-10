package application;
	
import java.sql.*;
import java.time.LocalDate;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.geometry.Pos;

public class MyMainApplication extends Application {
	@Override
	public void start(Stage primaryStage) {
		
		VBox main = new VBox(12);
        main.setPadding(new Insets(20));

        Image img = new Image(getClass().getResource("CodeCraftersLogo.png").toExternalForm());
        ImageView logo = new ImageView(img);
        logo.setFitHeight(60);
        logo.setPreserveRatio(true);

        Label title = new Label("Employment Application");
        title.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-size: 24; -fx-font-weight: bold; -fx-padding: 10 20 10 20;");


        VBox header = new VBox(5, logo, title);
        header.setAlignment(Pos.CENTER);

        Label personalLbl = new Label("Personal Information");
        personalLbl.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 5;");

        TextField txtName = new TextField();
        TextField txtAddress = new TextField();
        TextField txtContact = new TextField();
        TextField txtEmail = new TextField();
        ComboBox<String> cmbEdu = new ComboBox<>();
        cmbEdu.getItems().addAll("Masters", "Bachelors", "College Diploma");
        cmbEdu.setPromptText("Select Education");

        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        RadioButton other = new RadioButton("Other");

        ToggleGroup genderGroup = new ToggleGroup();
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);
        other.setToggleGroup(genderGroup);

        GridPane personalGrid = new GridPane();
        personalGrid.setHgap(10);
        personalGrid.setVgap(10);

        personalGrid.add(new Label("Full Name: *"), 0, 0);
        personalGrid.add(txtName, 1, 0);

        personalGrid.add(new Label("Current Address:"), 0, 1);
        personalGrid.add(txtAddress, 1, 1);

        personalGrid.add(new Label("Contact Number: *"), 0, 2);
        personalGrid.add(txtContact, 1, 2);

        personalGrid.add(new Label("Email Address:"), 2, 2);
        personalGrid.add(txtEmail, 3, 2);

        personalGrid.add(new Label("Highest Educational Attainment: *"), 0, 3);
        personalGrid.add(cmbEdu, 1, 3);

        personalGrid.add(new Label("Gender:"), 0, 4);
        HBox genderBox = new HBox(10, male, female, other);
        personalGrid.add(genderBox, 1, 4);

        Label empLbl = new Label("Employment Eligibility");
        empLbl.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 5;");

        DatePicker dpDate = new DatePicker();
        TextField txtPosition = new TextField();
        TextField txtSalary = new TextField();

        RadioButton authYes = new RadioButton("Yes");
        RadioButton authNo = new RadioButton("No");
        ToggleGroup authGroup = new ToggleGroup();
        authYes.setToggleGroup(authGroup);
        authNo.setToggleGroup(authGroup);

        RadioButton relYes = new RadioButton("Yes");
        RadioButton relNo = new RadioButton("No");
        ToggleGroup relGroup = new ToggleGroup();
        relYes.setToggleGroup(relGroup);
        relNo.setToggleGroup(relGroup);

        TextField txtExplain = new TextField();

        GridPane empGrid = new GridPane();
        empGrid.setHgap(10);
        empGrid.setVgap(10);

        empGrid.add(new Label("Date Available: *"), 0, 0);
        empGrid.add(dpDate, 1, 0);

        empGrid.add(new Label("Desired Position:"), 2, 0);
        empGrid.add(txtPosition, 3, 0);

        empGrid.add(new Label("Desired Salary: *"), 0, 1);
        empGrid.add(txtSalary, 1, 1);

        empGrid.add(new Label("Legally authorized to work?"), 0, 2);
        empGrid.add(new HBox(10, authYes, authNo), 1, 2);

        empGrid.add(new Label("Relatives working here?"), 0, 3);
        empGrid.add(new HBox(10, relYes, relNo), 1, 3);

        empGrid.add(new Label("If yes, explain:"), 0, 4);
        empGrid.add(txtExplain, 1, 4, 3, 1);

        Button btnSubmit = new Button("Submit Application");
        btnSubmit.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-padding: 10;");

        btnSubmit.setOnAction(e -> {

            String name = txtName.getText();
            String addr = txtAddress.getText();
            String contact = txtContact.getText();
            String email = txtEmail.getText();
            String edu = (cmbEdu.getValue() == null ? "" : cmbEdu.getValue());
            LocalDate date = dpDate.getValue();
            String position = txtPosition.getText();
            String salary = txtSalary.getText();

            RadioButton gSel = (RadioButton) genderGroup.getSelectedToggle();
            String gender = (gSel == null ? "" : gSel.getText());

            RadioButton authSel = (RadioButton) authGroup.getSelectedToggle();
            String authorized_to_Work = (authSel == null ? "" : authSel.getText());
            RadioButton relSel = (RadioButton) relGroup.getSelectedToggle();
            String relative_Work = (relSel == null ? "" : relSel.getText());
            
            String explanation = txtExplain.getText();

            if (name.isEmpty() || contact.isEmpty() || edu.isEmpty() || salary.isEmpty() || date == null) {
            	showAlert("Please fill all required fields.", Alert.AlertType.WARNING);
                return;
            }
            
            if (!name.matches("[A-Za-z ]{1,50}")) {
            	showAlert("Fullname is only characters upto 50 characters.", Alert.AlertType.ERROR);
                return;
            }

            if (!contact.matches("\\d{10}")) {
            	showAlert("Contact must be exactly 10 digits.", Alert.AlertType.ERROR);
                return;
            }

            if (!salary.matches("\\d{1,8}\\.\\d{2}")) {
            	showAlert("Salary must be like 45000.00", Alert.AlertType.ERROR);
                return;
            }

            try (Connection conn = Database.getConnection()) {

                String q1 = "INSERT INTO ApplicantTable(full_name, current_address, contact_number, email, highest_education, Gender) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement ps1 = conn.prepareStatement(q1, Statement.RETURN_GENERATED_KEYS);
                ps1.setString(1, name);
                ps1.setString(2, addr);
                ps1.setString(3, contact);
                ps1.setString(4, email);
                ps1.setString(5, edu);
                if (gSel == null) {
                    ps1.setNull(6, java.sql.Types.VARCHAR);
                } else {
                    ps1.setString(6, gSel.getText());
                }
                ps1.executeUpdate();

                int applicantId = 0;
                ResultSet rs = ps1.getGeneratedKeys();
                if (rs.next()) applicantId = rs.getInt(1);

                String q2 = "INSERT INTO EmploymentApplication(applicant_id, application_date, position, expected_salary, authorized_to_Work, relative_working, explanation) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps2 = conn.prepareStatement(q2);
                ps2.setInt(1, applicantId);
                ps2.setDate(2, java.sql.Date.valueOf(date));
                ps2.setString(3,  position);
                ps2.setString(4, salary);
                
                if (authorized_to_Work == null || authorized_to_Work.isEmpty()) {
                    ps2.setNull(5, java.sql.Types.VARCHAR);
                } else {
                    ps2.setString(5, authorized_to_Work);
                }

                if (relative_Work == null || relative_Work.isEmpty()) {
                    ps2.setNull(6, java.sql.Types.VARCHAR);
                } else {
                    ps2.setString(6, relative_Work);
                }

                ps2.setString(7, explanation);
                ps2.executeUpdate();
                
            	showAlert("Application Submitted Successfully!", Alert.AlertType.CONFIRMATION);
            } catch (Exception ex) {
                ex.printStackTrace();
            	showAlert("Database error.", Alert.AlertType.ERROR);
            }

        });

        main.getChildren().addAll(
                header,
                personalLbl,
                personalGrid,
                empLbl,
                empGrid,
                btnSubmit
        );

        Scene scene = new Scene(main, 900, 750);
        primaryStage.setTitle("Employment Application Form");
        primaryStage.setScene(scene);
        primaryStage.show();
	}
	
	private void showAlert(String msg, Alert.AlertType alertType) {
	     Alert a = new Alert(alertType, msg);
	     a.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
