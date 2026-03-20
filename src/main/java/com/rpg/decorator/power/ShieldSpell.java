// src/main/java/com/rpg/decorator/power/ShieldSpell.java
package com.rpg.decorator.power;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class ShieldSpell extends EquipmentDecorator {

    public ShieldSpell(Hero hero) {
        super(hero);
    }

    @Override
    public int getDefense() {
        return wrapped.getDefense() + 18;
    }

    @Override
    public int getHealth() {
        return wrapped.getHealth() + 30;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Escudo Mágico [DEF +18, HP +30]";
    }
}