package controller;

import java.util.List;
import java.util.Scanner;

import models.Entity;
import models.actions.Action;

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

    public Action chooseAction(Entity e, List<Entity> fighters) {
        int c = 0;
        for (Action a : e.getAvailable().values()) {
            c += 1;
            System.out.println(c + ") " + a.toString() + "\n");
        }
        System.out.println("Seleziona un'abilità tra quelle disponibili, 0 -> nessuna scelta");
        int choice = -1;
        do {
            try {
                choice = Integer.parseInt(input.next());
            } catch (NumberFormatException ex) {}
        } while (choice > c || choice < 0);
        if (choice == 0) return null;
        
        Action result = e.getAvailable().values().stream().skip(choice - 1).findFirst().orElse(null);
        clearConsole();

        c = 0;
        for (Entity entity : fighters) {
            c += 1;
            System.out.println(c + ") " + entity.toString() + "\n");
        }
        System.out.println("Seleziona un bersaglio tra quelli disponibili, 0 -> nessuna scelta");
        choice = -1;
        do {
            try {
                choice = Integer.parseInt(input.next());
            } catch (NumberFormatException ex) {}
        } while (choice > c || choice < 0);
        if (choice == 0) return null;
        result.setSingleTarget(fighters.get(choice - 1));
        result.setCdResidual(result.getCooldown());
        result.setCtResidual(result.getCastTime());
        clearConsole();
        for (Entity entity : fighters) System.out.println(entity.toString() + "\n");
        return result;
    }
}
