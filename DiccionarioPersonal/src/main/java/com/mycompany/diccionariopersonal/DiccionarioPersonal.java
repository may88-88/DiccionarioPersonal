package com.mycompany.diccionariopersonal;

import java.util.Map;
import java.util.LinkedHashMap;

public class DiccionarioPersonal {
    public static void main(String[] args) {
        
        // 1) Crear un diccionario con la información solicitada
        Map<String, Object> informacionPersonal = new LinkedHashMap<>();
        informacionPersonal.put("nombre", "Marilyn Intriago");    // Nombre ficticio
        informacionPersonal.put("edad", 20);                 // Edad inicial 20
        informacionPersonal.put("ciudad", "Guayaquil");     // Ciudad inicial
        informacionPersonal.put("profesion", "Estudiante");  // Profesión inicial

        // 2) Acceder y mostrar el valor de la clave "ciudad"
        String ciudadActual = (String) informacionPersonal.get("ciudad");
        System.out.println("Ciudad original: " + ciudadActual);

        // Modificar la ciudad con otra diferente
        informacionPersonal.put("ciudad", "Esmeraldas");

        // 3) Agregar o actualizar la profesión
        informacionPersonal.put("profesion", "Ingeniera de Software");

        // 4) Verificar si existe la clave "telefono"; si no, agregarla
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.put("telefono", "0988-653-000"); // número ficticio
        }

        // 5) Eliminar la clave "edad"
        informacionPersonal.remove("edad");

        // 6) Imprimir el diccionario final
        System.out.println("\nDiccionario final:");
        for (Map.Entry<String, Object> entry : informacionPersonal.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

