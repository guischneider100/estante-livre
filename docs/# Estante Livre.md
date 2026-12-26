# Estante Livre
### Sistema colaborativo de gerenciamento de bibliotecas comunitárias

## 1. Problema

A falta de um sistema centralizado para gerenciamento dos acervos de bibliotecas comunitárias dificulta a consulta digital de livros disponíveis, sua localização e o acompanhamento de suas movimentações.

Atualmente, usuários dependem de consultas presenciais ou de informações descentralizadas para descobrir se determinado título está disponível em uma biblioteca próxima.

A aplicação busca solucionar esse problema por meio de uma plataforma colaborativa que permite aos próprios leitores contribuir com a atualização dos acervos, mantendo os responsáveis pelas bibliotecas como agentes de validação e administração.

## 2. Público-alvo

- Leitores da comunidade que desejam localizar, retirar, devolver, transferir ou adquirir livros.
- Conselhos municipais e responsáveis pela manutenção e administração de bibliotecas comunitárias.

## 3. Ideia principal

O sistema será centralizado e colaborativo, permitindo que usuários localizem bibliotecas cadastradas, consultem seus acervos e realizem movimentações de livros.

O funcionamento será baseado na colaboração e honestidade dos usuários. Não haverá um sistema secundário de controle físico de entradas e saídas. As movimentações serão registradas digitalmente pelos próprios leitores.

Os responsáveis pelas bibliotecas terão acesso administrativo para acompanhar as movimentações e verificar periodicamente os livros cadastrados ou movimentados pelos usuários.

Livros recém-cadastrados, devolvidos ou transferidos poderão ficar disponíveis imediatamente, mesmo antes da validação administrativa. O sistema deverá informar claramente quando uma informação ainda não tiver sido confirmada.

### 3.1. Princípio de funcionamento

O sistema trabalhará com duas dimensões independentes:

- **Estado operacional:** representa a situação atual do livro, como disponível, retirado ou adquirido.
- **Estado de verificação:** representa se as informações ou movimentações foram confirmadas pelo responsável da unidade.

A ausência de verificação não impede a disponibilidade ou a realização de operações.

## 4. Conceitos fundamentais

### 4.1. Livro

Cada registro representa um exemplar físico único.

Mesmo que uma biblioteca possua várias cópias de um mesmo título, cada exemplar terá seu próprio registro, estado operacional e histórico de movimentações.

Um livro poderá:

- Pertencer ao acervo de uma biblioteca.
- Estar retirado por um usuário.
- Ser devolvido à biblioteca.
- Ser transferido para outra biblioteca.
- Ser adquirido definitivamente por um usuário.

Livros adquiridos permanecerão registrados no banco de dados para preservação do histórico, mas deixarão de fazer parte do acervo ativo.

### 4.2. Biblioteca

Representa uma unidade bibliotecária cadastrada no sistema, contendo suas informações, localização, identificação por QR Code e acervo digital.

### 4.3. Usuário

Representa uma pessoa cadastrada no sistema, podendo atuar como leitor ou assumir responsabilidades administrativas em uma ou mais bibliotecas.

### 4.4. Movimentação

Representa uma operação realizada sobre um livro, como retirada, devolução, transferência, aquisição ou cancelamento de retirada.

### 4.5. Verificação administrativa

Representa a confirmação ou rejeição de informações e movimentações realizadas pelos usuários.

### 4.6. Audit Log

Registro persistente de eventos importantes do sistema, preservando o histórico das operações e intervenções administrativas.

## 5. Funcionalidades

### 5.1. Listagem de bibliotecas

- Listar bibliotecas cadastradas no sistema.
- Utilizar a localização do usuário para encontrar unidades próximas.
- Utilizar raio inicial de busca de 5 km.
- Permitir que o usuário aumente o raio de pesquisa.
- Informar quando não houver bibliotecas cadastradas na região pesquisada.
- Caso o usuário não autorize o acesso à localização, informar que não foi possível realizar a busca por proximidade.

### 5.2. Listagem de livros por biblioteca

Apresentar os livros cadastrados em cada unidade, contendo:

- Título.
- Autor.
- Estado operacional.
- Estado de verificação.
- Indicação de disponibilidade.

Permitir:

- Pesquisa por título ou autor.
- Filtro por disponibilidade.
- Consulta dos livros retirados, transferidos ou adquiridos conforme as regras de exibição.

#### Regras de exibição

- Livros disponíveis devem aparecer normalmente.
- Livros retirados devem permanecer visíveis.
- Livros cadastrados e ainda não verificados devem permanecer visíveis.
- Livros devolvidos e ainda não verificados devem permanecer visíveis.
- Livros transferidos para outra unidade devem permanecer visíveis na unidade anterior por 2 dias, identificados como transferidos.
- Livros adquiridos devem permanecer visíveis na unidade anterior por 2 dias, identificados como adquiridos.
- Após esse período, os registros deixam de aparecer na listagem operacional da unidade anterior.
- Livros transferidos aparecem imediatamente na nova unidade.

Caso uma biblioteca não possua livros cadastrados, o sistema deverá informar isso ao usuário.

### 5.3. Cadastro de livros

Permitir que usuários adicionem novos exemplares físicos ao acervo de uma biblioteca.

Fluxo:

1. O usuário está fisicamente na biblioteca.
2. Realiza a leitura do QR Code da unidade.
3. O sistema valida sua presença por meio de uma sessão.
4. O usuário seleciona a opção de cadastro.
5. Informa título e autor.
6. O sistema registra o livro.
7. O livro aparece imediatamente no acervo.

Regras:

- O cadastro fica disponível imediatamente para todos os usuários.
- O livro recebe estado de verificação pendente.
- O sistema apresenta um alerta informando que o cadastro ainda não foi confirmado pelo responsável.
- O livro pode ser retirado mesmo sem verificação.
- O usuário que cadastrou o livro também pode retirá-lo.
- O responsável poderá aprovar ou rejeitar o cadastro.
- Caso o cadastro seja rejeitado, o livro será removido do catálogo.
- O evento de rejeição permanecerá registrado no Audit Log.

### 5.4. Retirada de livros

Permitir que usuários retirem livros disponíveis em uma biblioteca.

Fluxo:

1. O usuário está fisicamente na unidade.
2. Consulta o acervo.
3. Seleciona um livro disponível.
4. Realiza a leitura do QR Code da biblioteca.
5. O sistema valida a sessão presencial.
6. O usuário confirma a retirada.
7. O livro passa para o estado retirado.
8. O livro aparece na lista de retirados do usuário.

Regras:

- Não haverá limite de retiradas simultâneas por usuário.
- Não haverá prazo obrigatório para devolução.
- Não haverá multas por atraso.
- Livros não verificados também poderão ser retirados.
- O usuário poderá retirar livros que ele próprio cadastrou.
- Um livro só poderá ser retirado por um usuário por vez.
- Caso dois usuários tentem retirar o mesmo exemplar simultaneamente, somente uma operação poderá ser concluída.
- O sistema deverá informar quando o livro já não estiver disponível.

### 5.5. Devolução de livros

Permitir que usuários devolvam livros retirados em seu nome.

Fluxo:

1. O usuário seleciona um livro em sua lista de retirados.
2. Está fisicamente na biblioteca de destino.
3. Realiza a leitura do QR Code da unidade.
4. O sistema valida a sessão presencial.
5. O usuário confirma a devolução.
6. O livro retorna ao acervo da biblioteca.
7. O livro fica imediatamente disponível.

Regras:

- A devolução exige presença física na unidade de destino.
- O livro recebe estado de verificação pendente.
- A disponibilidade não depende da aprovação administrativa.
- A devolução deve ser registrada no Audit Log.

### 5.6. Transferência de livros

Permitir que usuários transfiram livros retirados para outra biblioteca cadastrada.

Fluxo:

1. O usuário seleciona um livro em sua lista de retirados.
2. Escolhe a opção de transferência.
3. Seleciona a biblioteca de destino.
4. Está fisicamente na unidade de destino.
5. Realiza a leitura do QR Code dessa unidade.
6. O sistema valida a sessão presencial.
7. Confirma a transferência.

Regras:

- O livro deixa imediatamente a lista de retirados do usuário.
- O livro passa a constar na nova unidade.
- O livro fica imediatamente disponível para outros usuários.
- A transferência recebe estado de verificação pendente.
- O responsável pela unidade de destino deverá confirmar posteriormente a movimentação.
- A unidade anterior mantém o registro visível por 2 dias, com estado transferido.
- O prazo de 2 dias começa no momento da operação, independentemente da aprovação.
- A transferência deverá ser registrada no Audit Log.

### 5.7. Aquisição de livros

Permitir que usuários adquiram definitivamente livros que estejam retirados em seu nome.

Fluxo:

1. O usuário acessa sua lista de livros retirados.
2. Seleciona o livro desejado.
3. Escolhe a opção de aquisição.
4. Confirma a operação.

Regras:

- Não exige leitura de QR Code.
- O livro precisa estar retirado pelo próprio usuário.
- O usuário que cadastrou o exemplar também poderá adquiri-lo, desde que esteja retirado em seu nome.
- A aquisição remove imediatamente o livro do acervo ativo.
- Não exige aprovação administrativa.
- O registro permanece no banco de dados.
- O livro permanece visível na unidade anterior por 2 dias, identificado como adquirido.
- O prazo começa no momento da operação.
- A aquisição deverá ser registrada no Audit Log.

### 5.8. Cancelamento de retirada

Permitir que o usuário cancele uma retirada realizada por engano.

Regras:

- O cancelamento poderá ser realizado enquanto o usuário ainda estiver na unidade.
- O livro retorna imediatamente ao estado disponível.
- A operação deverá ser registrada no Audit Log.
- Caso o usuário já tenha saído da unidade com o livro, deverá realizar uma devolução normal mediante QR Code.

## 6. Sessão presencial por QR Code

Para operações que exigem comprovação de presença física, o sistema utilizará QR Codes exclusivos para cada biblioteca.

Ao realizar a leitura, o sistema criará uma sessão presencial vinculada ao usuário e à unidade.

### Regras da sessão

- Duração de 15 minutos.
- Vinculada a um único usuário.
- Vinculada a uma única biblioteca.
- Permite múltiplas operações durante sua validade.
- Pode ser utilizada para retirar vários livros.
- Pode ser utilizada para cadastrar vários livros.
- Pode ser utilizada para devolver livros.
- Pode ser utilizada para transferir livros para aquela unidade.
- Após expirar, será necessária uma nova leitura do QR Code.

A sessão deverá ser validada pelo backend antes de autorizar cada operação presencial.

A aquisição não utiliza essa sessão.

## 7. Administração das bibliotecas

Os responsáveis pelas unidades terão acesso a um sistema administrativo para gerenciar seus respectivos acervos.

### 7.1. Master Control

O responsável pela biblioteca terá autonomia administrativa sobre sua unidade.

Permissões:

- Consultar o acervo completo.
- Aprovar cadastros.
- Rejeitar cadastros.
- Aprovar movimentações pendentes.
- Corrigir títulos e autores.
- Atualizar informações dos livros.
- Corrigir estados operacionais em situações excepcionais.
- Consultar movimentações.
- Consultar o histórico de auditoria da unidade.
- Gerenciar pendências administrativas.

Toda intervenção administrativa relevante deverá gerar um registro no Audit Log.

### 7.2. Validação semanal

Os responsáveis deverão realizar verificações periódicas, com frequência semanal, sobre:

- Novos livros cadastrados.
- Livros devolvidos.
- Livros transferidos para a unidade.
- Informações inconsistentes.
- Movimentações pendentes de confirmação.

A validação administrativa não deverá bloquear a disponibilidade operacional dos livros.

### 7.3. Rejeição de cadastros

Quando um responsável identificar um cadastro falso ou incorreto que não possa ser corrigido, poderá rejeitá-lo.

Regras:

- O livro será removido do catálogo.
- O evento de rejeição será registrado no Audit Log.
- O histórico da rejeição deverá permanecer disponível mesmo após a remoção do livro.

## 8. Hierarquia de usuários e permissões

O sistema terá três níveis principais de acesso.

### 8.1. ADMIN — Conselho municipal

Responsável pela administração global do sistema.

Permissões:

- Cadastrar e gerenciar bibliotecas.
- Designar responsáveis pelas unidades.
- Gerenciar usuários e permissões administrativas.
- Consultar todos os acervos.
- Consultar todos os Audit Logs.
- Realizar intervenções administrativas excepcionais.

### 8.2. MANAGER — Responsável pela unidade

Responsável pela administração de uma ou mais bibliotecas específicas.

Permissões:

- Gerenciar o acervo de suas unidades.
- Aprovar e rejeitar cadastros.
- Aprovar movimentações.
- Corrigir informações e estados.
- Consultar histórico e pendências administrativas.

Um MANAGER poderá administrar várias bibliotecas e também utilizar o sistema como leitor em outras unidades.

### 8.3. USER — Leitor

Usuário padrão do sistema.

Permissões:

- Consultar bibliotecas.
- Consultar livros.
- Cadastrar exemplares.
- Retirar livros.
- Devolver livros.
- Transferir livros.
- Adquirir livros retirados em seu nome.
- Consultar sua lista de retirados.

### 8.4. Regras de autorização

- Um usuário poderá acumular permissões de leitor e responsável.
- Um MANAGER só poderá administrar unidades às quais tenha sido designado.
- ADMIN terá acesso global.
- As permissões deverão ser verificadas pelo backend.
- Nenhum usuário poderá alterar suas próprias permissões administrativas sem autorização adequada.

## 9. Audit Log — Histórico de auditoria

A aplicação terá um sistema persistente de auditoria, responsável por registrar eventos importantes.

O Audit Log será separado do catálogo operacional e não poderá ser apagado por usuários ou administradores.

### Eventos registrados

- Criação de livro.
- Aprovação de livro.
- Rejeição de livro.
- Retirada.
- Cancelamento de retirada.
- Devolução.
- Transferência.
- Aquisição.
- Alterações administrativas relevantes.
- Correções de informações.
- Alterações excepcionais de estado.

### Informações registradas

- Identificador do evento.
- Tipo de evento.
- Livro relacionado, quando aplicável.
- Usuário responsável.
- Biblioteca relacionada, quando aplicável.
- Data e horário.
- Detalhes relevantes da operação.

O registro de auditoria deverá preservar as informações necessárias mesmo quando o livro relacionado for removido do catálogo.

O histórico será imutável para os usuários da aplicação, inclusive ADMIN.

## 10. MVP — Minimum Viable Product

O MVP terá como objetivo entregar o fluxo principal de gerenciamento colaborativo de bibliotecas comunitárias.

### Funcionalidades incluídas

- Cadastro e listagem de bibliotecas.
- Pesquisa de bibliotecas por localização e raio.
- Consulta do acervo de cada unidade.
- Pesquisa por título e autor.
- Cadastro de livros por usuários.
- Retirada de livros.
- Devolução de livros.
- Transferência entre unidades.
- Aquisição de livros.
- Sessões presenciais por QR Code.
- Administração dos acervos.
- Aprovação e rejeição de cadastros e movimentações.
- Hierarquia de usuários e permissões.
- Audit Log persistente.
- Lista de livros retirados por usuário.

### Fora do escopo inicial

Funcionalidades adicionais poderão ser avaliadas após a conclusão do MVP, como notificações avançadas, recomendações personalizadas, avaliações de livros e relatórios estatísticos.

## 11. Critérios técnicos e regras de consistência

- O backend deverá garantir que um livro não seja retirado simultaneamente por dois usuários.
- As movimentações deverão ser realizadas de maneira transacional.
- O estado operacional e o estado de verificação deverão ser independentes.
- O histórico de auditoria deverá sobreviver à exclusão de um livro do catálogo.
- O prazo de exibição de 2 dias deverá ser calculado a partir do momento da movimentação.
- As sessões presenciais deverão expirar automaticamente após 15 minutos.
- A autorização de operações deverá ser validada no backend.
- A aplicação deverá preservar a integridade dos relacionamentos e do histórico.

## 12. Princípios do projeto

1. **Colaboração:** os usuários contribuem diretamente para a manutenção dos acervos.
2. **Transparência:** informações não verificadas devem ser identificadas claramente.
3. **Simplicidade:** evitar processos burocráticos que dificultem a utilização.
4. **Confiabilidade:** preservar histórico e garantir consistência das movimentações.
5. **Responsabilidade:** os responsáveis pelas unidades possuem autonomia para administrar seus acervos.
6. **Integridade:** nenhuma operação deve resultar em estados inconsistentes.

---

**Livros livres. Comunidades conectadas.**