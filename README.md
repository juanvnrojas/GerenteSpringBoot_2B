````markdown
# GerenteSpringBoot_2B 🍃

> Projeto desenvolvido para a disciplina de **Programação 2 (2º Bimestre)** no **IFPE** (Campus Jaboatão dos Guararapes).

O objetivo principal deste repositório foi sair do desenvolvimento em console (Java puro) e migrar para uma aplicação Web estruturada, focando inicialmente no cadastro e gestão de Gerentes.

## 🎯 O que foi feito

Transformamos um sistema simples de terminal numa aplicação Web funcional utilizando **Spring Boot**. O foco não foi criar o sistema mais complexo do mundo, mas sim entender e aplicar na prática os seguintes conceitos:

* **Arquitetura MVC:** Separação clara entre a lógica de negócios (*Model*), as interfaces de usuário (*View*) e o controle de fluxo (*Controller*).
* **Injeção de Dependência:** Utilização do contêiner do Spring para gerenciar o ciclo de vida dos objetos, evitando instanciação manual.
* **Persistência Real:** Conexão da aplicação a um banco de dados **MySQL**, abandonando o uso de listas temporárias em memória.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 21
* **Framework:** Spring Boot 3 (Spring Web, Thymeleaf, Spring JDBC)
* **Banco de Dados:** MySQL
* **Gerenciador de Dependências:** Maven
* **Frontend:** HTML5 e CSS3 (Interface básica)

## 🚀 Como Rodar o Projeto

### 1. Banco de Dados
Certifique-se de que o MySQL está rodando na sua máquina. Execute o script abaixo no seu cliente MySQL (Workbench, DBeaver, ou terminal) para criar o banco e a tabela necessária:

```sql
CREATE DATABASE IF NOT EXISTS funcionarios;
USE funcionarios;

CREATE TABLE IF NOT EXISTS funcionario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo INT,
    nome VARCHAR(255),
    idade INT,
    email VARCHAR(255),
    cargo VARCHAR(50),
    salario DOUBLE,
    rua VARCHAR(255),
    cidade VARCHAR(255),
    bonus DOUBLE
);
````

### 2\. Configuração

Antes de rodar, verifique o arquivo `src/main/resources/application.properties`. Certifique-se de que as chaves `spring.datasource.username` e `spring.datasource.password` correspondem às credenciais do seu MySQL local.

### 3\. Execução

Abra o terminal na pasta raiz do projeto e execute o comando de acordo com seu sistema operacional:

**Windows:**

```cmd
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**

```bash
./mvnw spring-boot:run
```

### 4\. Acesso

Após a inicialização, abra o seu navegador e acesse:
🔗 **[http://localhost:8081/cadastro](https://www.google.com/search?q=http://localhost:8081/cadastro)**

-----

## 👨‍💻 Autores

  * **Juan Vila Nova** - [GitHub](https://www.google.com/search?q=https://github.com/juanvnrojas)
  * **João Guilherme** - [GitHub](https://www.google.com/search?q=https://github.com/Guilherme-lopes-F)
  * **Artur Tomé** - [GitHub](https://www.google.com/search?q=https://github.com/ArturTome)

-----

\<p align="center"\>
Instituto Federal de Pernambuco (IFPE) - Jaboatão dos Guararapes
\</p\>

```
