package com.mycompany.app;

import javafx.beans.property.SimpleStringProperty;

public class LeaveRequest {

    private SimpleStringProperty name;
    private SimpleStringProperty date;
    private SimpleStringProperty reason;
    private SimpleStringProperty status;

    public LeaveRequest(String name, String date, String reason, String status) {
        this.name = new SimpleStringProperty(name);
        this.date = new SimpleStringProperty(date);
        this.reason = new SimpleStringProperty(reason);
        this.status = new SimpleStringProperty(status);
    }

    public SimpleStringProperty nameProperty() { return name; }
    public SimpleStringProperty dateProperty() { return date; }
    public SimpleStringProperty reasonProperty() { return reason; }
    public SimpleStringProperty statusProperty() { return status; }

    public void setStatus(String status) {
        this.status.set(status);
    }
}
