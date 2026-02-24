# 🐫 Java Apache Camel Integrations

Este projeto demonstra a implementação de rotas de integração utilizando o **Apache Camel** com **Spring Boot**. O objetivo principal é automatizar o fluxo de processamento de arquivos, realizando a conversão de formatos de forma assíncrona.

## 🛠️ Tecnologias Utilizadas
* **Java 17+**
* **Apache Camel:** Orquestração de rotas e integração.
* **Spring Boot:** Framework base para a aplicação.
* **Maven:** Gerenciamento de dependências e build.

## 🔄 Fluxo de Integração
A rota principal (`MinhaPrimeiraRota.java`) implementa o seguinte padrão:
1.  **Consumo:** Monitora a pasta `dados/entrada` em busca de arquivos `.txt`.
2.  **Processamento:** Realiza o mapeamento dos dados para o modelo `MensagemJson.java`.
3.  **Entrega:** Grava o resultado convertido em formato `.json` na pasta `dados/saida`.

## 🚀 Como Executar
1. Certifique-se de ter o Maven instalado.
2. Execute o comando:
   ```bash
   mvn spring-boot:run