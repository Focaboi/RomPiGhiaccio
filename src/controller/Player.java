package controller;

import java.util.List;
import java.util.Scanner;

import models.Entity;
import models.actions.Action;
import models.actions.core.Flee;

public class Player {

    Scanner input = new Scanner(System.in);
   
    public Player () {
    }

    public static void clearConsole() {
        try {
                if (System.getProperty("os.name").contains("Windows")) {
                    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                } else {
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
                }
        } catch (Exception ex) {
                // Fallback se fallisce
                for (int i = 0; i < 50; i++) System.out.println();
        }
    }

    public Action chooseAction(Entity e) {
        int c = 0;
        //lista azioni disponibili
        for (Action a : e.getAvailable().values()) {
            c += 1;
            System.out.println(c + ") " + a.toString());
        }
        System.out.println((c+1) + ") " + "Salta il turno\n");
        System.out.println("Seleziona un'abilità tra quelle disponibili, 0 -> nessuna scelta");
        int choice = -1;
        do {
            try {
                choice = Integer.parseInt(input.next());
            } catch (NumberFormatException ex) {}
        } while (choice > c + 1 || choice <= 0);
        if (choice == c+1) return null;
        
        Action result = e.getAvailable().values().stream().skip(choice - 1).findFirst().orElse(null);
        clearConsole();

        return result;
    }

    public Action chooseTarget(Action action, List<Entity> fighters) {
        if (action == null) return null;
        if (action instanceof Flee) {
            action.setTarget(fighters);
            action.setCdResidual(action.getCooldown());
            action.setCtResidual(action.getCastTime());
            return action;
        }

        //lista bersagli
        int c = 0;
        for (Entity entity : fighters) {
            c += 1;
            System.out.println(c + ") " + entity.toString());
        }
        System.out.println((c+1) + ") " + "Salta il turno\n");
        int choice = -1;
        System.out.println("Seleziona un bersaglio tra quelli disponibili, 0 -> nessuna scelta");
        choice = -1;
        do {
            try {
                choice = Integer.parseInt(input.next());
            } catch (NumberFormatException ex) {}
        } while (choice > c+1 || choice <= 0);
        if (choice == c+1) return null;
        action.setSingleTarget(fighters.get(choice - 1));
        action.setCdResidual(action.getCooldown());
        action.setCtResidual(action.getCastTime());
        clearConsole();
        for (Entity entity : fighters) System.out.println(entity.toString() + "\n");
        return action;
    }

}
