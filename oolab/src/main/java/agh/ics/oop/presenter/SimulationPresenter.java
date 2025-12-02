package agh.ics.oop.presenter;

import agh.ics.oop.model.MapChangeListener;
import agh.ics.oop.model.WorldMap;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SimulationPresenter implements MapChangeListener {
    private WorldMap worldMap;
    @FXML
    private Label infoLabel;
    private TextField moveList;

    public void setWorldMap(WorldMap worldMap) {
        this.worldMap = worldMap;
    }

    public void mapChanged(WorldMap worldMap, String message) {
        drawMap();
    }

    public void drawMap() {
        infoLabel.setText(worldMap.toString());
    }
}
