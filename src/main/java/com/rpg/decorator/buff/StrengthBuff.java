// src/main/java/com/rpg/decorator/buff/StrengthBuff.java
package com.rpg.decorator.buff;

import com.rpg.core.Hero;
import com.rpg.decorator.EquipmentDecorator;

public class StrengthBuff extends EquipmentDecorator {

    public StrengthBuff(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return (int) (wrapped.getAttack() * 1.5);  // +50% ataque
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Buff Fuerza [ATK x1.5]";
    }
}