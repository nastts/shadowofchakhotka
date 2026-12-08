package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Button;

public class DrawingTemperatureInspectionContext {
    public float worldWith;
    public float worldHeight;
    //for temperature
    public String font;
    public String text;
    public float x;
    public float y;
    public String color;

    //temperature button
    public Button temperatureInspectButton;

    public DrawingTemperatureInspectionContext(float worldWith, float worldHeight, String font, String text, float x, float y, String color, Button temperatureInspectButton){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;
        this.font = font;
        this.text = text;
        this.x = x;
        this.y = y;
        this.color = color;
        this.temperatureInspectButton = temperatureInspectButton;
    }
}
