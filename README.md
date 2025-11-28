# Calculator (Hexagonal Architecture) — Spring Boot

Resumo
-----
Projeto simples de uma calculadora HTTP em Java com Spring Boot, organizado usando a arquitetura hexagonal (ports & adapters). O endpoint principal aceita uma expressão de soma como string (ex.: `"1+2+4"`) e retorna o resultado (`"7"`). O objetivo é manter o core de domínio isolado das camadas de I/O e facilitar testes e evolução.

Por que usar arquitetura hexagonal?
-----------------------------------
A arquitetura hexagonal (ports & adapters) separa o núcleo da aplicação (domínio e casos de uso) das entradas e saídas (REST, banco, fila, UI). Benefícios:
- Testabilidade: o domínio pode ser testado sem Spring e sem dependências externas.
- Substituição fácil de adaptadores: trocar REST por CLI, gRPC ou outro, sem tocar o core.
- Manutenção e evolução: regras de negócio ficam centralizadas, evitando acoplamento a frameworks.
- Código mais claro sobre responsabilidades (cada pacote tem uma responsabilidade bem definida).

Estrutura proposta (exemplo)
----------------------------
Pacotes/arquivos principais usados neste projeto:

- com.example.calculator
    - CalculatorApplication.java
        - Classe main do Spring Boot, inicializa o contexto.
- com.example.calculator.adapter.in.web
    - CalculatorController.java
        - Controller REST que recebe as requisições HTTP e chama o port (caso de uso).
    - dto/CalculationRequest.java
        - DTO do request (campo `expression`).
    - dto/CalculationResponse.java
        - DTO do response (campo `result`).
- com.example.calculator.application.port.in
    - CalculateUseCase.java
        - Interface (port) que define o contrato de entrada (caso de uso): `calculateExpression(String expression)`.
- com.example.calculator.application.service
    - CalculateService.java
        - Implementação do caso de uso; contém a lógica de parse da expressão e soma dos operandos usando BigDecimal.
- com.example.calculator.domain
    - (entidades/validações auxiliares caso necessário)
    - Ex.: classes e enums relacionadas ao modelo puro de domínio.

Papel de cada separação
-----------------------
- Adapter (in): transforma entrada externa (JSON/HTTP) em chamadas para os ports. Não contém lógica de negócio.
- Port (in): interface que descreve o que o sistema faz (casos de uso). É independente de frameworks.
- Service (implementação do port): contém a lógica do caso de uso. Usa apenas classes de domínio e bibliotecas da JDK quando possível.
- Domain: regras de negócio essenciais e tipos (BigDecimal, validações, erros específicos).
- Adapter (out) — opcional: adaptadores para persistência, mensagens, métricas etc., implementando ports out.

Como rodar localmente
---------------------
Pré-requisitos:
- JDK instalado (recomendado: 17 ou 21 — escolha compatível com o `pom.xml`).
- Maven (>= 3.6.x) configurado.
- Conexão com Maven Central (ou proxy/corporate registry configurado corretamente em `~/.m2/settings.xml`).

Passos:
1. Clone o repositório (ou coloque os arquivos do projeto).
2. Build:
    - mvn -U clean package
        - `-U` força atualização de dependências caso haja problema de cache.
3. Rodar com Maven:
    - mvn spring-boot:run
    - ou executar o JAR:
        - java -jar target/calculator-0.0.1-SNAPSHOT.jar

Exemplo (curl)
--------------
Requisição:
curl -X POST -H "Content-Type: application/json" \
-d '{"expression":"1+2+4"}' \
http://localhost:8080/api/calc

Resposta esperada:
{
"result": "7"
}

Erros comuns retornados:
- 400 Bad Request com body contendo mensagem quando expressão inválida (ex.: tokens vazios, operandos não numéricos).


Próximos passos / evolução do projeto
------------------------------------
- Validação e API:
    - Adicionar `@Valid` nos DTOs e mapeamento padronizado de erros (Problem Details / RFC 7807).
    - Adicionar OpenAPI (springdoc) para documentação automática da API.
- Suporte a mais operadores:
    - Implementar parser para subtração, multiplicação, divisão, precedência e parênteses (ou usar uma biblioteca como exp4j / mXparser).
- Testes:
    - Adicionar testes unitários (JUnit 5) para `CalculateService` cobrindo casos válidos, espaços, tokens inválidos e números grandes.
    - Testes de integração para o controller usando Spring Boot Test.
- Observabilidade:
    - Adicionar logs estruturados (Logback), métricas (Micrometer) e tracing se necessário.
- Persistência / Histórico:
    - Criar um port out (ex.: CalculationHistoryPort) e um adapter.out (JPA / JDBC) para guardar histórico de cálculos.
- Robustez:
    - Suporte a locales e formatos numéricos (vírgula), tratamento de overflow, limites de tamanho de expressão.
- Deploy:
    - Dockerfile e CI/CD (GitHub Actions / GitLab CI) para build e deploy automatizados.
