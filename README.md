# Sistema de Cadastro de Alunos

Aplicação web simples para gerenciamento de alunos, criada com Spring Boot e Thymeleaf.  
Projeto desenvolvido para prática de CRUD básico e integração com templates Thymeleaf.

## O que o sistema faz

- Visualizar lista de todos os alunos cadastrados  
- Adicionar novo aluno  
- Alterar dados de um aluno existente  
- Remover aluno do cadastro  
- Interface amigável com formulários e tabelas

## Tecnologias principais

- Java  
- Spring Boot  
- Spring MVC  
- Thymeleaf (templates HTML dinâmicos)  
- Maven  
- HTML + CSS básico

## Estrutura principal do projeto

src/main/java/com.biopark.tarefas  
├── controller     → recebe as requisições web  
├── model          → classe Aluno  
├── repository     → simulação de banco (em memória)  
└── service        → regras de negócio  

src/main/resources/templates/alunos  
├── lista.html     → exibe a tabela de alunos  
└── formulario.html → formulário de cadastro e edição  

## Como rodar o projeto (passo a passo)

1. Clone o repositório  
   git clone https://github.com/arthurberwanger/Atividade_04_alunos_ads.git

2. Acesse a pasta do projeto  
   cd <nome-da-pasta>

3. Compile o projeto (opcional, mas recomendado na primeira vez)  
   mvn clean install

4. Inicie a aplicação de uma das formas abaixo:  

   Opção 1 – via Maven (mais comum):  
   mvn spring-boot:run  

   Opção 2 – pela IDE:  
   Abra o projeto → execute a classe principal (geralmente chamada AlunosApplication.java ou similar)

5. Abra no navegador  
   http://localhost:8080/alunos

## Rotas / Endpoints disponíveis

GET    /alunos                → Mostra a lista de alunos  
GET    /alunos/novo           → Formulário de cadastro  
POST   /alunos/salvar         → Salva novo aluno ou alterações  
GET    /alunos/editar/{id}    → Carrega formulário para editar  
POST   /alunos/excluir/{id}   → Remove o aluno (normalmente via POST por segurança)

## Observações importantes

- Os dados são armazenados somente em memória (List ou Map)  
- Ao reiniciar a aplicação todos os cadastros são perdidos  
- Projeto ideal para aprender: controllers, formulários Thymeleaf, binding, validação básica e redirecionamentos

## Autor

Arthur Berwanger