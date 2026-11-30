# Hat Trick — LP2 (versão simples)
Java 17, Maven, Spring Boot e MySQL, seguindo a Agenda.
1. Importe como projeto Maven. Execute criar_banco.sql no MySQL e preencha a senha em application.properties.
2. Execute HatTrickApplication. Não execute a Agenda simultaneamente na porta 8081.
3. Importe HatTrick_Insomnia.json. Cadastre modalidade, campeonato, equipe e jogador nessa ordem. Ajuste os IDs de acordo com os GETs. Teste PUT e GET; exclua na ordem inversa para respeitar as chaves estrangeiras.
4. POST e PUT retornam 200 sem corpo; GET retorna página; DELETE retorna 200 sem corpo.
Validações: NotBlank, NotNull e Past (nascimento). Alterações são parciais; não há tratamento personalizado de erros ou validação de ordem de datas. IDs relacionados devem existir.
Únicas anotações Java novas em relação à Agenda: ManyToOne e JoinColumn, necessárias para os relacionamentos JPA. A exclusão é definitiva, como no controller atualizado da Agenda; findAll lista todos.
Não compilado nem executado neste ambiente. Testar no Eclipse/STS e MySQL.
