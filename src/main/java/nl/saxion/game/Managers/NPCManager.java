package nl.saxion.game.Managers;

import nl.saxion.game.Objects.NPC;
import nl.saxion.gameapp.GameApp;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class NPCManager {
    private final ArrayList<ArrayList<String>> firstNames; //first array is for Male names second is for female names
    private final ArrayList<ArrayList<String>> lastNames;
    private final ArrayList<NPC> npcList;
    private int currentNPCindex;

    public NPCManager() throws FileNotFoundException {
       this.firstNames = getNamesFromFile(new File("src/main/resources/NPC name files/First names.txt"));
       this.lastNames = getNamesFromFile(new File("src/main/resources/NPC name files/LastNames.txt"));
       this.npcList = createNpcs();
       this.currentNPCindex = 0;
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
                int level = sicknessLevel();
                NPC npc = new NPC(gender, selectName(gender), getTemperature(level), null, null);
                npc.setSicknessLevel(level);
                output.add(npc);}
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

        if(isBetween(sicknessLevel,0,10)){ //this lets you adjust how rare each sickness level is
            return 0;
        } else if (isBetween(sicknessLevel,11,50)){
            return 1;
        } else if(isBetween(sicknessLevel,51,90)){
            return 2;
        } else return 3;
    }

    public static boolean isBetween(int x, int lower, int upper) {return lower <= x && x <= upper;}
    private float convertIntToRational(int number){ //need this to get the numbers after the decimal point
        return (float) number /100;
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


    private int currentIndex = 0;

    public NPC getCurrentNpc() {
        if (npcList == null || npcList.isEmpty() || currentIndex < 0 || currentIndex >= npcList.size()) {
            return null;
        }
        return npcList.get(currentIndex);
    }

    public NPC nextNpc() {
        if (npcList == null || npcList.isEmpty()) {
            return null;
        }
        currentIndex++;
        return getCurrentNpc();
    }

}
