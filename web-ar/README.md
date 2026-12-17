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
- GPS para estimar distância e direção entre participantes.
- Disparo contínuo enquanto o botão é pressionado.
- Dano progressivo com tela vermelha; recuperação gradual quando não recebe novos impactos; eliminação ao atingir 100%.
- Regiões de impacto estimadas pelo ângulo do disparo: cabeça, tronco e pernas.
- Interface horizontal, menu, inventário inicial e configurações persistidas localmente.

## Limitações técnicas conhecidas
Esta versão ainda não é AR espacial compartilhada com âncoras 3D. A validação de tiros usa GPS e bússola, que podem apresentar erros relevantes, principalmente em ambientes fechados. As regiões do corpo são estimativas baseadas na inclinação do disparo, não rastreamento corporal por câmera. A câmera mostra o ambiente, mas não existe ainda oclusão/posicionamento 3D de efeitos. Deve ser testada com dois ou mais celulares reais, preferencialmente ao ar livre.

## Publicação
O site deve ser servido por HTTPS. A chave Supabase usada no navegador é uma chave publishable; nunca inserir service_role ou segredos no cliente.
