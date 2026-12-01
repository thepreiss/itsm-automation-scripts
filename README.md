# Automação de Chamados ITSM (Java e Selenium)

Ferramenta desktop em Java criada para reduzir trabalho manual repetitivo na atualização em lote de chamados em sistemas de ITSM web.

## O problema que resolve

Na rotina de operações, atualizar dezenas ou centenas de chamados com as mesmas informações (status, agendamento, motivo e observações) exigia abrir ticket por ticket no navegador. Este utilitário lê uma lista de IDs em arquivo local e executa o preenchimento sequencial via Selenium WebDriver.

## Estrutura do código

- `src/view/CCAutomation.java`: interface Swing com seleção do fluxo de atualização e parâmetros do lote.
- `src/view/TicketList.java`: editor simples da lista de chamados (`./data/tickets.txt`).
- `src/controller/Authentication.java`: fluxo de login assistido (QR Code ou credenciais) no portal web.
- `src/controller/Macro.java`: rotinas de navegação entre frames e preenchimento de formulários via Selenium.
- `src/model/EdgeWEBDriver.java`: inicialização da sessão do Microsoft Edge WebDriver (`./drivers/edgedriver.exe`).

## Nota sobre sanitização

Esta é a versão pública sanitizada: URLs internas, rótulos corporativos e caminhos locais absolutos foram substituídos por valores genéricos de exemplo (`https://itsm.example.com`, `./data/`, `./drivers/`). Nenhuma credencial ou dado de chamado está incluído no repositório.
