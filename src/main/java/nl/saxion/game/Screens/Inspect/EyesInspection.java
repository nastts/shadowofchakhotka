package nl.saxion.game.Screens.Inspect;

import nl.saxion.game.Objects.NPCPosition;

public class EyesInspection extends Inspect{

    //public boolean isUsed = false;

    public void startEyesInspection(NPCPosition NPCPosition){
        if (!isUsed){
            NPCPosition.color = "blue-100";
        }
    }
}
