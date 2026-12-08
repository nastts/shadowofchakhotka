package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Rectangle;
import nl.saxion.game.Objects.NPC;
import nl.saxion.game.Objects.NPCPosition;

public class DrawingMainWindowContext {
    //general variables applied for all layers
    public float worldWith;
    public float worldHeight;

    //the table where will be all buttons related to inspection and other stuff
    public Rectangle mainTable;

    //inspect buttons
    public Rectangle bodyInspectRectangle;
    public Rectangle temperatureInspectRectangle;
    public Rectangle eyesInspectRectangle;

    //accept and decline buttons
    public Rectangle acceptRectangle;
    public Rectangle declineRectangle;

    //NPS
    public NPCPosition NPPosition;
    public NPC currentNPC;

    public DrawingMainWindowContext(float worldWith, float worldHeight, Rectangle mainTable, Rectangle bodyInspectRectangle, Rectangle temperatureInspectRectangle, Rectangle eyesInspectRectangle, Rectangle acceptRectangle, Rectangle declineRectangle, NPCPosition NPCPosition, NPC currentNPC){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;

        this.mainTable = mainTable;

        this.bodyInspectRectangle = bodyInspectRectangle;
        this.temperatureInspectRectangle = temperatureInspectRectangle;
        this.eyesInspectRectangle = eyesInspectRectangle;

        this.acceptRectangle = acceptRectangle;
        this.declineRectangle = declineRectangle;

        this.NPPosition = NPCPosition;
        this.currentNPC = currentNPC;
    }
}
