# Laser Wars — Web Edition

Browser-first multiplayer arena prototype. This folder is the web application; the Android wrapper at the repository root is not used by the web deployment.

## Run
Deploy this folder as a static site (Vercel root directory: `web`). The page loads the compressed game bundle in `game.gz.b64` using the browser's native gzip decompression support.

## Current features
- First-person 3D arena rendered with Three.js.
- Mobile touch movement pad, touch-look, and hold-to-fire button.
- Keyboard/mouse controls on desktop.
- Rifle, pistol, shotgun, reload, automatic and repeated-burst fire modes.
- Grenades with gravity, bounce, explosion visuals, and area damage on the host.
- Health, damage flash, respawn, weapon inventory, training target.
- Peer-to-peer room creation and invite link using PeerJS.

## Multiplayer notes
One player creates a room and shares the invite link. The second player opens the link and taps **ENTRAR**. The room host currently coordinates hit and explosion damage. Peer-to-peer connectivity depends on browser/network NAT and WebRTC support; test with two separate devices and networks before treating multiplayer as production-ready.

## Important
This is an initial web rebuild and must be field-tested on multiple devices. The body-pose / real-world camera tracking concept from the earlier prototype is not implemented in this first web foundation yet.
