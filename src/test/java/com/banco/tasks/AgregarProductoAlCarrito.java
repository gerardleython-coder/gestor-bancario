package com.banco.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import com.banco.ui.PaginaProductos;
import com.banco.ui.PaginaCarrito;

public class AgregarProductoAlCarrito implements Task {
    private final String nombreProducto;
    private final int cantidad;

    public AgregarProductoAlCarrito(String nombreProducto, int cantidad) {
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Buscar el producto
        actor.attemptsTo(
            WaitUntil.the(PaginaProductos.CAMPO_BUSCAR, isVisible()).forNoMoreThan(10).seconds(),
            Enter.theValue(nombreProducto).into(PaginaProductos.CAMPO_BUSCAR),
            Click.on(PaginaProductos.BOTON_BUSCAR),
            // Esperar a que el producto específico aparezca
            WaitUntil.the(PaginaProductos.PRODUCTO_POR_NOMBRE.of(nombreProducto), isVisible()).forNoMoreThan(10).seconds(),
            // Seleccionar / abrir el producto (si aplica)
            Click.on(PaginaProductos.PRODUCTO_POR_NOMBRE.of(nombreProducto))
        );

        // Agregar la cantidad indicada (clic repetido sobre el botón de agregar dentro del bloque del producto)
        for (int i = 0; i < Math.max(1, cantidad); i++) {
            actor.attemptsTo(
                WaitUntil.the(PaginaProductos.BOTON_AGREGAR_PRODUCTO_POR_NOMBRE.of(nombreProducto), isVisible()).forNoMoreThan(5).seconds(),
                Click.on(PaginaProductos.BOTON_AGREGAR_PRODUCTO_POR_NOMBRE.of(nombreProducto))
            );
        }

        // Ir al carrito para verificar que el producto fue agregado
        actor.attemptsTo(
            Click.on(PaginaCarrito.BOTON_VER_CARRITO),
            WaitUntil.the(PaginaCarrito.LISTA_PRODUCTOS, isVisible()).forNoMoreThan(10).seconds(),
            WaitUntil.the(PaginaCarrito.PRODUCTO_EN_CARRITO_POR_NOMBRE.of(nombreProducto), isVisible()).forNoMoreThan(10).seconds()
        );
    }

    public static AgregarProductoAlCarrito agregar(String nombreProducto, int cantidad) {
        return Tasks.instrumented(AgregarProductoAlCarrito.class, nombreProducto, cantidad);
    }
}
