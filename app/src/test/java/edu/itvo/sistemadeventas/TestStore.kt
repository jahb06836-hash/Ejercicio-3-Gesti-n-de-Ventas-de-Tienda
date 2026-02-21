package edu.itvo.sistemadeventas

import models.*
import logic.*
import org.junit.Test
import org.junit.Assert.*

class TestStore {

    @Test
    fun `debe verificar stock antes de confirmar la orden`() {
        val validador = StockValidator()
        val sistema = SystemStore(validador)

        // Producto con stock en 0
        val playStation = Product("PS5", 12000.0, 0)
        val cliente = Customer("Jorge", "jorge@itvo.edu.mx")
        val carrito = Cart()

        carrito.agregarProducto(playStation)

        // Acción: Intentar comprar sin stock
        val resultadoCompra = sistema.procesarCompra(cliente, carrito)

        // Verificación: La compra debe fallar
        assertFalse("No se debe permitir la compra si el stock es 0", resultadoCompra)
    }

    @Test
    fun `debe calcular el total aplicando el 16 por ciento de impuestos`() {
        val validador = StockValidator()
        val sistema = SystemStore(validador)

        val producto = Product("Teclado", 100.0, 10)
        val cliente = Customer("Luis", "luis@itvo.edu.mx")
        val carrito = Cart()
        carrito.agregarProducto(producto)

        sistema.procesarCompra(cliente, carrito)


        val totalEsperado = 116.0
        val totalReal = cliente.historialCompras.last().total

        assertEquals("El cálculo del total con IVA es incorrecto", totalEsperado, totalReal, 0.01)
    }

    @Test
    fun `debe registrar la orden en el historial del cliente despues de la compra`() {
        val validador = StockValidator()
        val sistema = SystemStore(validador)

        val producto = Product("Monitor", 3000.0, 5)
        val cliente = Customer("Alberto", "alberto@itvo.edu.mx")
        val carrito = Cart()
        carrito.agregarProducto(producto)

        // Verificamos que el historial empiece vacío
        assertEquals(0, cliente.historialCompras.size)

        sistema.procesarCompra(cliente, carrito)

        // Verificación: El historial ahora debe tener 1 registro
        assertEquals("La orden no se registró en el historial del cliente", 1, cliente.historialCompras.size)
    }
}