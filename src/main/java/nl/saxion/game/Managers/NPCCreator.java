package nl.saxion.game.Managers;
import nl.saxion.game.Objects.NPC_Objects.*;
import nl.saxion.gameapp.GameApp;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
import static nl.saxion.game.Managers.Helper.*;

public class NPCCreator {
    private final ArrayList<ArrayList<String>> firstNames; //first array is for Male names second is for female names
    private final ArrayList<ArrayList<String>> lastNames;
    private final ArrayList<NPC> npcList;
    private int currentNPCindex;
    private final ArrayList<StoryNPC> storyNPCS;

    public NPCCreator() throws FileNotFoundException {
       this.firstNames = getNamesFromFile(new File("src/main/resources/NPC files/NPC names/First names.txt"));
       this.lastNames = getNamesFromFile(new File("src/main/resources/NPC files/NPC names/LastNames.txt"));
       this.npcList = createNpcs();
       this.storyNPCS = loadStoryNpcs();
    }

    private ArrayList<ArrayList<String>> getNamesFromFile(File inputFile) throws FileNotFoundException {

        ArrayList<ArrayList<String>> output = new ArrayList<>();
        output.add(new ArrayList<>());
        output.add(new ArrayList<>());

        Scanner scr = new Scanner(inputFile).useDelimiter(",");

        scr.nextLine();

        while(scr.hasNextLine()){
            output.get(0).add(scr.next().replace(",",""));
            output.get(1).add(scr.nextLine().replace(",",""));
        }

        scr.close();
        return output;
    }

    private ArrayList<NPC> createNpcs(){
            ArrayList<NPC> output = new ArrayList<>();

            for(int i = 0;i <= firstNames.getFirst().size()+firstNames.getLast().size();i++){ //Creates as many npcs as there are unique names
                String gender = getRandomGender();
                output.add(new NPC(gender,selectName(gender), getTemperature(sicknessLevel()),null,null, null, sicknessLevel()));
            }
            return output;
    }
    private ArrayList<StoryNPC> loadStoryNpcs() throws FileNotFoundException {

        ArrayList<File> npcFiles = new ArrayList<>();
        ArrayList<StoryNPC> output = new ArrayList<>();

        File temp = new File("src/main/resources/NPC files/StoryNPCS/NPCFiles");
        Scanner scr = new Scanner(temp);

        while(scr.hasNextLine()){
            npcFiles.add(new File(scr.nextLine()));
        }

        scr.close();

        for(File file:npcFiles){
            StoryNPC tempNPC = createStoryNpc(file);
            System.out.println(tempNPC);
            output.add(tempNPC);
        }


        return output;
    }

    private StoryNPC createStoryNpc(File file) throws FileNotFoundException {
        String name;
        ArrayList<Dialogue> tempDialogue = new ArrayList<>();
        Scanner scr = new Scanner(file).useDelimiter("/");
        scr.nextLine();

        name = scr.nextLine().replace("/","");
        int eventIndex = 0;
        tempDialogue.add(new Dialogue());


        int index = 0;
        while(scr.hasNextLine()){

            String line = scr.nextLine();
            if(line.equalsIgnoreCase("*")){//checks if the line is a star or not,
                eventIndex++;                          // if it is then it creates a new dialogue array and starts filling it instead
                tempDialogue.add(new Dialogue());
            }
            else if(index==0){                                  //The dialogue input alters. 0 is always the NPC 1 is always the player
                tempDialogue.get(eventIndex).addNPCSpeech(line);
            } else if(index == 1) {
                tempDialogue.get(eventIndex).addPlayerReply(line);
            }
            if(index == 1) index=0;
            index++;
        }

        StoryNPC output = new StoryNPC(name, null, tempDialogue);
        scr.close();

        return output;
    }

    private String getRandomGender(){
        String[] output = {"Male","Female","Null"};

        if(lastNames.get(0).isEmpty() && !lastNames.get(1).isEmpty()){//If there are enough names in the list it selects gender randomly
            return output[1];
                                                                      //else it selects depending on which list has remaining name
        } else if (lastNames.get(1).isEmpty() && !lastNames.get(0).isEmpty()){

            return output[0];
        } else if(lastNames.get(0).isEmpty() && lastNames.get(1).isEmpty()){

            return output[2]; //gives a null if neither of lists have names
        }

        return output[GameApp.randomInt(0,2)];
    }

        private ArrayList<Dialogue> getDialogue(Scanner scr, int events){

        int dialogueIndex = 0;
        ArrayList<Dialogue> tempDialogue = new ArrayList<>();

        for (int i = 0; i < events; i++) {
            tempDialogue.add(new Dialogue());
        }

        int player=0;
        while(scr.hasNextLine()){
            //This is a complete mess. Do not bother touching it
            tempDialogue.get(dialogueIndex).addNPCSpeech(scr.nextLine());
            tempDialogue.get(dialogueIndex).addPlayerReply(scr.nextLine());
            player++;
            String check = scr.nextLine();
            if(Objects.equals(check, "+")) dialogueIndex++;
            System.out.println( player);
        }


        return tempDialogue;
    }

    private String selectName(String gender){//0 for male and 1 for female

        if(gender.equals("Male")){
          return getNameOutput(0);
        } else if (gender.equals("Female")) {
          return getNameOutput(1);
        } else return "null";

    }
    private String getNameOutput(int gender){
        StringBuilder stb = new StringBuilder();

        if(firstNames.get(gender).size() >1 ){//random number generator breaks without this if statement
            int randomFirstNameIndex = GameApp.randomInt(0,firstNames.get(gender).size()-1);
            int randomLastNameIndex = GameApp.randomInt(0,lastNames.get(gender).size()-1);

            stb.append(firstNames.get(gender).get(randomFirstNameIndex))
                    .append(" ")
                    .append(lastNames.get(gender).get(randomLastNameIndex)) ;

            firstNames.get(gender).remove(randomFirstNameIndex);
            lastNames.get(gender).remove(randomLastNameIndex); //removes used up names


        } else{

            stb.append(firstNames.get(gender).getFirst())
                    .append(" ")
                    .append(lastNames.get(gender).getFirst()) ;

            firstNames.get(gender).removeFirst();
            lastNames.get(gender).removeFirst(); //removes used up names
        }
        return stb.toString();
    }


    private float getTemperature(int sicknessLevel){
        return switch (sicknessLevel) {
            case 0 -> 36 + convertIntToRational(GameApp.randomInt(0, 99));
            case 1 -> 37 + convertIntToRational(GameApp.randomInt(0, 99));
            case 2 -> 38 + convertIntToRational(GameApp.randomInt(0, 99));
            case 3 -> GameApp.randomInt(39, 42) + convertIntToRational(GameApp.randomInt(0, 99));
            default -> 0;
        };
    }

    private int sicknessLevel(){
        int sicknessLevel = GameApp.randomInt(0,100);

        if(isBetween(sicknessLevel,0,30)){ //this lets you adjust how rare each sickness level is
            return 0;
        } else if (isBetween(sicknessLevel,30,50)){
            return 1;
        } else if(isBetween(sicknessLevel,51,90)){
            return 2;
        } else return 3;
    }

    public ArrayList<NPC> getNpcList(){
        return npcList;
    }


    public void show(){
        System.out.println(getCurrentNPC());
    }

    public NPC getCurrentNPC(){
        return npcList.get(currentNPCindex);
    }

    public boolean changeCurrentNPCindex(){
        if (currentNPCindex >= npcList.size() - 1){
            return false;
        }
        currentNPCindex++;
        return true;
    }
}
