package com.JC;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.FileReader;

public class App {
    public static void main(String[] args) throws Exception {
        // 1. Abrir el archivo JSON
        FileReader lector = new FileReader("datos.json");
        JsonObject raiz = new Gson().fromJson(lector, JsonObject.class);

        // 2. Obtener la lista de usuarios
        JsonArray usuarios = raiz.getAsJsonArray("usuarios");

        // 3. Mostrar cada usuario
        for (JsonElement item : usuarios) {
            JsonObject u = item.getAsJsonObject();
            JsonObject pago = u.getAsJsonObject("registro_pago");

            System.out.println("Usuario: " + u.get("usuario").getAsString());
            System.out.println("Cedula: " + u.get("cedula").getAsString());
            System.out.println("Edad: " + u.get("edad").getAsInt());
            System.out.println("Ruta: " + u.get("ruta").getAsString());
            System.out.println("Pago: " + pago.get("estado").getAsString());
            System.out.println("---------------------------");
        }
    }
}
