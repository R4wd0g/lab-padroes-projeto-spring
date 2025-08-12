# 🎯 Lab Padrões de Projeto com Spring Boot

Este projeto demonstra a implementação prática de **Padrões de Projeto (Design Patterns)** usando **Spring Boot**, **JPA/Hibernate** e **H2 Database**.

## 🏗️ Padrões Implementados

### 1. **Strategy Pattern** 🔄
- **Localização**: `src/main/java/one/digitalinnovation/gof/strategy/`
- **Descrição**: Permite alternar entre diferentes algoritmos de pagamento em tempo de execução
- **Implementações**:
  - `CartaoCreditoStrategy`: Processamento via cartão de crédito
  - `PixStrategy`: Processamento via PIX (mais rápido)
  - `BoletoStrategy`: Geração de boleto bancário
- **Contexto**: `PagamentoService` gerencia as estratégias

### 2. **Facade Pattern** 🎭
- **Localização**: `src/main/java/one/digitalinnovation/gof/facade/ProcessamentoPedidoFacade.java`
- **Descrição**: Simplifica operações complexas em uma única interface
- **Funcionalidade**: Processa um pedido completo (validação de cliente, criação do pedido, processamento de pagamento) em uma única operação

### 3. **Singleton Pattern** 🎯
- **Localização**: `src/main/java/one/digitalinnovation/gof/singleton/ConfiguracaoAplicacao.java`
- **Descrição**: Garante uma única instância para configurações globais
- **Implementação**: Utiliza o gerenciamento de beans do Spring (@Component)

## 🏛️ Arquitetura

```
src/main/java/one/digitalinnovation/gof/
├── controller/          # REST Controllers
├── demo/               # Demonstração automática dos padrões
├── facade/             # Implementação do Facade Pattern
├── model/              # Entidades JPA (Cliente, Pedido)
├── repository/         # Repositórios JPA
├── service/            # Camada de serviço
├── singleton/          # Implementação do Singleton Pattern
└── strategy/           # Implementação do Strategy Pattern
```

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+

### Executando a Aplicação

1. **Clone e navegue para o diretório:**
```bash
cd lab-padroes-projeto-spring
```

2. **Execute a aplicação:**
```bash
mvn spring-boot:run
```

3. **A aplicação estará disponível em:**
- **URL**: `http://localhost:8080`
- **Console H2**: `http://localhost:8080/h2-console`
  - **JDBC URL**: `jdbc:h2:mem:testdb`
  - **Username**: `sa`
  - **Password**: (deixar em branco)

## 📋 Demonstração Automática

Ao iniciar a aplicação, uma **demonstração automática** será executada no console, mostrando:
- ✅ Configurações do Singleton
- ✅ Diferentes estratégias de pagamento
- ✅ Processamento completo via Facade

## 🌐 API REST

### Endpoints Disponíveis:

#### 1. **Informações da Aplicação**
```http
GET /api/
```

#### 2. **Processar Pedido Completo (Facade)**
```http
POST /api/pedidos/processar
Content-Type: application/json

{
  "emailCliente": "joao@email.com",
  "descricao": "Produto XYZ",
  "valor": 100.50,
  "metodoPagamento": "pixStrategy"
}
```

#### 3. **Processar Pagamento (Strategy)**
```http
POST /api/pagamentos/processar
Content-Type: application/json

{
  "valor": 150.00,
  "estrategia": "cartaoCreditoStrategy"
}
```

#### 4. **Listar Estratégias Disponíveis**
```http
GET /api/pagamentos/estrategias
```

#### 5. **Obter Configurações (Singleton)**
```http
GET /api/configuracoes
```

#### 6. **Gerenciar Clientes**
```http
GET /api/clientes
POST /api/clientes
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao@email.com"
}
```

## 🎓 Conceitos Aprendidos

### 🔄 Strategy Pattern
- **Quando usar**: Quando você tem múltiplas formas de executar uma tarefa
- **Benefícios**: Facilita adição de novas estratégias sem modificar código existente
- **Exemplo real**: Sistemas de pagamento, algoritmos de ordenação

### 🎭 Facade Pattern
- **Quando usar**: Para simplificar interfaces complexas
- **Benefícios**: Reduz dependências e simplifica o uso de subsistemas
- **Exemplo real**: APIs que encapsulam múltiplas operações

### 🎯 Singleton Pattern
- **Quando usar**: Para recursos que devem ter uma única instância
- **Benefícios**: Controle de acesso global e economia de recursos
- **Exemplo real**: Configurações, cache, logging

### 🌱 Integração com Spring
- **Injeção de Dependência**: Facilita implementação dos padrões
- **Gerenciamento de Beans**: Spring garante singleton por padrão
- **Anotações**: Simplificam configuração e uso dos padrões

## 🛠️ Tecnologias Utilizadas

- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **H2 Database**
- **Java 17**
- **Maven**

## 📚 Referências

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns) - Gang of Four (GoF)
- [Spring Framework Documentation](https://spring.io/projects/spring-framework)
- [Digital Innovation One](https://digitalinnovation.one/)

---

### 🎉 Próximos Passos

Experimente:
1. Adicionar novas estratégias de pagamento
2. Implementar outros padrões como Observer ou Factory
3. Criar testes unitários para os padrões
4. Integrar com APIs externas reais de pagamento
