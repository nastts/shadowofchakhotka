package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.UI_Objects.Rectangle;

public class DrawingEyesInspectionContext {
    public float worldWith;
    public float worldHeight;

    public Rectangle eyesInspectButton;
    public Rectangle eyesInspectLight;


    public DrawingEyesInspectionContext(float worldWith, float worldHeight, Rectangle eyesInspectButton, Rectangle eyesInspectLight){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;
        this.eyesInspectButton = eyesInspectButton;
        this.eyesInspectLight = eyesInspectLight;
    }
}
