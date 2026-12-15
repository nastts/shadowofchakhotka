package nl.saxion.game.Objects;


public class NPC {
    private final String name;
    private final String gender;
    private final float temperature;
    private final String drawingFile;
    private final NPCBody body;
    private int sicknessLevel;


    public NPC(String gender, String name, float temperature, String drawingFile, NPCBody body){
        this.gender = gender;
        this.name = name;
        this.temperature = temperature;
        this.drawingFile = drawingFile;
        this.body = body;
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

    public int getSicknessLevel() {
        return sicknessLevel;
    }

    public void setSicknessLevel(int sicknessLevel) {
        this.sicknessLevel = sicknessLevel;
    }
    @Override
    public String toString() {
        return name + " " + temperature;
    }
}
