package com.miempresa.entidad;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ProductoTest {

    @Test
    void testConstructorValido() {
        Producto producto = new Producto("Laptop", 1000.0);

        assertEquals("Laptop", producto.getNombre());
        assertEquals(1000.0, producto.getPrecio());
    }

    @Test
    void testConstructorPrecioNegativo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Producto("Laptop", -100.0);
        });

        assertTrue(exception.getMessage().contains("El precio no puede ser negativo"));
    }

    @Test
    void testGetNombre() {
        Producto producto = new Producto("Teclado", 50.0);

        assertEquals("Teclado", producto.getNombre());
    }

    @Test
    void testGetPrecio() {
        Producto producto = new Producto("Ratón", 25.0);

        assertEquals(25.0, producto.getPrecio());
    }

    @Test
    void testSetNombre() {
        Producto producto = new Producto("Monitor", 200.0);

        producto.setNombre("Monitor 4K");

        assertEquals("Monitor 4K", producto.getNombre());
    }

    @Test
    void testSetPrecioValido() {
        Producto producto = new Producto("Tablet", 300.0);

        producto.setPrecio(350.0);

        assertEquals(350.0, producto.getPrecio());
    }

    @Test
    void testSetPrecioNegativo() {
        Producto producto = new Producto("Tablet", 300.0);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            producto.setPrecio(-50.0);
        });

        assertTrue(exception.getMessage().contains("El precio no puede ser negativo"));
    }
}