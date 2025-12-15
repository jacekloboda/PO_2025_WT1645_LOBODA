package agh.ics.oop.presenter;

import agh.ics.oop.OptionsParser;
import agh.ics.oop.Simulation;
import agh.ics.oop.model.*;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MenuPresenter {

    private final ExecutorService executorService = Executors.newFixedThreadPool(4);
    @FXML
    private TextField moveTextField;
    @FXML
    private Button startButton;
    @FXML
    private Label errorLabel;
    @FXML


    public void onSimulationStartClicked(ActionEvent actionEvent) throws IOException {
        try{
            errorLabel.setText("");
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getClassLoader().getResource("simulation.fxml"));
            BorderPane viewRoot = loader.load();

            SimulationPresenter presenter = loader.getController();
            WorldMap worldMap = new GrassField(10);
            worldMap.addObserver(presenter);
            presenter.setWorldMap(worldMap);
            List<MoveDirection> directions = OptionsParser.parse(moveTextField.getText().split(" "));
            List<Vector2d> positions = List.of(new Vector2d(3, 3), new Vector2d(5, 1));
            Simulation simulation = new Simulation(positions, directions, worldMap);

            Stage simulationStage = new Stage();
            configureStage(simulationStage, viewRoot);
            simulationStage.show();

            //new Thread(simulation).start();
            executorService.execute(simulation);
        }catch(IllegalArgumentException e) {
            errorLabel.setText("Invalid Input");
        }
    }

    private void configureStage(Stage primaryStage, BorderPane viewRoot) {
        // stworzenie sceny (panelu do wyświetlania wraz zawartością z FXML)
        var scene = new Scene(viewRoot);

        // ustawienie sceny w oknie
        primaryStage.setScene(scene);

        // konfiguracja okna
        primaryStage.setTitle("Simulation stage");
        primaryStage.minWidthProperty().bind(viewRoot.minWidthProperty());
        primaryStage.minHeightProperty().bind(viewRoot.minHeightProperty());
    }
}
