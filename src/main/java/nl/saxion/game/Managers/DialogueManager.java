package nl.saxion.game.Managers;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import nl.saxion.game.Objects.NPC_Objects.NPC;
import nl.saxion.gameapp.GameApp;

public class DialogueManager {

    private static final int STAGE_COUNT = 4;
    private static final int BEAT_COUNT = 3;
    private static final int MIN_TURNS = 3;
    private static final int MAX_TURNS = 5;

    private static final String BASE_PATH =
            "src/main/resources/NPC_related_files/Dialogues/Random_NPC_phrases/";

    private static final String[] STAGE_PREFIXES = {
            "Random_NPC_phrases_",
            "Random_NPC_1stage_ill_",
            "Random_NPC_2stage_ill_",
            "Random_NPC_3stage_ill_"
    };

    private static final String[][] BEAT_FILES = {
            {"incoming.txt", "days_outside.txt", "wellbeing.txt"},
            {"incoming.txt", "days outside.txt", "wellbeing.txt"},
            {"incoming.txt", "days_outside.txt", "wellbeing.txt"},
            {"incoming.txt", "days_outside.txt", "wellbeing.txt"}
    };

    private record DialogueTurn(String playerPrompt, ArrayList<String> npcPool) {}

    // [stage][beatIndex] -> list of lines
    private final ArrayList<ArrayList<ArrayList<String>>> randomPools;

    private final ArrayList<DialogueTurn> activeTurns = new ArrayList<>();
    private int turnIndex = 0;

    private NPC activeNpc;
    private boolean dialogueFinished = true;
    private String currentNpcLine = "";
    private String currentPlayerPrompt = "";

    public DialogueManager() {
        randomPools = new ArrayList<>(STAGE_COUNT);

        for (int stage = 0; stage < STAGE_COUNT; stage++) {
            ArrayList<ArrayList<String>> beats = new ArrayList<>(BEAT_COUNT);
            for (int beat = 0; beat < BEAT_COUNT; beat++) {
                beats.add(new ArrayList<>());
            }
            randomPools.add(beats);
        }

        loadAllRandomPools();
    }

    private void loadAllRandomPools() {
        for (int stage = 0; stage < STAGE_COUNT; stage++) {
            String prefix = STAGE_PREFIXES[stage];

            for (int beat = 0; beat < BEAT_COUNT; beat++) {
                String path = BASE_PATH + prefix + BEAT_FILES[stage][beat];
                if (stage == 3) {
                    ArrayList<String> fallback = randomPools.get(2).get(beat);
                    randomPools.get(stage).set(beat, readLinesOrFallback(path, fallback));
                } else {
                    randomPools.get(stage).set(beat, readLines(path));
                }
            }
        }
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
        this.activeTurns.clear();
        this.turnIndex = 0;

        if (npc == null) {
            this.dialogueFinished = true;
            this.currentNpcLine = "";
            this.currentPlayerPrompt = "";
            return;
        }

        int stage = Math.clamp(npc.getSicknessLevel(), 0, STAGE_COUNT - 1);
        buildDynamicTurns(stage);

        this.dialogueFinished = false;
        this.currentNpcLine = "";
        this.currentPlayerPrompt = activeTurns.getFirst().playerPrompt();
    }

    private void buildDynamicTurns(int stage) {
        List<DialogueTurn> baseTurns = List.of(
                new DialogueTurn("Greetings, comrade", randomPools.get(stage).get(0)),
                new DialogueTurn("Days outside comrade?", randomPools.get(stage).get(1)),
                new DialogueTurn("Your wellbeing?", randomPools.get(stage).get(2))
        );

        int targetTurns = GameApp.randomInt(MIN_TURNS, MAX_TURNS);
        activeTurns.addAll(baseTurns);

        // If targetTurns is 4 or 5, append follow-up turns drawn from the existing pools
        while (activeTurns.size() < targetTurns) {
            int randomBeat = GameApp.randomInt(1, BEAT_COUNT - 1); // days_outside or wellbeing
            String followUpPrompt = (randomBeat == 1)
                    ? "Tell me more about your time outside."
                    : "Are you sure about your condition?";
            activeTurns.add(new DialogueTurn(followUpPrompt, randomPools.get(stage).get(randomBeat)));
        }
    }

    public void onPlayerPromptClicked() {
        if (activeNpc == null || dialogueFinished || turnIndex >= activeTurns.size()) {
            return;
        }

        DialogueTurn currentTurn = activeTurns.get(turnIndex);
        currentNpcLine = pickRandomFromPool(currentTurn.npcPool());
        turnIndex++;

        if (turnIndex < activeTurns.size()) {
            currentPlayerPrompt = activeTurns.get(turnIndex).playerPrompt();
        } else {
            currentPlayerPrompt = "";
            dialogueFinished = true;
        }
    }

    private String pickRandomFromPool(ArrayList<String> pool) {
        if (pool == null || pool.isEmpty()) {
            return "...";
        }
        int index = GameApp.randomInt(0, pool.size() - 1);
        return pool.get(index);
    }

    // Getters for UI / Screen
    public int getCurrentTurnNumber() {
        return turnIndex;
    }

    public int getTotalTurns() {
        return activeTurns.size();
    }

    public String getCurrentNpcLine() {
        return currentNpcLine;
    }

    public String getCurrentPlayerPrompt() {
        return currentPlayerPrompt;
    }

    public boolean isDialogueFinished() {
        return dialogueFinished;
    }
}