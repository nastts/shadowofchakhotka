package nl.saxion.game.Objects.NPC_Objects;

import java.util.ArrayList;

public class StoryNPC extends NPC {
    private ArrayList<Dialogue> dialogue;
    private int currentStage = 0;
    public StoryNPC( String name, String drawingFile, ArrayList<Dialogue> dialogue) {
        super(null, name, 37, drawingFile, null,null, 4);
        this.dialogue=dialogue;
    }


    public ArrayList<Dialogue> getEventDialogues() {return dialogue;}

    public void increaseStage(){
        currentStage++;
    }
}
