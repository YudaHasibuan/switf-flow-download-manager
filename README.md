<p align="center">
  <img src="xdm-app/src/main/resources/images/xdm-logo-256.png" height="128" alt="SwiftFlow Manager logo"/>
</p>

<h1 align="center">SwiftFlow Manager</h1>

<p align="center">
  <b>Fast, resumable downloads, torrents, and one-click video grabbing — featuring a modern 3D identity and Electric Cyan &amp; Deep Navy UI.</b>
</p>

<p align="center">
  <a href="https://github.com/YudaHasibuan/switf-flow-download-manager/releases"><img src="https://img.shields.io/github/downloads/YudaHasibuan/switf-flow-download-manager/total.svg?style=flat-square&label=downloads&color=00A8E8" alt="Total downloads"/></a>
  <a href="https://github.com/YudaHasibuan/switf-flow-download-manager/releases/latest"><img src="https://img.shields.io/github/v/release/YudaHasibuan/switf-flow-download-manager?style=flat-square&color=22D3EE" alt="Latest release"/></a>
  <img src="https://img.shields.io/badge/platform-Windows%20%7C%20macOS%20%7C%20Linux-0F2744?style=flat-square" alt="Platforms"/>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-GPL--3.0-blue?style=flat-square" alt="GPL-3.0 License"/></a>
</p>

<p align="center">
  <a href="https://github.com/YudaHasibuan/switf-flow-download-manager/releases/latest">Download</a> ·
  <a href="#-ui-design">UI Design</a> ·
  <a href="#-features">Features</a> ·
  <a href="#-browser-integration">Browser Integration</a> ·
  <a href="#-building-from-source">Build</a> ·
  <a href="#-license--attribution">License</a>
</p>

<p align="center">
  <sub>Forked from <a href="https://github.com/subhra74/xdm">Xtreme Download Manager (subhra74/xdm)</a> &middot; Maintained by <a href="https://github.com/YudaHasibuan">YudaHasibuan</a></sub>
</p>

---

**SwiftFlow Manager** is a redesigned, rebranded edition of **Xtreme Download Manager (XDM)** built to deliver high-speed multi-connection downloading, streaming video capture, torrent/magnet support, and reliable resume recovery inside a refreshed **Deep Navy & Electric Cyan** Dark Mode and **Arctic Ice** Light Mode interface.

> [!TIP]
> **Ready to install?** Grab the latest Windows installer (`SwiftFlow-Manager-*-windows-x64.msi`), cross-platform `.jar`, or macOS/Linux packages directly from [**GitHub Releases**](https://github.com/YudaHasibuan/switf-flow-download-manager/releases/latest).

## 🎨 UI Design

| Dark Mode (*Deep Navy & Electric Cyan*) | Light Mode (*Arctic Ice & Deep Navy*) |
|:---:|:---:|
| ![SwiftFlow Manager Dark Mode](screenshots/swiftflow-dark.jpg) | ![SwiftFlow Manager Light Mode](screenshots/swiftflow-light.jpg) |

### Visual & Branding Enhancements
- **Custom 3D Brand Identity:** New 3D *Swift S-Ribbon* app icon across desktop windows, system tray, Windows `.ico`, and browser extensions.
- **Refined Dual Themes (`FlatLaf`):**
  - **Dark Mode:** Deep Navy surfaces (`#0B1424` / `#0F192B`) paired with high-contrast Electric Cyan (`#22D3EE`) accents and progress bars.
  - **Light Mode:** Clean Arctic Ice sidebar (`#EEF4FA`) and crisp white list view (`#FFFFFF`) with Vivid Cyan (`#00A8E8`) accents.
- **Modern Card & Pill Styling:** Rounded download row cards, left cyan active-item indicator bar in the sidebar, rounded-square category icon tiles, pill-shaped progress bars, and rounded search bar.

## ✨ Features

All core download capabilities of XDM 9 remain intact:

| | |
|---|---|
| ⚡ **Multi-Connection Acceleration** | Splits downloads across multiple connections and writes straight to the final file without a slow post-download assembly step. |
| 🎬 **HLS & MPEG-DASH Video Grabber** | Detects streaming videos (`.m3u8`, `.mpd`), lets you choose quality/audio tracks, muxes directly to MP4 without external `ffmpeg`, and extracts timed `.srt` subtitles. |
| 🧲 **BitTorrent & Magnet Links** | Supports `.torrent` files, torrent URLs, magnet links, selective file downloads, sequential mode, DHT/UPnP/NAT-PMP, and seeding limits. |
| 🧩 **Browser Integration** | Works with Chrome, Edge, Firefox, Brave, Opera, and Vivaldi over a local-only connection (`127.0.0.1:8597`). |
| 📦 **Batch & Bulk Social Downloads** | Right-click → *Download all* to grab PDFs, images, or social media media files in bulk with filtering. |
| 🔁 **Smart Resume & Link Refresh** | Recovers broken downloads after network drops or crashes and refreshes expired download URLs without starting over. |
| 🗓️ **Scheduler, Queues & Speed Limiter** | Start/stop queues on schedule, limit concurrent jobs, throttle bandwidth, and optionally shut down when done. |
| 💻 **Headless CLI Mode** | Run `xdm-app --headless -o <folder> <url>` for HTTP, HLS, DASH, and torrents from the terminal. |
| 🛡️ **Safe & Private** | No accounts, no analytics, no tracking — all data stays on your machine (see [PRIVACY.md](PRIVACY.md)). |

## 🧩 Browser Integration

Local browser extensions are included in [`browser-extension/`](browser-extension):
- **Chromium / Chrome / Edge / Brave:** [`browser-extension/chrome-extension`](browser-extension/chrome-extension)
- **Firefox:** [`browser-extension/firefox-extension`](browser-extension/firefox-extension)

The extension forwards downloads and detected media directly to the running desktop app on `127.0.0.1:8597`.

## 🛠️ Building from Source

**Requirements:** **JDK 25** (configured via [Maven toolchain](packaging/toolchains.sample.xml)) and **Apache Maven**.

```bash
# 1. Configure JDK 25 in ~/.m2/toolchains.xml
cp packaging/toolchains.sample.xml ~/.m2/toolchains.xml   # update <jdkHome>

# 2. Build the runnable fat JAR (xdm-app/target/xdm-app.jar)
mvn -q -pl xdm-app -am package

# 3. Run SwiftFlow Manager
java -jar xdm-app/target/xdm-app.jar
```

| Module | Description |
|---|---|
| `xdm-core` | Core download engine (HTTP, HLS, DASH, batch), no UI dependencies, JDK 8 compatible |
| `xdm-capture` | Media/stream capture and parsing |
| `xdm-manager` | Download queue, database, and torrent orchestration |
| `xdm-app` | Swing + FlatLaf desktop UI and browser-integration server |
| `browser-extension` | Companion extensions for Chromium and Firefox |

## 🗑️ Uninstalling

- **Windows:** Settings → Apps → Installed apps → *SwiftFlow Manager* → Uninstall.
- **macOS:** Quit the app, then drag `xdm-app` from Applications to the Trash.
- **Linux:** `sudo apt remove xdm-app` (Debian/Ubuntu), `sudo dnf remove xdm-app` (Fedora), or `sudo pacman -R xdm-app` (Arch).

To also remove saved settings and download history, delete the data folder:
`%LOCALAPPDATA%\xdm-app` (Windows), `~/Library/Application Support/xdm-app` (macOS), or `~/.local/share/xdm-app` (Linux).

## 📄 License & Attribution

**SwiftFlow Manager** is free and open-source software licensed under the **[GNU General Public License v3.0](LICENSE)** (`GPL-3.0`).

- **Upstream Project:** Forked from [subhra74/xdm](https://github.com/subhra74/xdm) (Xtreme Download Manager), original work © 2013–2026 **Subhra Das Gupta** and contributors.
- **UI Redesign & Rebranding:** SwiftFlow Manager custom 3D logo, branding, and Dual Dark/Light theme styling by [YudaHasibuan](https://github.com/YudaHasibuan).
- `xdm-core` versions up to 9.0.9 were released under the Apache License 2.0 (see [xdm-core/NOTICE](xdm-core/NOTICE)); `xdm-android` additional terms are in [xdm-android/NOTICE](xdm-android/NOTICE). The desktop application (`xdm-app`) and browser extensions are licensed under **GPL-3.0**.

## ⚖️ Disclaimer

SwiftFlow Manager is a general-purpose download manager intended for lawful use only.

- It does not support DRM-protected content and does not circumvent DRM or any other technical protection measure.
- Use it only to download content that you own or are authorized to download, in compliance with applicable laws and website terms of service.
- Provided "as is", without warranty of any kind, as set out in the [GPL-3.0 License](LICENSE).
