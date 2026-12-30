# language: pt
Funcionalidade: Cadastro de categorias
  Como um usuário autenticado no sistema
  Eu quero cadastrar e gerenciar categorias
  Para organizar os registros corretamente

  Contexto:
    Dado que o usuário está autenticado no sistema
    E acessa a tela de categorias

  Cenário: Exibir erro ao tentar salvar categoria sem nome
    Quando preenche a descrição com "Descrição válida com mais de 10 caracteres"
    E clica em salvar categoria
    Então o sistema deve exibir o erro de nome "Nome da categoria é obrigatório"

  Cenário: Exibir erro ao tentar salvar categoria sem descrição
    Quando preenche o nome da categoria com "Categoria Teste"
    E clica em salvar categoria
    Então o sistema deve exibir o erro de descrição "Descrição é obrigatória"

  Cenário: Exibir erro ao informar nome com menos de 2 caracteres
    Quando preenche o nome da categoria com "A"
    E preenche a descrição com "Descrição válida com mais de 10 caracteres"
    E clica em salvar categoria
    Então o sistema deve exibir o erro de nome "Deve ter entre 2 e 50 caracteres"

  Cenário: Validar cadastro com descrição inferior a 10 caracteres
    Quando preenche o nome da categoria com "Categoria Teste"
    E preenche a descrição com "Curta"
    E clica em salvar categoria
    Então o sistema deve exibir o erro de descrição "Deve ter entre 10 e 200 caracteres"

  Cenário: Cadastrar categoria com sucesso
    Quando preenche o nome da categoria com um nome único
    E preenche a descrição com "Descrição válida com mais de 10 caracteres"
    E clica em salvar categoria
    Então o sistema deve exibir a mensagem de confirmação "Categoria cadastrada com sucesso!"


