package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Button;

public class DrawingMainWindowContext {
    //general variables applied for all layers
    public float worldWith;
    public float worldHeight;

    //the table where will be all buttons related to inspection and other stuff
    public float mainTableWidth;
    public float mainTableHeight;
    public float mainTableX;
    public float mainTableY;
    public String mainTableColor;

    //inspect buttons
    public Button bodyInspectButton;
    public Button temperatureInspectButton;
    public Button eyesInspectButton;

    public DrawingMainWindowContext(float worldWith, float worldHeight, float mainRectangleWidth, float mainRectangleHeight, float mainRectangleX, float mainRectangleY, String mainColor){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;

        this.mainTableWidth = mainRectangleWidth;
        this.mainTableHeight = mainRectangleHeight;
        this.mainTableX = mainRectangleX;
        this.mainTableY = mainRectangleY;
        this.mainTableColor = mainColor;
    }
}
