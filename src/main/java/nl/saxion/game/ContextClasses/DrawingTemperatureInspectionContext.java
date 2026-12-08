package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Rectangle;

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
    public Rectangle temperatureInspectRectangle;

    public DrawingTemperatureInspectionContext(float worldWith, float worldHeight, String font, String text, float x, float y, String color, Rectangle temperatureInspectRectangle){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;
        this.font = font;
        this.text = text;
        this.x = x;
        this.y = y;
        this.color = color;
        this.temperatureInspectRectangle = temperatureInspectRectangle;
    }
}
