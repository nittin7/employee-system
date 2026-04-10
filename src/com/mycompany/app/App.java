package com.mycompany.app;



import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.collections.*;
import javafx.beans.property.*;
import java.util.HashMap;

public class App extends Application {

    Stage window;
    Scene loginScene, signupScene, employeeScene, adminScene;

    ObservableList<LeaveRequest> leaveList = FXCollections.observableArrayList();
    ObservableList<String> attendanceList = FXCollections.observableArrayList();
    ObservableList<String> employeeNames = FXCollections.observableArrayList();

    HashMap<String, String> employeeAccounts = new HashMap<>();

    String adminUser = "admin";
    String adminPass = "123";
    String currentUser = "";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        window = stage;

        loginScene = loginUI();
        signupScene = signupUI();
        employeeScene = employeeUI();
        adminScene = adminUI();

        window.setTitle("Employee Management System");
        window.setScene(loginScene);
        window.show();
    }

    // ---------------- LOGIN ----------------
    private Scene loginUI() {

        Label title = new Label("Login");
        title.setStyle("-fx-font-size:22px;");

        TextField user = new TextField();
        user.setPromptText("Username");

        PasswordField pass = new PasswordField();
        pass.setPromptText("Password");

        ComboBox<String> role = new ComboBox<>();
        role.getItems().addAll("Admin", "Employee");

        Label msg = new Label();

        Button login = new Button("Login");
        login.setStyle("-fx-background-color:#3498db; -fx-text-fill:white;");

        Button signup = new Button("Create Account");
        signup.setStyle("-fx-background-color:#9b59b6; -fx-text-fill:white;");

        login.setOnAction(e -> {
            if (role.getValue() == null) return;

            if (role.getValue().equals("Admin")) {
                if (user.getText().equals(adminUser) && pass.getText().equals(adminPass)) {
                    window.setScene(adminScene);
                } else {
                    msg.setText("Wrong Admin Login ❌");
                }
            } else {
                if (employeeAccounts.containsKey(user.getText()) &&
                        employeeAccounts.get(user.getText()).equals(pass.getText())) {

                    currentUser = user.getText();
                    window.setScene(employeeScene);
                } else {
                    msg.setText("Create account first ❗");
                }
            }
        });

        signup.setOnAction(e -> window.setScene(signupScene));

        VBox layout = new VBox(12, title, user, pass, role, login, signup, msg);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color:#ecf0f1; -fx-padding:20;");

        return new Scene(layout, 350, 320);
    }

    // ---------------- SIGNUP ----------------
    private Scene signupUI() {

        Label title = new Label("Create Account");
        title.setStyle("-fx-font-size:20px;");

        TextField user = new TextField();
        user.setPromptText("Username");

        PasswordField pass = new PasswordField();
        pass.setPromptText("Password");

        Label msg = new Label();

        Button create = new Button("Sign Up");
        create.setStyle("-fx-background-color:#2ecc71; -fx-text-fill:white;");

        Button back = new Button("Back");
        back.setStyle("-fx-background-color:#e74c3c; -fx-text-fill:white;");

        create.setOnAction(e -> {
            if (user.getText().isEmpty() || pass.getText().isEmpty()) {
                msg.setText("Fill all fields ❌");
                return;
            }

            if (employeeAccounts.containsKey(user.getText())) {
                msg.setText("User already exists ❗");
                return;
            }

            employeeAccounts.put(user.getText(), pass.getText());
            employeeNames.add(user.getText());

            msg.setText("Account Created ✅");
        });

        back.setOnAction(e -> window.setScene(loginScene));

        VBox layout = new VBox(12, title, user, pass, create, msg, back);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding:20;");

        return new Scene(layout, 300, 300);
    }

    // ---------------- EMPLOYEE ----------------
    private Scene employeeUI() {

        Label title = new Label("Apply Leave");

        Label userLabel = new Label();

        DatePicker date = new DatePicker();
        TextArea reason = new TextArea();

        Label msg = new Label();

        Button apply = new Button("Submit");
        apply.setStyle("-fx-background-color:#2ecc71; -fx-text-fill:white;");

        apply.setOnAction(e -> {
            if (date.getValue() == null) {
                msg.setText("Select date ❌");
                return;
            }

            leaveList.add(new LeaveRequest(
                    currentUser,
                    date.getValue().toString(),
                    reason.getText(),
                    "Pending"
            ));

            msg.setText("Submitted Successfully ✅");
        });

        TableView<LeaveRequest> table = new TableView<>(leaveList);

        TableColumn<LeaveRequest, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(e -> e.getValue().nameProperty());

        TableColumn<LeaveRequest, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(e -> e.getValue().statusProperty());

        table.getColumns().addAll(nameCol, statusCol);

        Button logout = new Button("Logout");
        logout.setStyle("-fx-background-color:#e74c3c; -fx-text-fill:white;");
        logout.setOnAction(e -> window.setScene(loginScene));

        VBox layout = new VBox(10,
                title, userLabel, date, reason,
                apply, msg, table, logout
        );

        layout.setPadding(new Insets(15));

        layout.sceneProperty().addListener((obs, o, n) -> {
            if (n != null) {
                userLabel.setText("Logged in: " + currentUser);
            }
        });

        return new Scene(layout, 400, 500);
    }

    // ---------------- ADMIN ----------------
    private Scene adminUI() {

        TableView<LeaveRequest> table = new TableView<>(leaveList);

        TableColumn<LeaveRequest, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(e -> e.getValue().nameProperty());

        TableColumn<LeaveRequest, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(e -> e.getValue().statusProperty());

        table.getColumns().addAll(nameCol, statusCol);

        Button approve = new Button("Approve");
        approve.setStyle("-fx-background-color:#2ecc71;");

        Button reject = new Button("Reject");
        reject.setStyle("-fx-background-color:#e74c3c;");

        approve.setOnAction(e -> {
            LeaveRequest selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus("Approved");
                table.refresh();
            }
        });

        reject.setOnAction(e -> {
            LeaveRequest selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus("Rejected");
                table.refresh();
            }
        });

        ComboBox<String> emp = new ComboBox<>(employeeNames);
        ComboBox<String> status = new ComboBox<>();
        status.getItems().addAll("Present", "Absent");

        DatePicker date = new DatePicker();

        ListView<String> list = new ListView<>(attendanceList);

        Button mark = new Button("Mark Attendance");
        mark.setStyle("-fx-background-color:#f39c12;");

        mark.setOnAction(e -> {
            if (emp.getValue() == null || status.getValue() == null || date.getValue() == null) return;

            attendanceList.add(emp.getValue() + " - " + status.getValue() + " - " + date.getValue());
        });

        Button logout = new Button("Logout");
        logout.setOnAction(e -> window.setScene(loginScene));

        VBox layout = new VBox(10,
                new Label("Admin Panel"),
                table, approve, reject,
                new Separator(),
                new Label("Attendance"),
                emp, status, date, mark, list,
                logout
        );

        layout.setPadding(new Insets(15));

        return new Scene(layout, 600, 500);
    }

    // ---------------- MODEL ----------------
    public static class LeaveRequest {

        private final StringProperty name;
        private final StringProperty date;
        private final StringProperty reason;
        private final StringProperty status;

        public LeaveRequest(String name, String date, String reason, String status) {
            this.name = new SimpleStringProperty(name);
            this.date = new SimpleStringProperty(date);
            this.reason = new SimpleStringProperty(reason);
            this.status = new SimpleStringProperty(status);
        }

        public StringProperty nameProperty() { return name; }
        public StringProperty dateProperty() { return date; }
        public StringProperty reasonProperty() { return reason; }
        public StringProperty statusProperty() { return status; }

        public void setStatus(String value) {
            status.set(value);
        }
    }
}