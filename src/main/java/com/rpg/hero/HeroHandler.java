// src/main/java/com/rpg/server/HeroHandler.java
package com.rpg.hero;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.rpg.combat.CombatSimulator;
import com.rpg.core.BaseHero;
import com.rpg.core.Hero;
import com.rpg.decorator.armour.IronArmor;
import com.rpg.decorator.armour.LeatherArmor;
import com.rpg.decorator.buff.SpeedBuff;
import com.rpg.decorator.buff.StrengthBuff;
import com.rpg.decorator.power.Fireball;
import com.rpg.decorator.power.ShieldSpell;
import com.rpg.decorator.weapon.Bow;
import com.rpg.decorator.weapon.Sword;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class HeroHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // CORS para desarrollo local
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");

        URI uri = exchange.getRequestURI();
        String path = uri.getPath();

        if ("OPTIONS".equals(exchange.getRequestMethod())) {
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        String response;

        if (path.startsWith("/api/hero")) {
            // Parámetros: ?name=Arthas&armor=iron&weapon=sword&power=fireball&buff=strength
            Map<String, String> params = parseQuery(uri.getQuery());
            Hero hero = buildHero(params);
            response = heroToJson(hero);

        } else if (path.startsWith("/api/combat")) {
            Map<String, String> params = parseQuery(uri.getQuery());
            Hero hero1 = buildHero(params);

            // Enemigo predefinido para el combate
            Hero enemy = new IronArmor(new Sword(new BaseHero("Dragón Oscuro")));
            List<String> log = CombatSimulator.simulate(hero1, enemy);
            response = combatToJson(hero1, enemy, log);

        } else {
            response = "{\"error\": \"Ruta no encontrada\"}";
            exchange.sendResponseHeaders(404, response.getBytes().length);
            exchange.getResponseBody().write(response.getBytes(StandardCharsets.UTF_8));
            exchange.getResponseBody().close();
            return;
        }

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private Hero buildHero(Map<String, String> params) {
        String name   = params.getOrDefault("name", "Héroe");
        String armor  = params.getOrDefault("armor", "none");
        String weapon = params.getOrDefault("weapon", "none");
        String power  = params.getOrDefault("power", "none");
        String buff   = params.getOrDefault("buff", "none");

        Hero hero = new BaseHero(name);

        // Aplicar decoradores en capas (el orden importa)
        hero = switch (armor) {
            case "leather" -> new LeatherArmor(hero);
            case "iron"    -> new IronArmor(hero);
            default        -> hero;
        };

        hero = switch (weapon) {
            case "sword" -> new Sword(hero);
            case "bow"   -> new Bow(hero);
            default      -> hero;
        };

        hero = switch (power) {
            case "fireball" -> new Fireball(hero);
            case "shield"   -> new ShieldSpell(hero);
            default         -> hero;
        };

        hero = switch (buff) {
            case "strength" -> new StrengthBuff(hero);
            case "speed"    -> new SpeedBuff(hero);
            default         -> hero;
        };

        return hero;
    }

    private Map<String, String> parseQuery(String query) {
        Map<String, String> result = new HashMap<>();
        if (query == null || query.isEmpty()) return result;
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) result.put(kv[0], kv[1]);
        }
        return result;
    }

    private String heroToJson(Hero h) {
        return String.format(
            "{\"name\":\"%s\",\"attack\":%d,\"defense\":%d,\"speed\":%d,\"health\":%d,\"description\":\"%s\"}",
            escape(h.getName()), h.getAttack(), h.getDefense(),
            h.getSpeed(), h.getHealth(),
            escape(h.getDescription())
        );
    }

    private String combatToJson(Hero h1, Hero h2, List<String> log) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"hero\":").append(heroToJson(h1)).append(",");
        sb.append("\"enemy\":").append(heroToJson(h2)).append(",");
        sb.append("\"log\":[");
        for (int i = 0; i < log.size(); i++) {
            sb.append("\"").append(escape(log.get(i))).append("\"");
            if (i < log.size() - 1) sb.append(",");
        }
        sb.append("]}");
        return sb.toString();
    }

    private String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}