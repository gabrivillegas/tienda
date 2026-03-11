package com.miempresa.entidad;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.List;

class TiendaTest {

    @Test
    void testTiendaInicialmenteVacia() {
        Tienda tienda = new Tienda();

        List<Producto> productos = tienda.obtenerProductos();

        assertTrue(productos.isEmpty());
    }

    @Test
    void testAgregarProducto() {
        Tienda tienda = new Tienda();
        Producto producto = new Producto("Laptop", 1000.0);

        tienda.agregarProducto(producto);

        List<Producto> productos = tienda.obtenerProductos();
        assertEquals(1, productos.size());
        assertEquals("Laptop", productos.get(0).getNombre());
    }

    @Test
    void testObtenerProductosDevuelveCopia() {
        Tienda tienda = new Tienda();
        Producto producto = new Producto("Ratón", 25.0);

        tienda.agregarProducto(producto);

        List<Producto> lista = tienda.obtenerProductos();
        lista.clear(); // modificamos la copia

        // La lista interna de la tienda no debe cambiar
        assertEquals(1, tienda.obtenerProductos().size());
    }

    @Test
    void testCalcularPrecioTotalVacio() {
        Tienda tienda = new Tienda();

        double total = tienda.calcularPrecioTotal();

        assertEquals(0.0, total);
    }

    @Test
    void testCalcularPrecioTotalConProductos() {
        Tienda tienda = new Tienda();

        tienda.agregarProducto(new Producto("Teclado", 50.0));
        tienda.agregarProducto(new Producto("Ratón", 25.0));
        tienda.agregarProducto(new Producto("Monitor", 200.0));

        double total = tienda.calcularPrecioTotal();

        assertEquals(275.0, total);
    }
}