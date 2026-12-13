# 🔍 BlockName — Mod Fabric

> Affiche le nom, l'outil requis, la dureté, Silk Touch, Fortune et plus pour chaque bloc pointé.

[![Fabric](https://img.shields.io/badge/Mod%20Loader-Fabric-blue)](https://fabricmc.net/)
[![Minecraft](https://img.shields.io/badge/Minecraft-26.4-green)](https://minecraft.net)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)
[![Youtube](https://img.shields.io/badge/LeFilou2.0-Youtube-red)](https://www.youtube.com/@lefilou2.0?sub_confirmation=1)
[![site](https://img.shields.io/badge/mods%20(by%20me)-web-pink)](https://lefilou20contact-ai.github.io/Blockname_/)
[![soutenir](https://img.shields.io/badge/Soutenir-Paypal-orange)](https://www.paypal.com/paypalme/lefilou20yt?country.x=FR&locale.x=fr_FR)
[![modrinth](https://img.shields.io/badge/modrinth-download-aqua)](https://modrinth.com/mod/blockname)


---

## ✨ Fonctionnalités

- 🔎 **Mode Scan** — infos complètes du bloc ciblé en temps réel
- 🖥️ **Interface en verre** — thème clair/sombre, mode compact/large, animations
- 🐛 **Mode Debug** — ID, tags, loot table, propriétés du bloc
- ⚙️ **Config JSON** — `config/blockname.json`
- 🎛️ **ModMenu** — écran de configuration in-game
- ⚡ **Cache LRU** — zéro surcharge CPU
- 🎮 **Version cible** — Minecraft 26.4 avec Fabric

---

## 📦 Installation

### Via Modrinth / CurseForge
1. Télécharger le `.jar` depuis la page du mod
2. Le placer dans `mods/`
3. Lancer Minecraft 26.4 avec **Fabric Loader ≥ 0.20.1**, **Fabric API** et **Java 25**

### Via GitHub Codespaces (build depuis les sources)
```bash
# 1. Ouvrir ce repo dans Codespaces
# 2. Dans le terminal :
./gradlew build

# Le .jar compilé sera dans build/libs/
```

---

## ⌨️ Raccourcis

| Touche | Action |
|--------|--------|
| `F9`  | Activer / désactiver le Scan |
| `F10` | Activer / désactiver le Debug |

---

## ⚙️ Configuration

Fichier : `config/blockname.json` (créé automatiquement)

```json
{
  "scan": {
    "enabled": true,
    "show_tool_required": true,
    "show_silk_touch": true,
    "show_fortune": true,
    "multiplayer_disabled": true
  },
  "ui": {
    "theme": "dark",
    "mode": "large",
    "animations": true
  }
}
```

---

## 🔧 Compiler

```bash
./gradlew build
```

---

## 🤝 Dépendances

| Dépendance | Obligatoire |
|-----------|-------------|
| Java 25 | ✅ |
| Fabric Loader ≥ 0.20.1 | ✅ |
| Fabric API | ✅ |
| Mod Menu 22.0.0-rc.1 | ⭐ Facultatif |

---

## 📄 Licence

MIT — voir [LICENSE](LICENSE)
