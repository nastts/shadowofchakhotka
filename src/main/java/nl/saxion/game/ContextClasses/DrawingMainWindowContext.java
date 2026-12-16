package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.UI_Objects.Rectangle;
import nl.saxion.game.Objects.NPC_Objects.NPC;
import nl.saxion.game.Objects.UI_Objects.NPCPosition;

public class DrawingMainWindowContext {
    //general variables applied for all layers
    public float worldWith;
    public float worldHeight;

    public Rectangle background;
    //the table where will be all buttons related to inspection and other stuff
    public Rectangle mainTable;

    //inspect buttons
    public Rectangle bodyInspectButton;
    public Rectangle temperatureInspectButton;
    public Rectangle eyesInspectButton;

    //accept and decline buttons
    public Rectangle acceptButton;
    public Rectangle declineButton;

    //NPS
    public NPCPosition NPPosition;
    public NPC currentNPC;

    public DrawingMainWindowContext(float worldWith, float worldHeight, Rectangle background, Rectangle mainTable, Rectangle bodyInspectButton, Rectangle temperatureInspectButton, Rectangle eyesInspectButton, Rectangle acceptButton, Rectangle declineButton, NPCPosition NPCPosition, NPC currentNPC){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;

        this.background = background;

        this.mainTable = mainTable;

        this.bodyInspectButton = bodyInspectButton;
        this.temperatureInspectButton = temperatureInspectButton;
        this.eyesInspectButton = eyesInspectButton;

        this.acceptButton = acceptButton;
        this.declineButton = declineButton;

        this.NPPosition = NPCPosition;
        this.currentNPC = currentNPC;
    }
}
