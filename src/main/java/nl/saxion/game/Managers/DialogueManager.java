package nl.saxion.game.Managers;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;
import nl.saxion.game.Objects.NPC;
import nl.saxion.gameapp.GameApp;

// So, this class gets all the txt files from the created txt files,
// it will load them,
// then it loads a generated npc from npc manager, and looks up their
// infection level. Based on that
// it chooses which of the sickness stage dialogues to choose from,
// it will then provide to ui one of the
// MC phrases to show on screen, to greet the incoming citizen,
// it will be a button on a screen like in NINAH to answer the citizen.
// After player answers the greeting the npc responds
// with one random of their own from incoming.txt then the class
// will prompt the player to answer like the first time,
// but now with how much time the person spend on the streets.
// same will follow with the wellbeing.
// After that the dialog window will close itself to
// let the player choose an option to inspect the citizen


public class DialogueManager {

    public enum DialogueStep {
        ARRIVED,        // Waiting for player to click "Greetings, comrade"
        GREETED,        // NPC gave incoming line; waiting for "Days outside comrade?"
        DAYS_OUTSIDE,   // NPC gave days_outside line; waiting for "Your wellbeing?"
        WELLBEING,      // NPC gave wellbeing line; dialogue finished -> ready to inspect
        DONE
    }
    private final ArrayList<ArrayList<ArrayList<String>>> randomPools;

    private NPC activeNpc;
    private DialogueStep currentStep = DialogueStep.DONE;
    private String currentNpcLine = "";
    private String currentPlayerPrompt = "";

    public DialogueManager() {
        randomPools = new ArrayList<>();
        for (int stage = 0; stage < 4; stage++) {
            ArrayList<ArrayList<String>> beats = new ArrayList<>();
            beats.add(new ArrayList<>()); // 0: incoming
            beats.add(new ArrayList<>()); // 1: days_outside
            beats.add(new ArrayList<>()); // 2: wellbeing
            randomPools.add(beats);
        }

        loadAllRandomPools();
    }

    private void loadAllRandomPools() {
        String base = "src/main/resources/NPC_related_files/Dialogues/Random_NPC_phrases/";

        // Stage 0: Healthy
        randomPools.get(0).set(0, readLines(base + "Random_NPC_phrases_incoming.txt"));
        randomPools.get(0).set(1, readLines(base + "Random_NPC_days_outside.txt"));
        randomPools.get(0).set(2, readLines(base + "Random_NPC_wellbeing.txt"));

        // Stage 1: Little ill
        randomPools.get(1).set(0, readLines(base + "Random_NPC_1stage_ill_incoming.txt"));
        randomPools.get(1).set(1, readLines(base + "Random_NPC_1stage_ill_days outside.txt"));
        randomPools.get(1).set(2, readLines(base + "Random_NPC_1stage_ill_wellbeing.txt"));

        // Stage 2: 2nd stage ill
        randomPools.get(2).set(0, readLines(base + "Random_NPC_2stage_ill_incoming.txt"));
        randomPools.get(2).set(1, readLines(base + "Random_NPC_2stage_ill_days_outside.txt"));
        randomPools.get(2).set(2, readLines(base + "Random_NPC_2stage_ill_wellbeing.txt"));

        // Stage 3: Complete ill (falls back safely to stage 2 until you add 3stage_ill files)
        randomPools.get(3).set(0, readLinesOrFallback(base + "Random_NPC_3stage_ill_incoming.txt", randomPools.get(2).get(0)));
        randomPools.get(3).set(1, readLinesOrFallback(base + "Random_NPC_3stage_ill_days_outside.txt", randomPools.get(2).get(1)));
        randomPools.get(3).set(2, readLinesOrFallback(base + "Random_NPC_3stage_ill_wellbeing.txt", randomPools.get(2).get(2)));

    }

    private ArrayList<String> readLines(String path) {
        ArrayList<String> lines = new ArrayList<>();
        File file = new File(path);

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Missing dialogue file: " + path);
        }

        return lines;
    }

    private ArrayList<String> readLinesOrFallback(String path, ArrayList<String> fallback) {
        ArrayList<String> lines = readLines(path);
        return lines.isEmpty() ? new ArrayList<>(fallback) : lines;
    }

    public void startEncounter(NPC npc) {
        this.activeNpc = npc;
        if (npc == null) {
            this.currentStep = DialogueStep.DONE;
            this.currentNpcLine = "";
            this.currentPlayerPrompt = "";
            return;
        }

        this.currentStep = DialogueStep.ARRIVED;
        this.currentNpcLine = "";
        this.currentPlayerPrompt = "Greetings, comrade";
    }

     // This is called when the player clicks the active dialogue prompt button.

    public void onPlayerPromptClicked() {
        if (activeNpc == null) {
            return;
        }

        int stage = Math.max(0, Math.min(3, activeNpc.getSicknessLevel()));

        switch (currentStep) {
            case ARRIVED -> {
                currentNpcLine = pickRandomLine(stage, 0); // incoming
                currentStep = DialogueStep.GREETED;
                currentPlayerPrompt = "Days outside comrade?";
            }
            case GREETED -> {
                currentNpcLine = pickRandomLine(stage, 1); // days_outside
                currentStep = DialogueStep.DAYS_OUTSIDE;
                currentPlayerPrompt = "Your wellbeing?";
            }

            case DAYS_OUTSIDE -> {
                currentNpcLine = pickRandomLine(stage, 2); // wellbeing
                currentStep = DialogueStep.WELLBEING;
                currentPlayerPrompt = ""; // Dialogue finished -> UI hides prompt & opens inspect options
            }

            default -> {
                currentStep = DialogueStep.DONE;
                currentPlayerPrompt = "";
            }
        }
    }

    private String pickRandomLine(int stage, int beat) {
        ArrayList<String> pool = randomPools.get(stage).get(beat);
        if (pool == null || pool.isEmpty()) {
            return "...";
        }
        int index = GameApp.randomInt(0, pool.size() - 1);
        return pool.get(index);
    }

    // Getters for UI / Screen
    public DialogueStep getCurrentStep() {
        return currentStep;
    }

    public String getCurrentNpcLine() {
        return currentNpcLine;
    }

    public String getCurrentPlayerPrompt() {
        return currentPlayerPrompt;
    }

    public boolean isDialogueFinished() {
        return currentStep == DialogueStep.WELLBEING || currentStep == DialogueStep.DONE;
    }
}