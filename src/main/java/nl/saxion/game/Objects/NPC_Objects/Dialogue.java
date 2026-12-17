package nl.saxion.game.Objects.NPC_Objects;

import java.util.ArrayList;

public class Dialogue {//this simply stores the entire dialogue of a npc.
    private final ArrayList<String> NPCSpeech = new ArrayList<>();   // Should keep in mind that the dialogue has to start with the NPC technically wise.
    private final ArrayList<String> playerReply = new ArrayList<>();

    public ArrayList<String> getNPCSpeech() {
        return NPCSpeech;
    }

    public ArrayList<String> getPlayerReply() {
        return playerReply;
    }

    public void addNPCSpeech(String NPCSpeech) {
        this.NPCSpeech.add(NPCSpeech);
    }

    public void addPlayerReply(String playerReply) {
        this.playerReply.add(playerReply);
    }
}
