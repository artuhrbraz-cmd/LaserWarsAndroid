# Laser Wars AR — protótipo web

Versão experimental original de laser tag no navegador. Não requer APK nem instalação.

## Como testar
Hospede os arquivos por HTTPS. O navegador solicitará câmera traseira, localização e sensores de movimento. Um jogador cria uma sala e compartilha o código; os demais entram pelo código.

## Mecânica experimental
- Câmera traseira como fundo em tempo real.
- Bússola/sensor de orientação para mirar.
- GPS para estimar direção e distância entre jogadores.
- Salas multiplayer via PeerJS/WebRTC.
- Alvos no HUD e disparo contínuo ao segurar o botão.
- Acerto experimental: até 40 metros e cone horizontal de 11 graus.

## Limitações conhecidas
Não é ainda um motor de AR espacial compartilhada. GPS pode errar dezenas de metros, especialmente em ambientes fechados, e bússolas variam entre aparelhos. Peer-to-peer pode falhar em algumas redes sem servidor TURN. Esta versão deve ser testada ao ar livre com dois celulares Android antes de evoluir. Não possui ainda ancoragem 3D, oclusão, granadas ou inventário.
