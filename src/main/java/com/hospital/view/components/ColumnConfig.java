package com.hospital.view.components;

import java.util.function.Function;

/** Describe una columna de la tabla: encabezado y como extraer el valor a mostrar desde la entidad T. */
public record ColumnConfig<T>(String header, Function<T, Object> valueExtractor) {
}
