# Sistema de Gerenciamento de Doações

Este é um sistema de gerenciamento de doações desenvolvido em Spring Boot que se integra a um serviço de gerenciamento de doadores.

## Requisitos

- Java 21
- Maven
- MySQL
- Serviço de Doadores (Aluno A) em execução

## Configuração

1. **Banco de Dados**
   - Crie um banco de dados MySQL chamado `20252_progweb1_noite_feign_alunoB`
   - Atualize as credenciais no arquivo `application.properties` se necessário

2. **Configuração do Serviço de Doadores**
   - Certifique-se de que o serviço do Aluno A (Doador) esteja em execução
   - Atualize a URL do serviço no arquivo `application.properties`:
     ```
     doador.service.url=http://[IP_DO_ALUNO_A]:8080
     ```

## Executando o Projeto

1. **Compilar o projeto**
   ```bash
   mvn clean install
   ```

2. **Executar a aplicação**
   ```bash
   mvn spring-boot:run
   ```

   A aplicação estará disponível em: http://localhost:8081

## Endpoints

### Criar Doação
- **POST** `/api/doacoes`
  - Registra uma nova doação e o doador associado
  - Exemplo de corpo da requisição:
    ```json
    {
      "doador": {
        "nome": "João Silva",
        "email": "joao@example.com",
        "cpf": "123.456.789-00",
        "telefone": "(11) 99999-9999"
      },
      "valor": 100.50,
      "dataDoacao": "2025-10-30T10:00:00",
      "status": 1
    }
    ```

### Listar Doações por Doador
- **GET** `/api/doacoes/doador/{doadorId}`
  - Retorna todas as doações de um doador específico

## Documentação da API

A documentação da API está disponível através do Swagger UI em:
http://localhost:8081/swagger-ui.html

## Integração com o Serviço de Doadores

Este serviço se integra ao serviço de Doadores (Aluno A) para:
1. Registrar novos doadores ao criar uma doação
2. Recuperar informações de doadores quando necessário

Certifique-se de que o serviço de Doadores esteja em execução e acessível para o funcionamento correto deste serviço.
