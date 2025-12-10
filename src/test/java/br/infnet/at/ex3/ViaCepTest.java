package br.infnet.at.ex3;

import io.restassured.RestAssured;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class ViaCepTest {

    @Test
    @DisplayName("Consulta Endereço Válido (Caminho Feliz)")
    void consultaEnderecoValido() {
        given()
                .baseUri("https://viacep.com.br/ws/")
                .when()
                .get("SP/Sao Paulo/Avenida Paulista/json/")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0)) // Deve retornar uma lista de CEPs
                .body("[0].logradouro", containsString("Paulista"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"00000000", "99999999"})
    @DisplayName("Consulta CEP Inexistente (Formato válido, mas não existe)")
    void consultaCepInexistente(String cep) {
        // Ação: Faz a requisição e extrai como Objeto genérico
        Object erroValue = given()
                .baseUri("https://viacep.com.br/ws/")
                .when()
                .get(cep + "/json/")
                .then()
                .statusCode(200)
                .extract()
                .path("erro"); // Não forçamos o tipo aqui

        // Tratamento Seguro:
        // Convertemos para String ("true") e depois parseamos para boolean.
        // Isso funciona tanto se a API retornar um boolean (true) quanto uma string ("true").
        boolean isErro = Boolean.parseBoolean(String.valueOf(erroValue));

        org.junit.jupiter.api.Assertions.assertTrue(isErro, "O campo 'erro' deveria ser true para CEP inexistente.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"123", "ABCDE", "123456789"}) // Tamanhos e formatos inválidos
    @DisplayName("Consulta Formato Inválido (Bad Request)")
    void consultaFormatoInvalido(String cep) {
        given()
                .baseUri("https://viacep.com.br/ws/")
                .when()
                .get(cep + "/json/")
                .then()
                .statusCode(400); // Bad Request
    }
}