# Desafio Técnico - Contador de Palavras/Frases

Este projeto foi desenvolvido como parte do desafio técnico da Sillion. A ideia é simples: acessar uma página pública, extrair o texto e contar quantas vezes uma frase específica aparece, além de analisar cada palavra dessa frase separadamente.

## Tecnologias Utilizadas

* Java 17
* Maven
* Jsoup (para extrair e limpar o HTML)
* JUnit 5 (testes)
* Docker e Docker Compose

---

## Como Executar

O projeto pode ser executado localmente ou via Docker. Abaixo estão as duas formas.

### Opção 1: Docker Compose (recomendado)

Requer apenas o Docker instalado e aberto.

1. Abra o terminal na raiz do projeto.
2. Execute:

   ```bash
   docker compose run --rm contador-app
   ```
3. Informe a URL e a frase quando o programa solicitar.

### Opção 2: Execução Local com Maven

Caso prefira rodar diretamente na máquina:

1. Gere o arquivo .jar:

   ```bash
   mvn clean package
   ```
2. Execute:

   ```bash
   java -jar target/word-counter-1.0-SNAPSHOT.jar
   ```

---

## Estrutura do Projeto

O código foi organizado para ser simples de entender, testar e manter, seguindo o princípio de responsabilidade única:

* PageFetcher.java: cuida da parte de baixar o HTML usando Jsoup.
* TextAnalyzer.java: concentra toda a lógica de contagem, sem dependências de rede ou console.
* App.java: é o ponto de entrada da aplicacao, responsável por interagir com o usuário e coordenar as chamadas.

## Sobre a Lógica de Contagem

Palavras muito comuns, como "de", podem gerar diferenças na contagem dependendo da técnica usada.
Aqui foi adotada uma abordagem mais precisa, buscando a palavra isolada no texto. Isso evita falsos positivos, como quando a palavra aparece junto de vírgulas, pontos ou dentro de outras palavras.
Algumas variações de contagem também podem ocorrer porque páginas da Wikipedia mudam com frequência.

---

## Uso de Ferramentas de IA

O GitHub Copilot foi utilizado para auxiliar em partes repetitivas do desenvolvimento, como sugestões iniciais de testes e pequenas refatorações. Todo o código final foi revisado e ajustado manualmente para atender ao que o desafio pedia.

---

## Testes

Para rodar os testes unitários:

```bash
mvn test
```

