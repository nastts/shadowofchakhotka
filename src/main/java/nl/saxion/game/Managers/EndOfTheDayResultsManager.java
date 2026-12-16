package nl.saxion.game.Managers;
import com.sun.source.tree.CaseTree;
import nl.saxion.game.Objects.NPC_Objects.NPC;
import nl.saxion.gameapp.GameApp;

public class EndOfTheDayResultsManager {
    final int STARTING_AMOUNT_OF_SURVIVORS = 10;
    final int FIRST_STAGE_SICKNESS_DAMAGE = 2;
    final int SECOND_STAGE_SICKNESS_DAMAGE = 5;
    final int THIRD_STAGE_SICKNESS_DAMAGE = 8;

    int current_amount_of_survivors = STARTING_AMOUNT_OF_SURVIVORS;
    private NPC activeNpc;

    //add the call of function which will call this class when day ends
    public int amountOfSurvivorsCalc(int STARTING_AMOUNT_OF_SURVIVORS){
        int sicknessLevel = activeNpc.getSicknessLevel();
        //if(ENDOFDAYFUNCTION == true){
            switch (sicknessLevel){
                case 0:
                    return current_amount_of_survivors+=1;

                case 1:
                    return current_amount_of_survivors-=FIRST_STAGE_SICKNESS_DAMAGE;

                case 2:
                    return current_amount_of_survivors-=SECOND_STAGE_SICKNESS_DAMAGE;

                case 3:
                    return current_amount_of_survivors-=THIRD_STAGE_SICKNESS_DAMAGE;

            }
        return current_amount_of_survivors;

}
}

