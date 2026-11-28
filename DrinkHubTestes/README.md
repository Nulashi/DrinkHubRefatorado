# DrinkHubTestes - Projeto de testes JUnit (PI - Atividade 7)

Projeto Maven (abre direto no NetBeans) com testes unitarios JUnit 5 do DrinkHub.

## O que tem aqui
- `src/main/java/br/com/drinkhub/model`, `dao` e `service`: copia das classes do **DrinkHubRefatorado1**
  (sem as telas Swing), para os testes rodarem contra o mesmo codigo do sistema.
  - `dao/Conexao.java` foi ajustada: usuario e senha do MySQL agora vem das variaveis de ambiente
    `DRINKHUB_DB_USER` e `DRINKHUB_DB_PASSWORD`, e nao ficam mais escritos no codigo.
- `service/BebidaRegras.java` (**classe nova**): regras de negocio separadas da interface e do banco
  (margem de lucro, validade/alerta de vencimento e estoque).
- `src/test/java/br/com/drinkhub/service/`: 45 testes
  - `BebidaRegrasTest` (18), `BebidaServiceTest` (6), `ClienteServiceTest` (6),
    `FornecedorServiceTest` (6), `PedidoServiceTest` (5), `LoginServiceTest` (4)
- Nenhum teste abre conexao com o MySQL.

## Executar os testes no NetBeans
1. File -> Open Project -> pasta `DrinkHubTestes` (precisa de internet na primeira vez, para baixar o JUnit).
2. Botao direito no projeto -> **Test** (ou `Alt+F6`).
3. A aba **Test Results** mostra os testes aprovados. Tire um print dela.

## Versionar no GitHub (repositorio DrinkHubRefatorado)
1. Copie a pasta `DrinkHubTestes` para dentro da pasta local do repositorio
   (a pasta `DrinkHubRefatorado1 - Atividade 6 - PI 2`, que contem a pasta oculta `.git`).
2. Abra o Git Bash nessa pasta e rode:
   ```
   git status
   git add DrinkHubTestes
   git commit -m "Atividade 7: projeto de testes JUnit do DrinkHub"
   git push origin main
   ```
3. Evidencias (prints):
   - a pagina do repositorio no GitHub mostrando a pasta `DrinkHubTestes`;
   - a pagina do commit (aba Commits) com a mensagem acima;
   - o resultado de `git log --oneline` no terminal.
