// src/main/java/com/rpg/decorator/EquipmentDecorator.java
package com.rpg.decorator;

import com.rpg.core.Hero;

/**
 * Decorator abstracto. Envuelve a un Hero y delega por defecto.
 * Cada subclase sobreescribe solo lo que modifica.
 */
public abstract class EquipmentDecorator implements Hero {

    protected final Hero wrapped;

    public EquipmentDecorator(Hero hero) {
        this.wrapped = hero;
    }

    @Override public String getName()    { return wrapped.getName(); }
    @Override public int getAttack()     { return wrapped.getAttack(); }
    @Override public int getDefense()    { return wrapped.getDefense(); }
    @Override public int getSpeed()      { return wrapped.getSpeed(); }
    @Override public int getHealth()     { return wrapped.getHealth(); }
    @Override public String getDescription() { return wrapped.getDescription(); }
}