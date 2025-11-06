package controller;

import java.util.Scanner;
import model.Model;

public class Controller {
    private Model model;

    public Controller(Model model){
        this.model = model;
    }

    /**
     * Simulador de inteprete de comandos.
     */
    public void start(){
        Scanner sc = new Scanner(System.in);
        while (true) { 
            System.out.println("Nuevo mensaje (o 'exit'):");
            String input = sc.nextLine();
            if("exit".equalsIgnoreCase(input))
                break;
            model.addDato(input);
        }
        sc.close();
    }

}
