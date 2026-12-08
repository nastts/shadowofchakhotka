package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Rectangle;

public  class DrawingMenuContext {
    public float worldWidth;
    public float worldHeight;
    public int buttonWidth;
    public int buttonHeight;
    public float rectangleButtonX;
    public Rectangle start_rectangle;
    public Rectangle settings_rectangle;
    public Rectangle exit_rectangle;
    public String color;
    public String font;

    public DrawingMenuContext(float worldWidth, float worldHeight, int rectangleButtonWidth, int buttonHeight, float rectangleButtonX, Rectangle start_rectangle, Rectangle settings_rectangle, Rectangle exit_rectangle, String color, String font){
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.buttonWidth = rectangleButtonWidth;
        this.buttonHeight = buttonHeight;
        this.rectangleButtonX = rectangleButtonX;
        this.start_rectangle = start_rectangle;
        this.settings_rectangle = settings_rectangle;
        this.exit_rectangle = exit_rectangle;
        this.color = color;
        this.font = font;
    }
}
