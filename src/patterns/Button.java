package patterns;

public class Button extends Component {
    private String label;

    public Button(String label){
        super();
        this.label = label;
    }

    @Override
    public void render(){
        System.out.println("<button>"+ label + "</button>");
    }
}
