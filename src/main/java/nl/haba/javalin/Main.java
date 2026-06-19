package nl.haba.javalin;

import io.javalin.Javalin;

public class Main {

    public static void main(String[] args) {
        var app = Javalin.create().start(7070);

        app.get("/begroeting", ctx -> {
            String naam = ctx.queryParam("naam");

            if (naam == null || naam.isBlank()) {
                ctx.status(400).result("Geef een naam mee als parameter.");
                return;
            }

            ctx.result("Hallo, " + naam + "! Welkom!");
        });
    }

}
