package org.example.service;

import org.example.model.Order;
import org.example.model.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private final OrderService service = new OrderService();

    @Test
    void deveValidarOrderCorreto() {
        Order Order = new Order(
                "Rannyer",
                List.of(
                        new Product("Notebook", 1, 3000.0),
                        new Product("Mouse", 2, 100.0)
                ),
                200.0
        );

        assertTrue(service.orderIsValid(Order));
    }

    @Test
    void deveInvalidarOrderSemNomeCliente() {
        Order Order = new Order(
                "",
                List.of(new Product("Teclado", 1, 150.0)),
                0.0
        );

        assertFalse(service.orderIsValid(Order));
    }

    @Test
    void deveInvalidarOrderSemItens() {
        Order Order = new Order(
                "Maria",
                List.of(),
                0.0
        );

        assertFalse(service.orderIsValid(Order));
    }

    @Test
    void deveInvalidarItemComQuantidadeZero() {
        Order Order = new Order(
                "João",
                List.of(new Product("Monitor", 0, 900.0)),
                0.0
        );

        assertFalse(service.orderIsValid(Order));
    }

    @Test
    void deveInvalidarItemComPrecoZero() {
        Order Order = new Order(
                "Ana",
                List.of(new Product("Cadeira", 1, 0.0)),
                0.0
        );

        assertFalse(service.orderIsValid(Order));
    }

    @Test
    void deveCalcularTotalCorretamente() {
        Order Order = new Order(
                "Carlos",
                List.of(
                        new Product("Livro", 2, 50.0),
                        new Product("Caderno", 3, 20.0)
                ),
                0.0
        );

        double total = service.calculateTotal(Order);

        assertEquals(160.0, total);
    }

    @Test
    void deveAplicarFreteGratisParaOrdersAcimaDeMil() {
        Order Order = new Order(
                "Fernanda",
                List.of(
                        new Product("Celular", 1, 1500.0)
                ),
                0.0
        );

        double frete = service.calcularFrete(Order);

        assertEquals(0.0, frete);
    }

    @Test
    void deveCobrarFreteParaOrdersAteMil() {
        Order Order = new Order(
                "Bruno",
                List.of(
                        new Product("Fone", 1, 200.0)
                ),
                0.0
        );

        double frete = service.calcularFrete(Order);

        assertEquals(50.0, frete);
    }

    @Test
    void deveCalcularTotalComDesconto() {
        Order Order = new Order(
                "Juliana",
                List.of(
                        new Product("Mesa", 1, 500.0),
                        new Product("Luminária", 1, 100.0)
                ),
                50.0
        );

        double totalComDesconto = service.calulateTotalWithDiscount(Order);

        assertEquals(580.0, totalComDesconto);
    }

    @Test
    void deveLancarExcecaoQuandoDescontoForMaiorQueTotal() {
        Order Order = new Order(
                "Pedro",
                List.of(
                        new Product("Caneta", 1, 10.0)
                ),
                20.0
        );

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.calulateTotalWithDiscount(Order)
        );

        assertEquals("O desconto não pode ser maior que o total do Order.", exception.getMessage());
    }
}