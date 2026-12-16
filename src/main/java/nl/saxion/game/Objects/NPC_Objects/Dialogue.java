package nl.saxion.game.Objects.NPC_Objects;

import java.util.ArrayList;

public class Dialogue {
    private final ArrayList<String> NPCSpeech = new ArrayList<>();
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
