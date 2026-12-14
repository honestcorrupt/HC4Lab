<div align="center">

```
████═╗    ████═╗  ████████████═╗████═╗    ████═╗████═╗            ██████████═╗  ████████████═╗
████ ║    ████ ║████╔══════════╝████ ║    ████ ║████ ║          ████╔═════████═╗████╔═════████═╗
██████████████ ║████ ║          ██████████████ ║████ ║          ██████████████ ║████████████╔══╝
████╔═════████ ║████ ║          ╚═════════████ ║████ ║          ████╔═════████ ║████╔═════████═╗
████ ║    ████ ║╚═████████████═╗          ████ ║██████████████═╗████ ║    ████ ║████████████╔══╝
╚════╝    ╚════╝  ╚════════════╝          ╚════╝╚══════════════╝╚════╝    ╚════╝╚════════════╝
```

### `[ ANDROID SECURITY RESEARCH LAB ]`

**`> Break. Analyze. Understand. Learn._`**

An intentionally vulnerable Android app built for hands-on mobile security research and education.

<p>
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/Focus-Mobile%20Security-0A0A0A?style=for-the-badge&logo=hackthebox&logoColor=00FF41" />
  <img src="https://img.shields.io/badge/Stages-18-8A2BE2?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Status-Under%20Development-orange?style=for-the-badge" />
</p>

<p>
  <a href="#about">About</a> •
  <a href="#features">Features</a> •
  <a href="#lab-structure">Lab Structure</a> •
  <a href="#screenshots">Screenshots</a> •
  <a href="#getting-started">Getting Started</a> •
  <a href="#discussions">Discussions</a> •
  <a href="#contributing">Contributing</a> •
  <a href="#security">Security</a>
</p>

</div>

---

<a id="about"></a>

## 🖥️ `$ whoami`

```console
root@hc4lab:~# cat about.txt
```

**HC4Lab** is an Android security training environment that helps students, developers, and researchers understand how vulnerabilities actually happen inside Android apps.

Instead of only reading about mobile vulnerabilities, you get a real app to **explore, inspect, analyze, and learn from**. It is built around practical learning, reverse engineering, and hands-on Android security research.

> 💀 *Learn by examining vulnerable implementations, understanding their behavior, and investigating how they can be fixed.*

---

<a id="features"></a>

## ⚡ Features

```console
root@hc4lab:~# ./list_features.sh
```

- 📱 **Android-based** security training environment
- 🧪 **18 practical stages** (Stage 0–17)
- 📚 **2 reference modules** for extra context
- 🔍 Hands-on application security exploration
- 🛠️ Full **source code** available for inspection
- 🎯 Built for **multiple experience levels**
- 🤝 **Open to contributions** from the security community

---

<a id="lab-structure"></a>

## 🧩 Lab Structure

```console
root@hc4lab:~# tree ./lab
```

| Component | Description |
| :--- | :--- |
| `Stage 0–17` | 18 hands-on training stages |
| `Reference Modules` | 2 supporting learning modules |
| `Platform` | Android |
| `Application ID` | `org.corruptlabs.vulnlab` |

Supports beginner, intermediate, advanced, and research-oriented learning.

---

<a id="screenshots"></a>

## 📸 Screenshots

```console
root@hc4lab:~# ls screenshots/
```

Explore the app interface and training environment:

<p align="center">
  <img width="180" alt="HC4Lab Screenshot 1" src="https://github.com/user-attachments/assets/962c4751-f455-45dc-9635-afdfbd4f0091" />
  <img width="180" alt="HC4Lab Screenshot 2" src="https://github.com/user-attachments/assets/e49eb583-252e-4943-913b-b4b4a57957b5" />
  <img width="180" alt="HC4Lab Screenshot 3" src="https://github.com/user-attachments/assets/5cdd7c54-463f-4d8b-8016-a442b4247113" />
  <img width="180" alt="HC4Lab Screenshot 4" src="https://github.com/user-attachments/assets/019200cb-5a6f-4386-a929-5dd1d9a968da" />
  <img width="180" alt="HC4Lab Screenshot 5" src="https://github.com/user-attachments/assets/3ccbd46b-4a7a-4e35-a1bb-951681fd891f" />
  <img width="180" alt="HC4Lab Screenshot 6" src="https://github.com/user-attachments/assets/5ec02691-9dae-48f8-9068-24fa5e231004" />
</p>

---

<a id="getting-started"></a>

## ⚙️ Getting Started

```console
root@hc4lab:~# ./init_lab.sh
```

### 📋 Requirements

| Tool | Notes |
| :--- | :--- |
| Android device or emulator | Dedicated / isolated test target |
| Android SDK | Required |
| JDK 21 | Required |
| Git | Required |
| Android Studio | Recommended |

### 🔻 1. Clone the repository

```bash
git clone https://github.com/honestcorrupt/HC4Lab.git
```

### 📂 2. Enter the project directory

```bash
cd HC4Lab
```

### 🔨 3. Build the application

**Windows (PowerShell):**

```powershell
.\gradlew.bat assembleDebug
```

**Linux / macOS:**

```bash
chmod +x gradlew
./gradlew assembleDebug
```

### 📦 4. Locate the APK

```text
app/build/outputs/apk/debug/
```

### 📲 5. Install on your test device or emulator

```bash
adb install app/build/outputs/apk/debug/<apk-file-name>.apk
```

```console
[+] Build complete.
[+] Lab ready. Happy hunting.
```

---

## 🎯 Who Is This For?

- 🔐 Android security researchers
- 🕵️ Mobile application penetration testers
- 🎓 Cybersecurity students
- 👨‍💻 Android developers
- ⚙️ Reverse-engineering enthusiasts
- 🛡️ Application security learners

Whether you're just starting out or sharpening your research skills, HC4Lab gives you a practical playground.

---

<a id="discussions"></a>

## 💬 Discussions

```console
root@hc4lab:~# ./open_discussions.sh
```

Have questions, ideas, or findings to share? Join the conversation:

- 💬 [Discussion #1](https://github.com/honestcorrupt/HC4Lab/discussions/1)
- 💬 [Discussion #2](https://github.com/honestcorrupt/HC4Lab/discussions/2)

---

<a id="contributing"></a>

## 🤝 Contributing

```console
root@hc4lab:~# git checkout -b my-contribution
```

Researchers and developers are welcome. Ways to help:

- 🐛 Report bugs and unexpected behavior
- 💡 Suggest new training stages
- 🔧 Improve existing exercises
- 👀 Review source code
- 📝 Improve documentation
- 🚀 Submit pull requests

Please read [`CONTRIBUTING.md`](CONTRIBUTING.md) before submitting.

---

<a id="security"></a>

## 🛡️ Security & Responsible Use

> ### ⚠️ `WARNING: THIS APP IS INTENTIONALLY VULNERABLE`

HC4Lab is built **exclusively** for authorized educational testing and security research.

- ✅ Run it in an **isolated emulator** or a **dedicated test device**
- ❌ Do **not** use it as a production application
- ❌ Do **not** expose the lab to untrusted networks
- ❌ **Never** apply techniques learned here to systems without explicit authorization

This is a learning environment, **not** a production-ready application.

For security-related concerns, see [`SECURITY.md`](SECURITY.md).

---

## 📦 Releases

Download available builds here:

**[➜ HC4Lab on GitHub Releases](https://github.com/honestcorrupt/HC4Lab/releases)**

*Source code and release availability may change as development progresses.*

---

## 🏗️ Project Information

| Detail | Information |
| :--- | :--- |
| Project | HC4Lab |
| Category | Android Application Security |
| Package | `org.corruptlabs.vulnlab` |
| Language | Java |
| Build System | Gradle |
| Minimum Android SDK | 26 |
| Compile SDK | 36 |

---

## 👨‍💻 Creator

```console
root@hc4lab:~# finger soyam_arya
```

**Soyam Arya** — *Android Security Researcher & Ethical Hacker*

🏆 **8x CVE Holder**

<img src="https://img.shields.io/badge/CVE%20Holder-8x-00FF41?style=for-the-badge&logo=hackthebox&logoColor=black" />

- GitHub: [@honestcorrupt](https://github.com/honestcorrupt)
- Project: [HC4Lab](https://github.com/honestcorrupt/HC4Lab)

---

<div align="center">

```
> Understand the vulnerability.
> Explore the implementation.
> Learn the security._
```

**`[ HC4Lab ]`**

</div>
