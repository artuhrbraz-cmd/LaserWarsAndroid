# REAL FIRE CAM: APOCALYPSE

## Isolamento
- Esta funcionalidade será desenvolvida somente na branch `apocalypse-dev`.
- A branch `laser-wars-ar-web` e o endereço oficial da V1 não devem receber alterações durante o desenvolvimento.
- O modo Apocalypse terá arquivos, interface e lógica próprios; não editar `web-ar/index.html` para implementar o novo modo.
- Não conectar testes do Apocalypse às salas ou aos dados reais do multiplayer V1. Antes de qualquer teste online, preparar ambiente/backend de testes separado.

## Objetivo
Criar um modo de sobrevivência zumbi em realidade aumentada, usando o ambiente físico do jogador como cenário.

## Experiência prevista
1. **Defesa de posição:** jogador permanece em uma área segura, gira o celular e protege o ambiente.
2. **Exploração:** jogador caminha pelo ambiente mapeado, com limites e avisos para evitar caminhar olhando somente para a tela.
3. **Mapeamento assistido:** jogador identifica paredes e marca portas, janelas e possíveis pontos de entrada.
4. **Invasão:** inimigos surgem nos pontos de entrada mapeados e se aproximam por espaços plausíveis.
5. **Sobrevivência:** ondas, munição, vida, pontuação e dificuldade progressiva.

## Etapas de desenvolvimento
- [ ] Inspecionar a arquitetura atual sem alterar a V1.
- [ ] Criar uma aplicação/entrada independente em `apocalypse/`.
- [ ] Validar câmera, orientação, desempenho e compatibilidade no Android de teste.
- [ ] Criar protótipo de mapeamento assistido e marcadores de portas/janelas.
- [ ] Implementar primeiro o modo de defesa de posição.
- [ ] Implementar inimigo de teste e aparição em ponto de entrada.
- [ ] Adicionar ondas, HUD, vida, munição e pontuação.
- [ ] Implementar exploração com limites e avisos de segurança.
- [ ] Testar no aparelho e corrigir antes de qualquer integração.
- [ ] Integrar à versão oficial somente após aprovação explícita.

## Requisitos técnicos e limitações
- Não presumir que o navegador detecta automaticamente portas, janelas, profundidade ou oclusão real.
- Começar com mapeamento assistido pelo jogador.
- Validar se o navegador e o aparelho oferecem recursos suficientes para âncoras espaciais estáveis; se não, avaliar WebXR/ARCore ou uma versão Android nativa.
- Não simular precisão espacial que ainda não foi comprovada.
- Priorizar uma experiência que não incentive o jogador a caminhar olhando continuamente para o celular.

## Regra de integração
Nenhuma alteração desta branch será mesclada na branch oficial sem revisão, testes e aprovação explícita do responsável pelo projeto.
