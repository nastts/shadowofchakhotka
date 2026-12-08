package nl.saxion.game.DrawingClasses;

import nl.saxion.game.ContextClasses.DrawingTemperatureInspectionContext;
import nl.saxion.game.ContextClasses.DrawingMenuContext;
import nl.saxion.gameapp.GameApp;

public class DrawTemperatureInspection extends DrawTemplate<DrawingMenuContext>{
    public void drawTemperature(DrawingTemperatureInspectionContext context){
        temperatureTextLayer(context);
    }
    public void drawButton(DrawingTemperatureInspectionContext context){
        buttonLayer(context);
    }

    private void temperatureTextLayer(DrawingTemperatureInspectionContext context){
        GameApp.startSpriteRendering();
        GameApp.drawTextCentered(context.font, context.text, context.x, context.y, context.color);
        GameApp.endSpriteRendering();
    }
    private void buttonLayer(DrawingTemperatureInspectionContext context){
        GameApp.startShapeRenderingFilled();
        GameApp.drawRect(context.temperatureInspectRectangle.x, context.temperatureInspectRectangle.y, context.temperatureInspectRectangle.width, context.temperatureInspectRectangle.height, context.temperatureInspectRectangle.color);
        GameApp.endShapeRendering();
    }
    private void layerThree(DrawingTemperatureInspectionContext context){

    }
}
