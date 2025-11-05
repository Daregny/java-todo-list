# To-Do List em Java (Console)

Este projeto consiste em uma aplicação de console para gerenciamento de tarefas (To-Do List) desenvolvida em Java.  
Permite cadastrar, listar, buscar, marcar como concluída e remover tarefas diretamente pelo terminal.

Este projeto integra meus estudos no programa **ElasTech – Back-End (Ada)**, sendo parte da minha prática inicial com a linguagem Java e conceitos fundamentais de programação orientada a objetos.

---

## Funcionalidades

A aplicação oferece um menu interativo com as seguintes opções:

1. Cadastrar tarefa  
2. Listar tarefas pendentes  
3. Buscar tarefa por título  
4. Marcar tarefa como concluída  
5. Remover tarefa  
0. Sair  

Cada tarefa possui: título, descrição, data de entrega e status de conclusão.

---

## Tecnologias e Conceitos Utilizados

- Java (JDK 21+)
- Programação Orientada a Objetos (POO)
- Encapsulamento com atributos `private` e uso de getters/setters
- Classe `Tarefa` com construtor e sobrescrita de `toString()`
- Estrutura de repetição e controle de fluxo (`while`, `switch`)
- Manipulação de datas com `LocalDate`
- Entrada de dados com `Scanner`
- Armazenamento das tarefas em `List` (interface) com `ArrayList`

---

## Como Executar

### Pré-requisitos

- Java JDK 21 ou superior instalado  
- Terminal/Prompt de comando ou IDE como IntelliJ, VS Code ou Eclipse  

### Executando pela linha de comando

1. Clone ou baixe este repositório.
2. No terminal, acesse a pasta onde os arquivos `.java` estão salvos.
3. Compile:

```bash
javac Main.java Tarefa.java
