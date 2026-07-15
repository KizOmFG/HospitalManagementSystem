package com.hospital.view.components;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Describe un campo del formulario de alta/edicion generado automaticamente:
 * como leer el valor actual (getter), como aplicarlo de vuelta a la entidad
 * (setter) y una validacion simple de formato en texto.
 */
public record FormFieldConfig<T>(String label, Function<T, String> getter, BiConsumer<T, String> setter,
                                  Predicate<String> validator, String mensajeError) {

    public FormFieldConfig(String label, Function<T, String> getter, BiConsumer<T, String> setter) {
        this(label, getter, setter, s -> true, null);
    }
}
