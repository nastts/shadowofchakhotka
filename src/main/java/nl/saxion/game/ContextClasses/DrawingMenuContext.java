package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Button;

public  class DrawingMenuContext {
    public float worldWidth;
    public float worldHeight;
    public int buttonWidth;
    public int buttonHeight;
    public float rectangleButtonX;
    public Button start_button;
    public Button settings_button;
    public Button exit_button;
    public String color;
    public String font;

    public DrawingMenuContext(float worldWidth, float worldHeight, int rectangleButtonWidth, int buttonHeight, float rectangleButtonX, Button start_button, Button settings_button, Button exit_button, String color, String font){
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.buttonWidth = rectangleButtonWidth;
        this.buttonHeight = buttonHeight;
        this.rectangleButtonX = rectangleButtonX;
        this.start_button = start_button;
        this.settings_button = settings_button;
        this.exit_button = exit_button;
        this.color = color;
        this.font = font;
    }
}
