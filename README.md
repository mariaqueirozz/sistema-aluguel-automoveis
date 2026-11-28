# Sistema Web de Aluguel de Automóveis

Sistema web desenvolvido para gerenciar o aluguel de automóveis, permitindo o cadastro de clientes, agentes e veículos, a criação de pedidos de aluguel e a avaliação financeira das solicitações.

---

## 🚧 Status do Projeto

**Desenvolvimento concluído para a entrega acadêmica, com funcionalidades e limitações documentadas.**

---

## 📚 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
- [Instalação e Execução](#-instalação-e-execução)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Demonstração](#-demonstração)
- [Testes](#-testes)
- [Documentações Utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Agradecimentos](#-agradecimentos)

---

## 📝 Sobre o Projeto

O Sistema Web de Aluguel de Automóveis foi desenvolvido como trabalho acadêmico da disciplina de Desenvolvimento e Integração de Aplicações Web.

O objetivo é facilitar o gerenciamento de informações relacionadas ao aluguel de automóveis, reunindo em um único sistema os cadastros, pedidos e avaliações financeiras.

A aplicação permite que os dados sejam cadastrados, consultados, atualizados e excluídos, além de acompanhar o andamento dos pedidos de aluguel.

O projeto utiliza arquitetura MVC e banco de dados MongoDB para armazenar as informações.

---

## ✨ Funcionalidades Principais

### Clientes
- Cadastro de clientes.
- Consulta de clientes cadastrados.
- Edição de informações.
- Exclusão de clientes.
- Cadastro de até três vínculos empregatícios, com seus respectivos rendimentos.

### Agentes
- Cadastro de agentes.
- Identificação do tipo de agente: empresa ou banco.
- Consulta, edição e exclusão de agentes.

### Automóveis
- Cadastro de automóveis.
- Informações de marca, modelo, ano, placa e identificador.
- Identificação do tipo e do responsável pela propriedade do veículo.
- Consulta, edição e exclusão de automóveis.

### Pedidos de Aluguel
- Criação de pedidos de aluguel.
- Seleção de cliente e automóvel.
- Definição do período de aluguel.
- Consulta e edição de pedidos.
- Cancelamento de pedidos.
- Acompanhamento dos status das solicitações.

### Avaliação Financeira
- Consulta de pedidos pendentes de avaliação.
- Seleção do agente responsável.
- Aprovação ou reprovação de pedidos.
- Registro da data da análise e da justificativa.
- Atualização automática do status do pedido.

### Contratos de Crédito
- Cadastro de contratos de crédito.
- Seleção de pedidos aprovados.
- Seleção de agentes do tipo banco.
- Registro do valor financiado e do prazo.
- Atualização do pedido para o status de contrato em execução.

---

## 🛠 Tecnologias Utilizadas

### Back-end
- **Linguagem:** Java 21.
- **Framework:** Spring Boot 4.2.0.
- **Gerenciador de dependências:** Maven.
- **Persistência:** Spring Data MongoDB.
- **Validação:** Jakarta Validation.

### Front-end
- **HTML5:** estrutura das páginas.
- **CSS3:** estilização.
- **Thymeleaf:** integração das páginas HTML com o Spring Boot.

### Banco de Dados
- **MongoDB Atlas:** banco de dados não relacional utilizado para armazenar os dados da aplicação.

### Ferramentas
- Visual Studio Code.
- Git e GitHub.
- Draw.io para criação dos diagramas UML.
- Postman e navegador para verificações durante o desenvolvimento.

---

## 🏗 Arquitetura

O sistema foi desenvolvido utilizando o padrão arquitetural MVC (Model-View-Controller), organizando o código em camadas para facilitar a manutenção e a separação de responsabilidades.

### Organização das camadas

- **Model:** representa as entidades e os dados do sistema.
- **View:** contém as páginas HTML desenvolvidas com Thymeleaf.
- **Controller:** recebe as requisições e direciona as operações.
- **Service:** concentra as regras de negócio.
- **Repository:** realiza a comunicação com o MongoDB.

O fluxo principal ocorre quando o usuário acessa uma página, realiza uma operação e envia uma requisição. O Controller recebe essa requisição, o Service executa as regras necessárias e o Repository realiza as operações no banco de dados.

### Diagramas UML

Os diagramas foram desenvolvidos e organizados ao longo das três sprints, acompanhando a evolução do sistema.

**Sprint 1 – Modelagem inicial**

- Diagrama de Casos de Uso:
  - [Visualizar PNG](docs/uml/sprint-1/diagrama-casos-de-uso-sprint-1.png)
  - [Arquivo editável](docs/uml/sprint-1/diagrama-casos-de-uso-sprint-1.drawio)
- Diagrama de Classes:
  - [Visualizar PNG](docs/uml/sprint-1/diagrama-de-classes-sprint-1.png)
  - [Arquivo editável](docs/uml/sprint-1/diagrama-de-classes-sprint-1.drawio)
- Diagrama de Pacotes:
  - [Visualizar PNG](docs/uml/sprint-1/diagrama-pacotes-sprint-1.png)
  - [Arquivo editável](docs/uml/sprint-1/diagrama-pacotes-sprint-1.drawio)

**Sprint 2 – Arquitetura e implementação**

- Diagrama de Classes atualizado:
  - [Visualizar PNG](docs/uml/sprint-2/diagrama-de-classes-sprint-2.png)
  - [Arquivo editável](docs/uml/sprint-2/diagrama-de-classes-sprint-2.drawio)
- Diagrama de Componentes:
  - [Visualizar PNG](docs/uml/sprint-2/diagrama-componentes-sprint-2.png)
  - [Arquivo editável](docs/uml/sprint-2/diagrama-componentes-sprint-2.drawio)

**Sprint 3 – Versão final**

- Diagrama de Casos de Uso:
  - [Visualizar PNG](docs/uml/sprint-3/diagrama-casos-de-uso-sprint-3.png)
  - [Arquivo editável](docs/uml/sprint-3/diagrama-casos-de-uso-sprint-3.drawio)
- Diagrama de Classes:
  - [Visualizar PNG](docs/uml/sprint-3/diagrama-de-classes-sprint-3.png)
  - [Arquivo editável](docs/uml/sprint-3/diagrama-de-classes-sprint-3.drawio)
- Diagrama de Pacotes:
  - [Visualizar PNG](docs/uml/sprint-3/diagrama-pacotes-sprint-3.png)
  - [Arquivo editável](docs/uml/sprint-3/diagrama-pacotes-sprint-3.drawio)
- Diagrama de Componentes:
  - [Visualizar PNG](docs/uml/sprint-3/diagrama-componentes-sprint-3.png)
  - [Arquivo editável](docs/uml/sprint-3/diagrama-componentes-sprint-3.drawio)

Os arquivos editáveis e as imagens dos diagramas estão organizados na pasta `docs/uml`, separados por sprint.

---

## 🔧 Instalação e Execução

### Pré-requisitos

Para executar o projeto, é necessário ter instalado:

- Java JDK 21.
- Git.
- MongoDB Atlas ou uma instância MongoDB configurada.
- Visual Studio Code ou outra IDE compatível com Java.

### 1. Clonar o repositório

```bash
git clone https://github.com/mariaqueirozz/sistema-aluguel-automoveis.git
```

Acesse a pasta do projeto:

```bash
cd sistema-aluguel-automoveis
```

### 2. Configurar a variável de ambiente

O projeto utiliza a variável `MONGODB_URI` para realizar a conexão com o MongoDB Atlas.

No PowerShell, configure a variável com a sua própria URI de conexão:

```powershell
$env:MONGODB_URI="SUA_URI_DE_CONEXAO_DO_MONGODB"
```

A URI deve conter as informações de conexão do seu banco de dados. Não compartilhe sua senha nem publique essa informação no GitHub.

### 3. Executar a aplicação

Na pasta principal do projeto, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Aguarde a inicialização do Spring Boot.

### 4. Acessar o sistema

Abra o navegador e acesse:

```text
http://localhost:8080
```

A aplicação estará disponível localmente.

---

## 🗃 Dados de Exemplo

O sistema utiliza o MongoDB Atlas para armazenar os dados cadastrados.

Para popular o banco de dados pela própria aplicação, siga esta sequência:

1. Acesse a página inicial do sistema.
2. Cadastre um cliente em `/clientes`.
3. Cadastre um agente em `/agentes`, escolhendo o tipo Empresa ou Banco.
4. Cadastre um automóvel em `/automoveis`.
5. Acesse `/pedidos` e crie um pedido de aluguel.
6. Acesse `/avaliacoes/pendentes` para realizar a avaliação financeira do pedido.
7. Caso o pedido seja aprovado, acesse `/contratos/novo` para cadastrar um contrato de crédito, selecionando um agente do tipo Banco.

Os dados cadastrados são armazenados nas coleções correspondentes do MongoDB Atlas.

---

## 📂 Estrutura de Pastas

```text
sistema-aluguel-automoveis/
│
├── docs/
│   ├── historias-usuario/
│   └── uml/
│       ├── sprint-1/
│       └── sprint-2/
│
├── src/
│   ├── main/
│   │   ├── java/br/com/aluguel/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 🎥 Demonstração

A seguir estão algumas capturas de tela das funcionalidades desenvolvidas no sistema.

### Página inicial

![Página inicial](docs/evidencias/inicio.png)

### Clientes

![Lista de clientes](docs/evidencias/clientes.png)

### Agentes

![Lista de agentes](docs/evidencias/agentes.png)

### Automóveis

![Lista de automóveis](docs/evidencias/automoveis.png)

### Pedidos de aluguel

![Lista de pedidos](docs/evidencias/pedidos.png)

### Pedidos pendentes

![Pedidos pendentes](docs/evidencias/pedidos-pendentes.png)

### Avaliações financeiras

![Lista de avaliações](docs/evidencias/avaliacoes.png)

### Contratos de crédito

![Lista de contratos](docs/evidencias/contratos.png)

---

## 🧪 Testes

Durante o desenvolvimento, foram realizados testes manuais utilizando o navegador e o banco de dados MongoDB Atlas.

Foram verificadas as seguintes operações:

- Cadastro, consulta, edição e exclusão de clientes.
- Cadastro, consulta, edição e exclusão de agentes.
- Cadastro, consulta, edição e exclusão de automóveis.
- Criação, edição e cancelamento de pedidos.
- Avaliação financeira com aprovação e reprovação.
- Atualização dos status dos pedidos.
- Cadastro de contratos de crédito vinculados a bancos e pedidos aprovados.
- Persistência dos dados no MongoDB Atlas.

### Limitações conhecidas

Algumas funcionalidades não foram implementadas completamente nesta versão:

- Não há sistema de login e autenticação de usuários.
- A separação de permissões entre clientes e agentes ainda não está implementada.
- A validação completa do vínculo entre o proprietário e o automóvel ainda pode ser aprimorada.
- Os contratos de crédito possuem cadastro e consulta, mas não possuem todas as operações de edição e exclusão.

Essas limitações foram identificadas durante o desenvolvimento e podem ser tratadas em versões futuras.

---

## 🔗 Documentações Utilizadas

- [Documentação oficial do Java](https://docs.oracle.com/en/java/)
- [Documentação oficial do Spring Boot](https://docs.spring.io/spring-boot/index.html)
- [Documentação do Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/)
- [Documentação oficial do MongoDB](https://www.mongodb.com/docs/)
- [Documentação do Thymeleaf](https://www.thymeleaf.org/documentation.html)
- [Documentação do Git](https://git-scm.com/doc)

---

## 👤 Autora

**Maria Luiza Queiroz**

- GitHub: [@mariaqueirozz](https://github.com/mariaqueirozz)
- Curso: Engenharia de Software – PUC Minas.

---

## 🙏 Agradecimentos

Agradeço ao professor João Paulo Aramuni pelos ensinamentos e orientações durante a disciplina, que contribuíram para o desenvolvimento deste projeto.

---

## 📄 Licença

Projeto desenvolvido para fins acadêmicos.