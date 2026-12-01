package nl.saxion.game.DrawingClasses;


import nl.saxion.game.ContextClasses.DrawingMainWindowContext;
import nl.saxion.gameapp.GameApp;

public class DrawMainWindow extends DrawTemplate<DrawingMainWindowContext> {
    public void draw(DrawingMainWindowContext context){
        layerOne(context);
        layerTwo(context);
        layerThree(context);
    }

    private void layerOne(DrawingMainWindowContext context){
        GameApp.clearScreen("black");
        /*GameApp.startSpriteRendering();
        GameApp.drawTextCentered("basic", "placeholder for game", context.worldWith/2, context.worldHeight/2, "white");
        GameApp.drawTextCentered("basic", "press enter to exit", context.worldWith/2, context.worldHeight/2 - 100, "white");
        GameApp.endSpriteRendering();*/

        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.mainRectangleX, context.mainRectangleY, context.mainRectangleWidth, context.mainRectangleHeight, context.color);
        GameApp.endShapeRendering();
    }
    private void layerTwo(DrawingMainWindowContext context){

    }
    private void layerThree(DrawingMainWindowContext context){

    }
}
