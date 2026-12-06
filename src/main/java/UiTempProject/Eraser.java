package UiTempProject;

public class Eraser extends UtensilFactory
{


    public Eraser(Marking erase)
    {
        super();

    }


    @Override
    public boolean getGrad() {
        return false;
    }

    @Override
    public double defaultWidth() {
        return 0;
    }

    @Override
    public double utensilWidth() {
        return 0;
    }

    @Override
    public double utensilTransparency() {
        return 0;
    }
}
