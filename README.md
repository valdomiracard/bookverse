
# 📚 Bookverse CLI

Bookverse é um projeto desenvolvido em Java 21 com Spring Boot, focado em gerenciamento e importação de livros e autores, integrando com a API pública Gutendex.
O projeto conta com uma interface de linha de comando (CLI) para interação direta no terminal e um backend estruturado com serviços, repositórios e DTOs.

## 🛠 Tecnologias e Dependências

Java 21

Spring Boot

Spring Data JPA

PostgreSQL 17

Jackson (para mapeamento JSON)

HttpClient (para consumir API Gutendex)

Maven (gerenciamento de dependências)

## ⚙️ Estrutura do Projeto
bookverse/
├── src/main/java/com/alura/bookverse
│    ├── BookverseApplication.java          
│    ├── cli/
│    │    └── MenuCLI.java                   
│    ├── client/
│    │    └── GutendexClient.java            
│    ├── controller/                         
│    ├── dto/                               
│    ├── model/                              
│    ├── repository/                         
│    └── service/                            
└── pom.xml                                  

## 💾 Banco de Dados

O projeto utiliza PostgreSQL.

Exemplo de configuração no application.properties:

spring.datasource.url=jdbc:postgresql://localhost/bookverse
spring.datasource.username=postgres
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


O banco Bookverse deve ser criado previamente.

O Spring Boot se encarrega de criar tabelas automaticamente usando JPA.

## 🚀 Executando o Projeto

Clone o repositório:

git clone <URL_DO_REPOSITORIO>


Configure o PostgreSQL e atualize application.properties com seu usuário e senha.

Compile e execute:

mvn clean install
mvn spring-boot:run


O menu CLI será exibido no terminal:

==== BookVerse CLI ====
1 - Buscar & importar livro por título (Gutendex)
2 - Listar todos os livros
3 - Listar autores
4 - Listar autores vivos em um ano
5 - Contar livros por idioma (ISO 639-1)
0 - Sair

## 📚 Funcionalidades da CLI

Buscar livros pelo título e importar diretamente da API Gutendex.

Listar todos os livros cadastrados, mostrando título, idioma, downloads e autores.

Listar todos os autores.

Listar autores vivos em um ano específico.

Contar livros por idioma (ISO 639-1).

## 💡 Observações

O projeto utiliza Lazy Loading para coleções de autores em Livro, e a exibição na CLI está 
protegida com @Transactional para evitar erros de inicialização preguiçosa.

DTOs (LivroDTO e AutorDTO) são usados para mapear apenas os campos necessários para a CLI ou API.

## 📖 Futuras Melhorias

Criar endpoints REST completos para API externa.

Implementar paginação e filtros na listagem de livros e autores.

Adicionar autenticação e controle de usuários.

## 👩‍💻 Sobre a Desenvolvedora

Nome: Valdomira Cardoso

Formação: Desenvolvedora em formação

Perfil LinkedIn:www.linkedin.com/in/valdomiracardoso
GitHub: https://github.com/valdomiracard

Este projeto faz parte do portfólio de estudos de Valdomira, demonstrando integração com APIs externas, Spring Boot,
JPA e desenvolvimento de CLI em Java.