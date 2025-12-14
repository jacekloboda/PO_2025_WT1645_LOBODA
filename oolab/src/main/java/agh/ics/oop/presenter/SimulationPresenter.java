package agh.ics.oop.presenter;

import agh.ics.oop.OptionsParser;
import agh.ics.oop.Simulation;
import agh.ics.oop.SimulationEngine;
import agh.ics.oop.model.*;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import java.util.List;


public class SimulationPresenter implements MapChangeListener {
    private WorldMap worldMap;
    private static final int CELL_WIDTH = 40;
    private static final int CELL_HEIGHT = 40;
    private static final int BORDER_OFFSET = 0;
//    @FXML
//    private TextField moveTextField;
    @FXML
    private Label moveInfoLabel;
    @FXML
    private Canvas mapGrid;


    public void setWorldMap(WorldMap worldMap) {
        this.worldMap = worldMap;
    }

    public void mapChanged(WorldMap worldMap, String message) {
        Platform.runLater(() -> {
            drawMap();
            moveInfoLabel.setText(message);
        });
    }

//    public void onSimulationStartClicked(ActionEvent actionEvent) {
//        WorldMap worldMap = new GrassField(10);
//        setWorldMap(worldMap);
//        worldMap.addObserver(this);
//        List<MoveDirection> directions = OptionsParser.parse(moveTextField.getText().split(" "));
//        List<Vector2d> positions = List.of(new Vector2d(3, 3), new Vector2d(12, 12));
//        Simulation simulation = new Simulation(positions, directions, worldMap);
//        SimulationEngine simulationEngine = new SimulationEngine(List.of(simulation));
//        simulationEngine.runAsyncInThreadPool();
//        //new Thread(simulation).start();
//    }

    public void drawMap() {
        clearGrid();
        Boundary boundary = worldMap.getCurrentBounds();
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        configureFont(graphics, 20, Color.BLACK);
        Vector2d lowerLeft = boundary.lowerLeft();
        Vector2d upperRight = boundary.upperRight();
        int rowCount = upperRight.getY()-lowerLeft.getY()+2;
        int colCount = upperRight.getX()-lowerLeft.getX()+2;


        mapGrid.setHeight(rowCount*CELL_HEIGHT + 2*BORDER_OFFSET);
        mapGrid.setWidth(colCount*CELL_WIDTH + 2*BORDER_OFFSET);


        // rysowanie siatki
        for (int x = 0; x <= mapGrid.getWidth(); x += CELL_WIDTH) {
            graphics.strokeLine(x + BORDER_OFFSET, 0, x + BORDER_OFFSET, mapGrid.getHeight());
        }
        for (int y = 0; y <= mapGrid.getHeight(); y += CELL_HEIGHT) {
            graphics.strokeLine(0, y + BORDER_OFFSET, mapGrid.getWidth(), y + BORDER_OFFSET);
        }

        // osie
        graphics.strokeText("y\\x", BORDER_OFFSET+CELL_WIDTH/2, BORDER_OFFSET+CELL_HEIGHT/2);
        for (int i = 0; i < colCount; i++) {
            graphics.strokeText(Integer.toString(lowerLeft.getX()+i), BORDER_OFFSET+(i+1.5)*CELL_WIDTH, BORDER_OFFSET+CELL_HEIGHT/2);
        }
        for(int j = 0; j < rowCount; j++) {
            graphics.strokeText(Integer.toString(upperRight.getY()-j), BORDER_OFFSET+CELL_WIDTH/2, BORDER_OFFSET+(j+1.5)*CELL_HEIGHT);
        }

        // world elements
        for (WorldElement element : worldMap.getElements()) {
            Vector2d coordinates = positionToCoordinates(element.getPosition(), lowerLeft, upperRight);
            graphics.strokeText(element.toString(), coordinates.getX(), coordinates.getY());
        }
    }

    private Vector2d positionToCoordinates(Vector2d position, Vector2d lowerLeft, Vector2d upperRight) {
        return new Vector2d(BORDER_OFFSET + (position.getX()-lowerLeft.getX()+1) * CELL_WIDTH + CELL_WIDTH/2,
                BORDER_OFFSET + (upperRight.getY() - position.getY()+1) * CELL_HEIGHT + CELL_HEIGHT/2);
    }

    private void clearGrid() {
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        graphics.setFill(Color.WHITE);
        graphics.fillRect(0, 0, mapGrid.getWidth(), mapGrid.getHeight());
    }

    private void configureFont(GraphicsContext graphics, int size, Color color) {
        graphics.setTextAlign(TextAlignment.CENTER);
        graphics.setTextBaseline(VPos.CENTER);
        graphics.setFont(new Font("Arial", size));
        graphics.setFill(color);
    }
}
