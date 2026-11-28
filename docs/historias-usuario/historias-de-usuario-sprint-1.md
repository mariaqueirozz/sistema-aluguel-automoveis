# HISTÓRIAS DE USUÁRIO
## Sistema Web de Aluguel de Automóveis

### 1. Introdução

As histórias de usuário descrevem as funcionalidades do sistema a partir das necessidades dos usuários. O sistema possui dois perfis principais: Cliente e Agente.

### 2. Histórias de Usuário — Cliente

**HU01 — Cadastro de cliente**

Como cliente, quero realizar meu cadastro no sistema para poder utilizar as funcionalidades disponíveis.

Critérios de aceitação:
- Informar nome, CPF, RG, endereço e profissão.
- Cadastrar até três vínculos empregatícios.
- Informar os rendimentos associados a cada empregador.
- Não permitir cadastro sem os dados obrigatórios.

**HU02 — Login**

Como cliente, quero realizar login para acessar minha conta com segurança.

Critérios de aceitação:
- Informar os dados de acesso.
- Permitir acesso somente a usuários cadastrados.
- Identificar o perfil do usuário.

**HU03 — Consultar dados pessoais**

Como cliente, quero consultar meus dados cadastrais para verificar minhas informações.

Critérios de aceitação:
- Exibir os dados do próprio cliente.
- Não permitir acesso aos dados privados de outros clientes.

**HU04 — Editar dados pessoais**

Como cliente, quero editar meus dados cadastrais para manter minhas informações atualizadas.

Critérios de aceitação:
- Permitir alteração dos dados pessoais.
- Permitir atualização dos vínculos empregatícios e rendimentos.
- Respeitar o limite de três vínculos.

**HU05 — Consultar automóveis**

Como cliente, quero consultar os automóveis disponíveis para conhecer as opções de aluguel.

Critérios de aceitação:
- Exibir marca, modelo, ano e identificação do veículo.
- Permitir visualizar as informações do automóvel.

**HU06 — Criar pedido de aluguel**

Como cliente, quero criar um pedido de aluguel para solicitar um automóvel por determinado período.

Critérios de aceitação:
- Selecionar um automóvel.
- Informar o período de aluguel.
- Registrar a data de criação.
- Criar o pedido com status inicial "Em análise".

**HU07 — Consultar pedidos**

Como cliente, quero consultar meus pedidos para acompanhar as solicitações realizadas.

Critérios de aceitação:
- Exibir somente os pedidos do próprio cliente.
- Mostrar informações do automóvel e período solicitado.
- Apresentar o status atualizado.

**HU08 — Editar pedido**

Como cliente, quero editar meus pedidos para corrigir informações antes da avaliação.

Critérios de aceitação:
- Permitir alteração dos próprios pedidos.
- Não permitir edição de pedidos cancelados.

**HU09 — Cancelar pedido**

Como cliente, quero cancelar um pedido para desistir de uma solicitação de aluguel.

Critérios de aceitação:
- Permitir cancelar somente os próprios pedidos.
- Atualizar o status para "Cancelado".
- Impedir que pedidos cancelados sejam aprovados ou colocados em execução.

### 3. Histórias de Usuário — Agente

**HU10 — Login do agente**

Como agente, quero realizar login para acessar as funcionalidades de análise financeira.

Critérios de aceitação:
- Permitir acesso somente a agentes cadastrados.
- Identificar se o agente representa uma empresa ou um banco.

**HU11 — Consultar pedidos pendentes**

Como agente, quero consultar os pedidos pendentes para identificar quais precisam de avaliação financeira.

Critérios de aceitação:
- Exibir pedidos com status "Em análise".
- Apresentar as informações necessárias para avaliação.

**HU12 — Consultar detalhes do pedido**

Como agente, quero consultar os detalhes de um pedido para analisar as informações do cliente e do automóvel.

Critérios de aceitação:
- Exibir os dados do cliente.
- Exibir os dados do automóvel.
- Exibir o período solicitado.
- Exibir os rendimentos informados pelo cliente.

**HU13 — Avaliar pedido**

Como agente, quero avaliar financeiramente um pedido para decidir se ele será aprovado ou reprovado.

Critérios de aceitação:
- Permitir selecionar aprovado ou reprovado.
- Registrar a data da análise.
- Identificar o agente responsável.
- Não permitir avaliar pedidos cancelados.

**HU14 — Registrar parecer e justificativa**

Como agente, quero registrar uma observação sobre a avaliação para justificar minha decisão.

Critérios de aceitação:
- Registrar uma justificativa para a avaliação.
- Associar a justificativa ao pedido.
- Manter o registro da avaliação realizada.

**HU15 — Atualizar status do pedido**

Como agente, quero que o status do pedido seja atualizado após a avaliação para que o cliente acompanhe o resultado.

Critérios de aceitação:
- Atualizar para "Aprovado" quando aprovado.
- Atualizar para "Reprovado" quando reprovado.
- Permitir que pedidos aprovados sejam posteriormente confirmados para execução do contrato.

### 4. Regras de negócio relacionadas

- Apenas usuários cadastrados podem acessar o sistema.
- Clientes podem gerenciar somente seus próprios pedidos.
- Clientes podem possuir no máximo três vínculos empregatícios.
- Somente agentes podem realizar avaliações financeiras.
- Toda avaliação deve identificar o agente responsável.
- Pedidos cancelados não podem ser aprovados ou colocados em execução.
- Contratos de crédito, quando existentes, devem estar associados a um banco responsável pela concessão.

### 5. Considerações finais

As histórias de usuário foram definidas com base nos requisitos do projeto e contemplam os dois perfis principais do sistema. Elas servirão como referência para a modelagem UML e para o desenvolvimento das funcionalidades nas próximas sprints.