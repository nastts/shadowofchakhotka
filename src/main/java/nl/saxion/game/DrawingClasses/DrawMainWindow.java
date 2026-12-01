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
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.mainTableX, context.mainTableY, context.mainTableWidth, context.mainTableHeight, context.mainTableColor);
        GameApp.endShapeRendering();
    }
    private void layerTwo(DrawingMainWindowContext context){

    }
    private void layerThree(DrawingMainWindowContext context){

    }
}
