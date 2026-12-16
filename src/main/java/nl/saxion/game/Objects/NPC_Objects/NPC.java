package nl.saxion.game.Objects.NPC_Objects;

public class NPC {
    private final String name;
    private final String gender;
    private final float temperature;
    private final String drawingFile;
    private final NPCBody body;
    private Dialogue dialogue;
    private int sicknessLevel;


    public NPC(String gender, String name, float temperature, String drawingFile, NPCBody body, Dialogue dialogue, int sicknessLevel){
        this.gender = gender;
        this.name = name;
        this.temperature = temperature;
        this.drawingFile = drawingFile;
        this.body = body;
        this.dialogue=dialogue;
        this.sicknessLevel=sicknessLevel;
    }

    public String getName() {
        return name;
    }

    public float getTemperature() {
        return temperature;
    }

    public String getGender(){
        return gender;
    }

    public Dialogue getDialogue(){return dialogue;}

    public int getSicknessLevel(){return sicknessLevel;}

    @Override
    public String toString() {
        return name + " " + temperature;
    }
}
