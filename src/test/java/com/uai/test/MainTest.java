package com.uai.test;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MainTest {

    @Test
    void debeGenerarJsonConEstadoOk() {
        String json = Main.generarJsonEstado();
        assertNotNull(json);

        JsonObject parsed = JsonParser.parseString(json).getAsJsonObject();
        assertEquals("hackathon-test", parsed.get("proyecto").getAsString());
        assertEquals("ENTORNO MULTIPLATAFORMA OK", parsed.get("estado").getAsString());
    }
}
