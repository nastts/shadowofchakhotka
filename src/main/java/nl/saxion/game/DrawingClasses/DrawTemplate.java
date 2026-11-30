package nl.saxion.game.DrawingClasses;

public abstract class DrawTemplate<T> {

    public void draw(T context){
        layerOne(context);
        layerTwo(context);
        layerThree(context);
    }

    private void layerOne(T context){

    }
    private void layerTwo(T context){

    }
    private void layerThree(T context){

    }

}
