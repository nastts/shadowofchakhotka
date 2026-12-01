package nl.saxion.game.Managers;

import nl.saxion.gameapp.GameApp;

public class RandomColorMananger {

    public String getRandomColor(){
        String[] allColors = GameApp.getAllColors();
        int randomIndex = (int) (Math.random() * allColors.length);

        return allColors[randomIndex];
    }
}
