package com.example.module06;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> studentIdCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize() {
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student(1, "Natan", "101"),
                new Student(2, "Zen", "102"),
                new Student(3, "Rafa", "103"),
                new Student(4, "Nasry", "104"),
                new Student(5, "Razak", "105"),
                new Student(6, "Radit", "106"),
                new Student(7, "Ijai", "107"),
                new Student(8, "Ari", "108"),
                new Student(9, "Farel", "109"),
                new Student(10, "jeki", "110")
        );

        studentTable.setItems(studentList);
    }
}