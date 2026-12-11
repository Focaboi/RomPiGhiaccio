package controller;

import java.util.List;
import java.util.Scanner;

import models.Entity;
import models.actions.Action;

public class Player {

    Scanner input = new Scanner(System.in);
    public Player () {}

    public Action chooseAction(Entity e, List<Entity> fighters) {
        System.out.println("CHOOSING ACTION FOR " + e);
        int c = 0;
        for (Action a : e.getAvailable().values()) {
            c += 1;
            System.out.println(c + a.toString() + "\n");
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

        c = 0;
        for (Entity entity : fighters) {
            c += 1;
            System.out.println(c + entity.toString() + "\n");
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
        System.out.println("Scelta: " + result);
        System.out.println("CT: " + result.getCtResidual());
        return result;
    }

    //   public Action autoChoose (Entity target) {
    //     if (getAvailable().isEmpty()) return null;
    //     Action a = getAvailable().get("BaseAttack");
    //     if (a == null) return null;
    //     a.setCdResidual(a.getCooldown());
    //     a.setCtResidual(a.getCastTime());
    //     //impostazione bersaglio, se single target un singolo bersaglio
    //     List<Entity> targets = new ArrayList<>();
    //     targets.add(target);
    //     a.setTarget(targets);
    //     return a; 
    // }
}
