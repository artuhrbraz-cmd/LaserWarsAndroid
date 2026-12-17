# Laser Wars AR — Web Edition

Jogo experimental de laser tag para navegador mobile. A versão web não exige APK e deve ser aberta por HTTPS.

## Recursos implementados
- Criação e entrada em salas por código/link.
- Supabase Realtime: Presence para participantes e Broadcast para eventos da partida.
- O anfitrião inicia a rodada com pelo menos dois jogadores presentes.
- Câmera traseira, orientação do aparelho e mira manual por arraste.
- Detecção de pose corporal no navegador com TensorFlow.js + MoveNet MultiPose.
- Estimativa de região corporal próxima ao centro da mira.
- Três armas com cadências diferentes, munição, disparo contínuo e recarga.
- Dano progressivo, feedback visual/sonoro, vibração opcional e renascimento.
- Inventário inicial e configurações locais.

## Revisão técnica desta versão
- Corrigidos dois caracteres de quebra de linha literais que invalidavam o JavaScript inteiro.
- O anfitrião só envia o evento de início depois que a câmera abre com sucesso e confirma que ainda há dois jogadores.
- Se a câmera falhar, as faixas de mídia são encerradas e o erro é apresentado.
- O detector corporal existente é reutilizado após renascimento, evitando criar instâncias repetidas.
- Ao sair da sala, timers, disparo, câmera, detector e dados da rodada são limpos.
- O indicador de conexão volta para OFFLINE ao sair, em vez de mostrar ONLINE sem uma sala conectada.

## Identificação visual por cor (protótipo)
- Ao entrar na sala, cada jogador escolhe uma cor da roupa entre vermelho, azul, verde, amarelo, roxo e laranja.
- A cor é compartilhada pela presença do jogador e a câmera analisa localmente uma região estimada do tronco das pessoas detectadas pelo MoveNet.
- A associação visual não depende de GPS ou bússola. O processamento é local e não envia imagens ao Supabase.
- Para melhores resultados, use uma peça ou faixa grande, lisa e bem iluminada na cor escolhida. Cada participante deve usar uma cor diferente. Estampas, iluminação, distância, oclusão e cores parecidas podem causar falhas.
- A seleção é uma configuração declarada pelo jogador; o jogo não verifica automaticamente se a roupa realmente tem aquela cor.

## Limitações que ainda precisam ser resolvidas para uma versão confiável
- MoveNet estima articulações e pose; não identifica a identidade de uma pessoa filmada.
- A associação da pessoa na câmera a um jogador conectado é uma estimativa baseada em GPS e direção da bússola. Exige GPS com precisão razoável e pode falhar em ambientes internos, locais próximos ou aparelhos sem bússola confiável.
- O jogo não usa marcador visual individual, âncoras espaciais compartilhadas nem oclusão 3D.
- A validação de acertos ocorre nos navegadores por mensagens Realtime; não existe servidor autoritativo anti-trapaça.
- O modelo de visão é baixado de CDN e depende de internet, memória e desempenho do aparelho.
- A câmera, sensores, permissões, áudio e sincronização multiplayer precisam ser testados em pelo menos dois celulares reais. Uma validação estática do JavaScript não substitui esse teste.

## Publicação e segurança
- Servir o site por HTTPS.
- A chave Supabase publishable pode estar no cliente; nunca inserir a chave service_role ou outros segredos no HTML.
- Esta versão é um protótipo jogável em evolução, não uma implementação de AR espacial precisa ou de competição com anti-trapaça.
