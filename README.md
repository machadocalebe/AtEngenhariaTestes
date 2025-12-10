# Relatório Técnico - AT Engenharia de Testes

## Exercício 1: Análise do Sistema de Cálculo de IMC

**Análise Exploratória:**
O código analisado (`CalculoIMC.java`) é um script simples em Java que roda no console.
1. **Falha Crítica:** Se o usuário digitar "0" para altura, o sistema lança uma exceção de divisão por zero ou retorna `Infinity`, sem tratamento amigável.
2. **Robustez:** Se o usuário digitar letras (ex: "70kg") no lugar de números, o programa quebra com `NumberFormatException`.
3. **Lógica:** A classificação "Obesidade Grau III" cobre tudo acima de 40, o que é correto, mas valores extremos (ex: peso 5000kg) são aceitos sem aviso.

**Especificação Funcional (Comportamento Esperado):**
* O sistema deve solicitar Peso (kg) e Altura (m).
* Deve validar se as entradas são numéricas positivas.
* Deve impedir altura = 0.
* Deve calcular `IMC = Peso / (Altura * Altura)`.
* Deve exibir a classificação conforme tabela da OMS.

**Casos de Teste (Partição de Equivalência e Valor Limite):**

| ID | Cenário | Entrada (Peso, Altura) | Resultado Esperado | Justificativa |
|---|---|---|---|---|
| CT01 | Peso/Altura Válidos | 70, 1.75 | IMC = 22.86 (Saudável) | Caso padrão (Happy Path). |
| CT02 | Limite Altura Zero | 70, 0 | Erro "Altura inválida" | Teste de robustez (divisão por zero). |
| CT03 | Limite Inferior Peso | 0.1, 1.70 | Cálculo realizado | Menor valor positivo possível. |
| CT04 | Entrada Alfanumérica | "70kg", 1.75 | Erro "Digite apenas números" | Validação de tipo de dado. |
| CT05 | Fronteira Classificação | 80, 1.78 (IMC ~25.2) | Sobrepeso | Teste de fronteira de regra de negócio. |

---