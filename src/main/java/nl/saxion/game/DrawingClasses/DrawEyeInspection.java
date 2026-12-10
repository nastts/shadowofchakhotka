package nl.saxion.game.DrawingClasses;

import nl.saxion.game.ContextClasses.DrawingEyesInspectionContext;
import nl.saxion.gameapp.GameApp;

public class DrawEyeInspection extends DrawTemplate<DrawingEyesInspectionContext>{
    public void drawButton(DrawingEyesInspectionContext context){
        buttonLayer(context);
    }
    public void drawLight(DrawingEyesInspectionContext context){
        lightLayer(context);
    }

    private void buttonLayer(DrawingEyesInspectionContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.eyesInspectButton.x, context.eyesInspectButton.y, context.eyesInspectButton.width, context.eyesInspectButton.height, context.eyesInspectButton.color);
        GameApp.endShapeRendering();

    }
    private void lightLayer(DrawingEyesInspectionContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.eyesInspectLight.x, context.eyesInspectLight.y, context.eyesInspectLight.width, context.eyesInspectLight.height, context.eyesInspectLight.color);
        GameApp.endShapeRendering();
    }
}