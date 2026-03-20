// src/main/java/com/rpg/combat/CombatSimulator.java
package com.rpg.combat;

import com.rpg.core.Hero;
import java.util.ArrayList;
import java.util.List;

public class CombatSimulator {

    public static List<String> simulate(Hero attacker, Hero defender) {
        List<String> log = new ArrayList<>();

        int attackerHp = attacker.getHealth();
        int defenderHp = defender.getHealth();

        log.add("⚔️ COMBATE: " + attacker.getName() + " vs " + defender.getName());
        log.add("─────────────────────────────────");

        int round = 1;
        while (attackerHp > 0 && defenderHp > 0 && round <= 20) {
            // Daño del atacante al defensor
            int dmgToDefender = Math.max(1, attacker.getAttack() - defender.getDefense() / 2);
            defenderHp -= dmgToDefender;
            log.add("Ronda " + round + ": " + attacker.getName()
                    + " inflige " + dmgToDefender + " daño → "
                    + defender.getName() + " HP: " + Math.max(0, defenderHp));

            if (defenderHp <= 0) break;

            // Daño del defensor al atacante
            int dmgToAttacker = Math.max(1, defender.getAttack() - attacker.getDefense() / 2);
            attackerHp -= dmgToAttacker;
            log.add("Ronda " + round + ": " + defender.getName()
                    + " contraataca " + dmgToAttacker + " daño → "
                    + attacker.getName() + " HP: " + Math.max(0, attackerHp));

            round++;
        }

        log.add("─────────────────────────────────");
        if (defenderHp <= 0 && attackerHp > 0) {
            log.add("🏆 ¡" + attacker.getName() + " GANA el combate!");
        } else if (attackerHp <= 0 && defenderHp > 0) {
            log.add("🏆 ¡" + defender.getName() + " GANA el combate!");
        } else {
            log.add("🤝 EMPATE — ambos héroes sobreviven.");
        }

        return log;
    }
}