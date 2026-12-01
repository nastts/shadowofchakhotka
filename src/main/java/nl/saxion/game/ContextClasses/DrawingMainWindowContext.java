package nl.saxion.game.ContextClasses;

import nl.saxion.game.Objects.Button;
import nl.saxion.game.Objects.MainTable;
import nl.saxion.game.Objects.NPC;
import nl.saxion.game.Objects.NPCPosition;

public class DrawingMainWindowContext {
    //general variables applied for all layers
    public float worldWith;
    public float worldHeight;

    //the table where will be all buttons related to inspection and other stuff
    public MainTable mainTable;

    //inspect buttons
    public Button bodyInspectButton;
    public Button temperatureInspectButton;
    public Button eyesInspectButton;

    //accept and decline buttons
    public Button acceptButton;
    public Button declineButton;

    //NPS
    public NPCPosition NPPosition;
    public NPC currentNPC;

    public DrawingMainWindowContext(float worldWith, float worldHeight, MainTable mainTable, Button bodyInspectButton, Button temperatureInspectButton, Button eyesInspectButton, Button acceptButton, Button declineButton, NPCPosition NPCPosition, NPC currentNPC){
        this.worldWith = worldWith;
        this.worldHeight = worldHeight;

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
