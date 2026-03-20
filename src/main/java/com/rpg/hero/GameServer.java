// src/main/java/com/rpg/server/GameServer.java
package com.rpg.hero;

import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.*;

public class GameServer {

    private static final int PORT = 8080;

    public static void start() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        // Rutas API
        server.createContext("/api/hero",   new HeroHandler());
        server.createContext("/api/combat", new HeroHandler());

        // Sirve el index.html desde /web
        server.createContext("/", exchange -> {
            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            Path htmlPath = Path.of("web/index.html");
            byte[] bytes = Files.readAllBytes(htmlPath);
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.getResponseBody().close();
        });

        server.setExecutor(null);
        server.start();
        System.out.println("🎮 RPG Decorator Server corriendo en http://localhost:" + PORT);
    }
}