# Laser Wars AR — Web Edition

Jogo original de laser tag em realidade aumentada experimental, feito para navegador mobile. Não requer APK nem instalação.

## Multiplayer online
- Salas por código com link compartilhável (?room=CODIGO).
- Supabase Realtime Broadcast para eventos e estados de partida.
- Supabase Presence para lista de jogadores online e anfitrião.
- O anfitrião inicia quando pelo menos dois jogadores estão conectados.
- Eventos de disparo, impacto, região atingida e eliminação.

## Jogo
- Câmera traseira como fundo da partida.
- Orientação do dispositivo para mira quando disponível; arraste na tela como alternativa manual.
- Modelo de visão computacional no navegador (TensorFlow.js + COCO-SSD) para detectar pessoas no enquadramento central da câmera.
- A detecção visual libera o disparo; a identificação do adversário conectado combina direção/bússola e GPS quando há mais de um oponente. Em sala com apenas um adversário, o alvo é associado ao único jogador conectado.
- Controles em tela cheia: disparo na lateral direita, recarga no canto inferior esquerdo e mira centralizada.
- Carregador de 30 disparos e recarga temporizada.
- GPS e bússola auxiliam a associar a pessoa detectada ao jogador online.
- Disparo contínuo enquanto o botão é pressionado.
- Dano progressivo com tela vermelha; recuperação gradual quando não recebe novos impactos; eliminação ao atingir 100%.
- Regiões de impacto estimadas pelo ângulo do disparo: cabeça, tronco e pernas.
- Interface horizontal, menu, inventário inicial e configurações persistidas localmente.

## Limitações técnicas conhecidas
Esta versão ainda não é AR espacial compartilhada com âncoras 3D. O MoveNet estima pontos do corpo, mas não faz reconhecimento facial nem identifica por si só qual jogador conectado é a pessoa filmada. A associação entre a pose no centro da câmera e o jogador online ainda depende de bússola/GPS; com vários adversários próximos ou sensores imprecisos, pode selecionar o jogador errado. O rastreamento corporal depende de iluminação, distância, enquadramento e desempenho do aparelho. As regiões do corpo são estimativas baseadas na inclinação do disparo, não rastreamento corporal. A câmera ainda não possui oclusão nem âncoras 3D compartilhadas. O modelo de visão é carregado pela internet e pode demorar em celulares modestos. É necessário validar a experiência em dois celulares reais; a alteração foi integrada ao código, mas não foi possível executar um teste físico nesta sessão.

## Publicação
O site deve ser servido por HTTPS. A chave Supabase usada no navegador é uma chave publishable; nunca inserir service_role ou segredos no cliente.
