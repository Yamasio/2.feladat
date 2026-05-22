package org.example;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class Main extends Application {

    private TableView<ChefKoltseg> tabla = new TableView<>();
    private ObservableList<ChefKoltseg> adatok;

    @Override
    public void start(Stage stage) {

        List<ChefKoltseg> lista = CsvKezelo.beolvas();
        adatok = FXCollections.observableArrayList(lista);

        // Tábla oszlopok

        TableColumn<ChefKoltseg, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<ChefKoltseg, String> chefCol = new TableColumn<>("Séf");
        chefCol.setCellValueFactory(new PropertyValueFactory<>("chefname"));

        TableColumn<ChefKoltseg, String> datumCol = new TableColumn<>("Dátum");
        datumCol.setCellValueFactory(new PropertyValueFactory<>("datum"));

        TableColumn<ChefKoltseg, String> katCol = new TableColumn<>("Kategória");
        katCol.setCellValueFactory(new PropertyValueFactory<>("kategoria"));

        TableColumn<ChefKoltseg, Double> osszegCol = new TableColumn<>("Összeg");
        osszegCol.setCellValueFactory(new PropertyValueFactory<>("osszeg"));

        TableColumn<ChefKoltseg, String> megjCol = new TableColumn<>("Megjegyzés");
        megjCol.setCellValueFactory(new PropertyValueFactory<>("megjegyzes"));

        tabla.getColumns().addAll(
                idCol, chefCol, datumCol,
                katCol, osszegCol, megjCol
        );

        tabla.setItems(adatok);

        // Űrlap

        TextField chefField = new TextField();
        chefField.setPromptText("Séf neve");

        TextField datumField = new TextField();
        datumField.setPromptText("2024-05-01");

        ComboBox<String> katCombo = new ComboBox<>();
        katCombo.getItems().addAll(
                "Travel",
                "Ingredients",
                "Accommodation",
                "Equipment",
                "Other"
        );

        TextField osszegField = new TextField();
        osszegField.setPromptText("Összeg");

        TextField megjField = new TextField();
        megjField.setPromptText("Megjegyzés");

        Button hozzaadBtn = new Button("Hozzáadás");

        hozzaadBtn.setOnAction(e -> {

            int ujId = 1;

            if (!adatok.isEmpty()) {
                ujId = adatok.get(adatok.size() - 1).getId() + 1;
            }

            ChefKoltseg uj = new ChefKoltseg(
                    ujId,
                    chefField.getText(),
                    datumField.getText(),
                    katCombo.getValue(),
                    Double.parseDouble(osszegField.getText()),
                    megjField.getText()
            );

            adatok.add(uj);

            CsvKezelo.kiir(adatok);

            chefField.clear();
            datumField.clear();
            osszegField.clear();
            megjField.clear();
            katCombo.setValue(null);
        });

        VBox root = new VBox(10);

        root.setPadding(new Insets(10));

        root.getChildren().addAll(
                tabla,
                chefField,
                datumField,
                katCombo,
                osszegField,
                megjField,
                hozzaadBtn
        );

        Scene scene = new Scene(root, 900, 600);

        stage.setTitle("Séf költségkezelő");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}