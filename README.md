# Jogo da Velha - RMI + Spring Boot

## Como rodar

Abra 3 terminais.

### Terminal 1 - Servidor

```
cd velha-servidor
mvn spring-boot:run
```

### Terminal 2 - Cliente 1

```
cd velha-cliente
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081 --velha.nome=Ana"
```

### Terminal 3 - Cliente 2

```
cd velha-cliente
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8082 --velha.nome=Bruno"
```

## Abrir no navegador

- Jogador 1: http://localhost:8081
- Jogador 2: http://localhost:8082
