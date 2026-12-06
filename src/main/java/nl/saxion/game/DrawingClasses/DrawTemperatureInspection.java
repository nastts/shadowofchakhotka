package nl.saxion.game.DrawingClasses;

import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.gameapp.GameApp;

public class DrawTemperatureInspection extends DrawTemplate<DrawingMenuContext>{
    public void draw(DrawingTemperatureInspectionContext context){
        layerOne(context);
        layerTwo(context);
        layerThree(context);
    }

    private void layerOne(DrawingTemperatureInspectionContext context){
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered(context.font, context.text, context.x, context.y, context.color);
        GameApp.endSpriteRendering();
    }
    private void layerTwo(DrawingTemperatureInspectionContext context){

    }
    private void layerThree(DrawingTemperatureInspectionContext context){

    }
}
