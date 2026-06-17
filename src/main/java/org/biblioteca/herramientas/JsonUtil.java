package org.biblioteca.herramientas;

import com.google.gson.*;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class JsonUtil implements JsonUtilInterface {
    private static Gson instancia = null;

    private JsonUtil() {
    }

}

