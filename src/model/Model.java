package model;

import java.util.ArrayList;
import java.util.List;

import patterns.Subject;

public class Model extends Subject{
    private List<String> dato;
    public Model(){
        super();
        this.dato = new ArrayList<>();
    }

    public List<String> getDato(){
        return dato;
    }

    /**
     * Si se asigna una lista como parámetro debemos asegurarnos de que los elementos no sean iguales. 
     * @deprecated Se recomienda el uso de los métodos addDato o removeDato.
     * @param datos List de datos a actulizar en el modelo.
     */
    public void setDato(List<String> datos){
        // Revisar que las listas no sea idénticas en el contenido
        int counter = 0;
        for (String e : this.dato) {
            for(String f: datos)
                if(e.equals(f))
                    counter ++; 
        }
        if(counter == this.dato.size());
        notifyObservers();
        
    }

    public void addDato(String datoNuevo){
        this.dato.add(datoNuevo);
        notifyObservers();
    }

    public void removeDato(String datoAEliminar){
        this.dato.remove(datoAEliminar);
        notifyObservers();
    }


}
