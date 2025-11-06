import controller.Controller;
import model.Model;
import patterns.Button;
import patterns.Container;
import patterns.FullRenderStrategy;
import view.View;

public class App {
    public static void main(String[] args) throws Exception {
        Model model = new Model();

        // Construimos una jerarquía de vistas (Composite)
        Container root = new Container();
        root.addChild(new Button("Aceptar"));
        root.addChild(new Button("Cancelar"));

        // Creamos la vista con una estrategia de 'renderizado'
        View view = new View(model, new FullRenderStrategy());
        view.setRoot(root);

        // Controlador que cambia el modelo
        Controller controller = new Controller(model);
        
        // Mostrar la vista inicial
        view.render();

        // Iniciar interacción con la capa 8 :)
        controller.start();

    }
}
