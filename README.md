# Exercício 3 REST vs SOAP

## christopher willians - gu3054047

### 1. Principal Diferença

O **SOAP** é um protocolo rígido baseado em padrões estritos e obrigatoriamente utiliza XML. Já o **REST** é um estilo arquitetural flexível que utiliza os métodos nativos do HTTP (como GET e POST) e prefere o formato JSON por ser mais leve.

### 2. Cenários de Uso do SOAP

O SOAP ainda é o padrão em ambientes que exigem segurança máxima e transações complexas, como **sistemas bancários**, integração de sistemas legados em grandes empresas (ERPs) e serviços governamentais que exigem assinatura digital pesada.

### 3. Vantagens e Desvantagens do REST

- **Vantagens:** É muito mais leve, rápido e fácil de aprender. Por ser menos burocrático, funciona melhor em dispositivos móveis e aplicações web modernas.
    
- **Desvantagens:** Não possui padrões de segurança nativos tão robustos quanto o SOAP e não gerencia transações complexas (ACID) de forma automática.
    

### 4. WS-Security vs Segurança REST

O **WS-Security** é um padrão do SOAP que coloca a segurança dentro da própria mensagem (XML), permitindo criptografia e assinatura digital em nível de conteúdo. No **REST**, a segurança é feita geralmente na "estrada" por onde a informação passa (via **HTTPS**) e o controle de acesso é feito com tokens simples, como o **OAuth2**.

### 5. Modelo de Maturidade de Richardson

Este modelo mede o quão aderente aos princípios Web uma API é, indo do Nível 0 (uso básico) ao Nível 3 (uso avançado de links e estados). O **SOAP se encaixa no Nível 0**, pois usa o HTTP apenas como um túnel para enviar suas mensagens, normalmente concentrando todas as operações em um único endereço e usando apenas o método POST.


# Fotos dos Exercícios

### Adicionando Endereços no Postman
![Adicionar Endereços](fotos/add%20enderecos%20postman.png)

### Atualização Parcial
![Atualização Parcial](fotos/atualizacao%20parcial.png)

### Erro do Post
![Erro do Post](fotos/erro%20do%20post.png)

### GET no Postman
![GET Postman](fotos/get%20do%20postman.png)

### Listar Endereços
![Listar Endereços](fotos/listar%20enderecos.png)

### POST no Postman
![POST Postman](fotos/post%20do%20postman.png)