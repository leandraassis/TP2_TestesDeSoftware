package br.com.infnet.questao_3;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    private PaymentProcessor paymentProcessorMock;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        paymentProcessorMock = mock(PaymentProcessor.class);
        orderService = new OrderService(paymentProcessorMock);
    }

    @Test
    @DisplayName("Deve testar ProcessOrder para sucesso no pagamento e retornar pedido confirmado")
    void deveTestarProcessOrderPagamentoAprovado() {

        when(paymentProcessorMock.processPayment(100.0)).thenReturn(true);

        boolean resultado = orderService.processOrder(100.0);

        assertTrue(resultado);
        verify(paymentProcessorMock, times(1)).processPayment(100.0);
    }

    @Test
    @DisplayName("Deve testar ProcessOrder para fracasso no pagamento e retornar pagamento recusado")
    void deveTestarProcessOrderPagamentoRecusado() {
        when(paymentProcessorMock.processPayment(50.0)).thenReturn(false);

        boolean resultado = orderService.processOrder(50.0);

        assertFalse(resultado);
        verify(paymentProcessorMock, times(1)).processPayment(50.0);
    }
}
