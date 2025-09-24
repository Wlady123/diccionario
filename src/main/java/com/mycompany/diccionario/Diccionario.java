
package com.mycompany.diccionario;

import java.util.HashMap;
import java.util.Map;


public class Diccionario {

    public static void main(String[] args) {
        // Crear el diccionario (Map) llamado informacion_personal
        Map<String, Object> informacion_personal = new HashMap<>();

        // Agregar claves iniciales: "nombre", "edad", "ciudad" y "profesion"
        informacion_personal.put("nombre", "Maria Lopez");
        informacion_personal.put("edad", 29); // Integer como ejemplo
        informacion_personal.put("ciudad", "Quito");
        informacion_personal.put("profesion", "Diseñadora gráfica");

        // Acceder al valor asociado con la clave "ciudad" y mostrarlo
        System.out.println("Ciudad original: " + informacion_personal.get("ciudad"));

        // Modificar el valor de la clave "ciudad" a otra ciudad
        informacion_personal.put("ciudad", "Guayaquil");
        System.out.println("Ciudad modificada: " + informacion_personal.get("ciudad"));

        // Agregar / actualizar la clave "profesion" (put añade o sobrescribe)
        informacion_personal.put("profesion", "Ingeniera de software");
        System.out.println("Profesion actualizada: " + informacion_personal.get("profesion"));

        // Verificar si la clave "telefono" existe; si no existe, agregarla con un número ficticio
        if (!informacion_personal.containsKey("telefono")) {
            informacion_personal.put("telefono", "0987654321"); // número ficticio
            System.out.println("Se agrego la clave 'telefono'.");
        } else {
            System.out.println("La clave 'telefono' ya existe: " + informacion_personal.get("telefono"));
        }

        // Eliminar la clave "edad" del diccionario porque no es necesaria
        informacion_personal.remove("edad");

        // Imprimir el diccionario resultante después de todas las operaciones
        System.out.println("Diccionario final: " + informacion_personal);
        
    }
}
