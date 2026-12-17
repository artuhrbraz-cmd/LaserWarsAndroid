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


## Mapeamento de inimigos e validação de disparos

A versão atual tenta associar cada pose detectada pelo MoveNet a um jogador online usando a posição GPS e o rumo da câmera: a posição horizontal da pessoa na imagem é comparada ao rumo geográfico dos jogadores conectados. O disparo só é enviado quando existe um jogador correspondente mapeado na mira. O receptor valida novamente o identificador do alvo, a idade do disparo, a distância e o ângulo entre a posição do atirador e o alvo, além da precisão GPS informada pelos dois aparelhos. O intervalo de disparo agora acompanha a arma equipada (Pulse Rifle, Rapid Blaster ou Heavy Laser), e a munição esgotada interrompe o disparo contínuo.

**Limitações:** o mapeamento depende de GPS com precisão razoável e da bússola do aparelho; em ambientes internos, GPS impreciso pode impedir a identificação. MoveNet detecta poses, mas não reconhece identidade visual, rosto ou nome do jogador. Portanto, esta é uma associação geométrica entre pessoa na câmera e jogador online, não reconhecimento biométrico nem colisão 3D. Para partidas confiáveis em ambientes fechados ou com vários jogadores próximos, será necessário adicionar um marcador visual exclusivo por jogador (por exemplo, um código/placa visível no peito) e associá-lo ao ID da sala. A validação ainda ocorre nos clientes via Realtime Broadcast, não em um servidor autoritativo anti-trapaça.
