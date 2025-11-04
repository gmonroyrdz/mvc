package view;

import java.awt.Component;

import model.Model;
import patterns.UpdateStrategy;

public class View  extends Component implements Observer{
    private Model model;
    private UpdateStrategy strategy;
    private Component root;

    public View(Model model, UpdateStrategy strategy){
        this.model = model;
        this.strategy = strategy;
        this.model.attach(this);
    }

    public void setRoot(Component root){
        this.root = root;
    }

    public void setStrategy(UpdateStrategy strategy){
        this.strategy = strategy;
    }

    @Override
    public void update(){
        strategy.updateView(this, model);
    }

    @Override
    public void render(){
        System.out.println(model.getDato());
        if(root != null)
            root.render();
    }
}
