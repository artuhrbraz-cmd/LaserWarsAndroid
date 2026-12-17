# Guia de mídias do Laser Wars AR

Adicione os arquivos usando exatamente estes nomes e caminhos. Os caminhos são relativos a `web-ar/`.

## Fotos das armas (menu ARMAS)

Coloque imagens JPG, preferencialmente quadradas ou horizontais, com fundo transparente quando possível:

- `assets/images/weapons/assault-rifle.jpg` — Fuzil de Assalto
- `assets/images/weapons/shotgun.jpg` — Escopeta
- `assets/images/weapons/sniper-rifle.jpg` — Rifle de Precisão
- `assets/images/weapons/pistol.jpg` — Pistola

## Arma em primeira pessoa (durante a partida)

Use PNG com fundo transparente, mostrando apenas a arma, vista pelo jogador:

- `assets/images/weapons/first-person/assault-rifle.png`
- `assets/images/weapons/first-person/shotgun.png`
- `assets/images/weapons/first-person/sniper-rifle.png`
- `assets/images/weapons/first-person/pistol.png`

A imagem é exibida no canto inferior direito. Recomenda-se PNG transparente, paisagem, com a arma apontando para o centro da tela.

## Sons

Use MP3:

- `assets/audio/weapons/assault-rifle-shot.mp3`
- `assets/audio/weapons/shotgun-shot.mp3`
- `assets/audio/weapons/sniper-shot.mp3`
- `assets/audio/weapons/pistol-shot.mp3`
- `assets/audio/reload.mp3`

O volume do elemento de áudio é definido em 100%. O volume físico do celular continua dependendo do aparelho. Se algum arquivo de som ainda não existir ou não carregar, o jogo usa o efeito sonoro sintetizado como reserva.

## Imagem de apresentação / prévia do link

- `assets/images/share/cover.jpg`

Recomendação: JPG 1200 × 630 px (proporção 1.91:1), com o título LASER WARS AR e uma arte de laser tag. Essa imagem é usada pelas prévias de compartilhamento (Open Graph/Twitter).

## Importante

- Respeite letras minúsculas, hífens e extensões dos nomes.
- Não coloque arquivos de mídia na pasta raiz do repositório.
- Depois de enviar os arquivos, aguarde o deploy da Vercel. Alguns aplicativos de mensagem mantêm a prévia antiga em cache por um tempo.
- Não use músicas ou efeitos protegidos por direitos autorais sem licença. Prefira sons próprios ou licenciados para uso no jogo.
