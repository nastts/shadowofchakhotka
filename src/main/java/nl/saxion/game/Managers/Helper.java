package nl.saxion.game.Managers;

import nl.saxion.gameapp.GameApp;

public class Helper {

    public static String getRandomColor(){
        String[] allColors = GameApp.getAllColors();
        int randomIndex = (int) (Math.random() * allColors.length);

        return allColors[randomIndex];
    }
    public static boolean isBetween(int x, int lower, int upper) {return lower <= x && x <= upper;}
    public static float convertIntToRational(int number){ //need this to get the numbers after the decimal point
        return (float) number /100;
    }

}
