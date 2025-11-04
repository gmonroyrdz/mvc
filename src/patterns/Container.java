package patterns;

import java.util.ArrayList;
import java.util.List;

public class Container extends Component {
    private List<Component> children;

    public Container(){
        super();
        this.children = new ArrayList<>();
    }

    public void addChild(Component child){
        this.children.add(child);
    }

    public void removeChild(Component child){
        this.children.remove(child);
    }

    @Override
    public void render() {
        System.out.println("<div>");
        for(Component c: children){
            c.render();
        }
        System.out.println("</div>");

    }

}
