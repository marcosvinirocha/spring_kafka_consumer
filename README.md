# Spring Kafka Consumer

Projeto demonstrativo de um consumidor Kafka desenvolvido com Spring Boot. Este projeto exemplifica como configurar e consumir mensagens de um tópico Kafka em uma aplicação Spring Boot.

## Tecnologias Utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring for Apache Kafka
- Spring Web
- Lombok
- Maven

## Funcionalidades

- Consumo de mensagens de um tópico Kafka específico
- Configuração pronta para conexão com Kafka em localhost
- Serviço de exemplo para processamento de mensagens recebidas

## Pré-requisitos

- Java 21
- Apache Kafka (rodando localmente ou em um servidor acessível)
- Maven 3.6 ou superior

## Configuração

O projeto está configurado para se conectar a um servidor Kafka local na porta 9092. Veja as configurações principais em `application.properties`:

```properties
spring.application.name=spring_kafka_consumer
server.port=8082
spring.kafka.bootstrap-servers=localhost:9092
```

## Configuração do Kafka

Para executar este projeto, você precisa ter um servidor Kafka em execução. Se estiver rodando localmente, siga os passos abaixo:

1. Faça o download do Apache Kafka em [kafka.apache.org](https://kafka.apache.org/downloads)
2. Siga as instruções de instalação do Kafka
3. Inicie o ZooKeeper e o Kafka Server
4. Crie o tópico necessário: `MY.TEST.TOPIC.1`

## Execução

### Localmente

Execute o comando Maven:

```bash
mvn spring-boot:run
```

### JAR executável

Construa e execute o JAR:

```bash
mvn clean package
java -jar target/spring_kafka_consumer-0.0.1-SNAPSHOT.jar
```

## Como Funciona

O projeto inclui um serviço (`SubService.java`) configurado para consumir mensagens do tópico `MY.TEST.TOPIC.1`:

```java
@Service
public class SubService {

    @KafkaListener(topics = "MY.TEST.TOPIC.1", groupId = "my-group-id")
    public void consume(String message) {
        System.out.println("SubService received message: " + message);
    }

}
```

Quando uma mensagem for enviada para o tópico `MY.TEST.TOPIC.1`, ela será automaticamente consumida pelo método `consume` e exibida no console.

## Estrutura do Projeto

```
src
├── main
│   ├── java
│   │   └── com.example.kafka.consumer.spring_kafka_consumer
│   │       ├── SpringKafkaConsumerApplication.java
│   │       └── service
│   │           └── SubService.java
│   └── resources
│       └── application.properties
└── test
```

## Testes

Para executar os testes:

```bash
mvn test
```

## Personalização

Você pode personalizar este projeto para consumir de diferentes tópicos Kafka modificando a anotação `@KafkaListener` em `SubService.java`:

```java
@KafkaListener(topics = "NOME_DO_NOVO_TOPICO", groupId = "novo-group-id")
```

## Autor

Marcos Vinicius

## Licença

Este projeto está licenciado sob os termos da licença MIT.