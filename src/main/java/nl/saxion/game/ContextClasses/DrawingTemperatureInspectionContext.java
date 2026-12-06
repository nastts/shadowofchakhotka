package nl.saxion.game.ContextClasses;

public class DrawingTemperatureInspectionContext {
    public float worldWith;
    public float worldHeight;
    public String font;
    public String text;
    public float x;
    public float y;
    public String color;
    public DrawingTemperatureInspectionContext(float worldWith, float worldHeight, String font, String text, float x, float y, String color){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;
        this.font = font;
        this.text = text;
        this.x = x;
        this.y = y;
        this.color = color;
    }
}
