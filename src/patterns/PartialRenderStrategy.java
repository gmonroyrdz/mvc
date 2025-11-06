package patterns;

import model.Model;
import view.View;

public class PartialRenderStrategy implements UpdateStrategy{

    @Override
    public void updateView(View v, Model m) {
        System.out.println("Actualización parcial:");
        //TODO: hacer que el dato en el modelo se sepa imprimir
        System.out.println(m.getDato());
    }

}
