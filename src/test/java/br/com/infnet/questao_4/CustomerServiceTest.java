package br.com.infnet.questao_4;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerServiceTest {

    private CustomerService service;

    @BeforeEach
    void setup() {
        service = new CustomerService();
    }

    //1.Teste de Cadastro com Idade Válida e Inválida
    @DisplayName("Deve falhar o registro para cliente com idade abaixo da idade minima permitida")
    @Test
    void deveFalharRegistroClienteComIdadeAbaixoLimite() {
        Customer customer = new Customer(1, "Daenerys", "daenerystar@gmail.com", 17, true);
        assertFalse(service.registerCustomer(customer));
    }

    @DisplayName("Deve concluir com sucesso o registro de cliente com idade minima permitida")
    @Test
    void deveRegistrarClienteComIdadeMinimaValida() {
        Customer customer = new Customer(2, "Ellie", "ellieW@gmail.com", 18, true);
        assertTrue(service.registerCustomer(customer));
    }

    @DisplayName("Deve concluir com sucesso o registro de cliente com idade máxima permitida")
    @Test
    void deveRegistrarClienteComIdadeMaximaValida() {
        Customer customer = new Customer(3, "Osmar", "osmarPao@gmail.com", 99, true);
        assertTrue(service.registerCustomer(customer));
    }

    @Test
    @DisplayName("Deve falhar o registro para cliente com idade acima da idade máxima permitida")
    void deveFalharRegistroClienteComIdadeAcimaLimite() {
        Customer customer = new Customer(4, "Geralt", "geraltR@gmail.com", 100, true);
        assertFalse(service.registerCustomer(customer));
    }

    //2.Teste de Atualização de Cliente Ativo e Inativo
    @DisplayName("Deve falhar a atualização do registro de cliente inativo")
    @Test
    void deveFalharAtualizacaoClienteInativo() {
        Customer customer = new Customer(5, "Edu", "novaEdu@gmail.com", 46, false);
        assertFalse(service.updateCustomer(customer, "Alan", "nextstagebb@gmail.com", 18));
    }

    @DisplayName("Deve atualizar com sucesso registro de cliente ativo")
    @Test
    void deveAtualizarRegistroClienteAtivo() {
        Customer customer = new Customer(5, "Simone", "simoneB@gmail.com", 46, true);
        assertTrue(service.updateCustomer(customer, "Maria Joaquina", "nextstagebb@gmail.com", 18));
    }

    //3.Teste de Exclusão de Cliente Ativo e Inativo

    //a e b
    @DisplayName("Deve falhar a exclusão de registro de cliente inativo")
    @Test
    void deveFalharExclusaoClienteInativo() {
        Customer customer = new Customer(5, "Alan", "nextstagebb@gmail.com", 18, false);
        assertFalse(service.deleteCustomer(customer));
    }

    @DisplayName("Deve excluir com sucesso cliente ativo")
    @Test
    void deveExcluirRegistroClienteAtivo() {
        Customer customer = new Customer(5, "Alan", "nextstagebb@gmail.com", 18, true);
        assertTrue(service.deleteCustomer(customer));
    }

    //c.
    @DisplayName("Deve registrar com sucesso cliente com email válido")
    @Test
    void deveRegistrarClienteComEmailValido() {
        Customer customer = new Customer(5, "Alan", "nextstagebb@gmail.com", 35, true);
        assertTrue(service.registerCustomer(customer));
    }

    @DisplayName("Deve falhar o registro de cliente com email inválido - sem @")
    @Test
    void deveFalharRegistroClienteComEmailInvalido_1() {
        Customer customer = new Customer(5, "Alan", "nextstagebbgmail.com", 35, true);
        assertFalse(service.registerCustomer(customer));
    }

    @DisplayName("Deve falhar o registro de cliente com email inválido - sem dominio")
    @Test
    void deveFalharRegistroClienteComEmailInvalido_2() {
        Customer customer = new Customer(5, "Alan", "nextstagebb@", 35, true);
        assertFalse(service.registerCustomer(customer));
    }

    //d.
    @DisplayName("Deve registrar com sucesso cliente com todos os campos válidos")
    @Test
    void deveRegistrarClienteValido() {
        Customer customer = new Customer(5, "Alan", "nextstagebb@gmail.com", 35, true);
        assertTrue(service.registerCustomer(customer));
    }

}
