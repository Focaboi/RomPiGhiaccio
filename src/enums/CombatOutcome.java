package enums;

public enum CombatOutcome { //ordine decrescente di benefici
    FLAWLESS_VICTORY,
    VICTORY,
    ENEMY_FLED,
    CASUALTY,       //attualmente non gestito da CombatManager
    PLAYER_FLED,
    DEFEAT;
}
