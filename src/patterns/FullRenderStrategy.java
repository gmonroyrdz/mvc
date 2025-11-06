package patterns;

import model.Model;
import view.View;

public class FullRenderStrategy implements UpdateStrategy{

    @Override
    public void updateView(View v, Model m) {
        System.out.println("Render completo:");
        v.render();
    }


}
