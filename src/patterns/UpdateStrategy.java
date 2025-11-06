package patterns;

import model.Model;
import view.View;

public interface UpdateStrategy {
    void updateView(View v, Model m);
}
