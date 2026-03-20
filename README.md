# 3. Compilar con Maven
cd rpg-decorator
mvn clean package

# 4. Ejecutar
java -jar target/rpg-decorator-1.0-SNAPSHOT.jar

# 5. Abrir en el navegador
# http://localhost:8080

### ¿Cómo funciona el Patrón Decorator aquí?
```
BaseHero("Arthas")
  → IronArmor(hero)        // envuelve y agrega DEF +20
    → Sword(hero)          // envuelve y agrega ATK +15
      → Fireball(hero)     // envuelve y agrega ATK +25
        → StrengthBuff(hero) // envuelve y multiplica ATK x1.5
```