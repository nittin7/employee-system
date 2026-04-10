package com.mycompany.app;

import javafx.beans.property.SimpleStringProperty;

public class Record {

    private SimpleStringProperty name;
    private SimpleStringProperty type;
    private SimpleStringProperty date;
    private SimpleStringProperty reason;

    public Record(String name, String type, String date, String reason) {
        this.name = new SimpleStringProperty(name);
        this.type = new SimpleStringProperty(type);
        this.date = new SimpleStringProperty(date);
        this.reason = new SimpleStringProperty(reason);
    }

    public SimpleStringProperty nameProperty() { return name; }
    public SimpleStringProperty typeProperty() { return type; }
    public SimpleStringProperty dateProperty() { return date; }
    public SimpleStringProperty reasonProperty() { return reason; }
}