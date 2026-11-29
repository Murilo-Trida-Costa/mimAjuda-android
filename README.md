<div align="center">

# 🆘 MinAjuda

**Um botão de pânico que avisa quem você confia — junto com a sua localização.**

![Kotlin](https://img.shields.io/badge/Kotlin-1.9.24-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?logo=android&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-8.13-02303A?logo=gradle&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-1.12.0-6750A4?logo=materialdesign&logoColor=white)
![Versão](https://img.shields.io/badge/vers%C3%A3o-1.0-blue)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-FFB300)

</div>

---

## ⚡ Início rápido — rodando localmente

> ✅ Testado nesta máquina: Windows 11, Android Studio (JBR 21), Gradle Wrapper 8.13 e SDK 35.

Abra a pasta do projeto no **Android Studio**, sincronize o Gradle e clique em **Run 'app'** (Shift + F10).

Se preferir o terminal, **use o JDK do Android Studio** — o `java` instalado no sistema é versão 8 e não é aceito pelo AGP 8.12:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew assembleDebug          # gera o APK de debug
.\gradlew installDebug           # instala no emulador/aparelho conectado
```

O APK fica em `app/build/outputs/apk/debug/app-debug.apk`. O passo a passo completo está em [🚀 Rodando localmente](#-rodando-localmente).

---

## 📖 Sobre o projeto

O **MinAjuda** é um aplicativo Android de emergência simples e direto: o usuário cadastra um contato de confiança e, ao tocar no botão **Socorro**, o app obtém a localização atual do aparelho e monta um SMS com um link direto para o Google Maps.

O projeto nasceu como um estudo de desenvolvimento Android em Kotlin e reúne conceitos como ciclo de vida de *Activities*, permissões em tempo de execução, localização com Google Play Services, persistência com `SharedPreferences` e interfaces com Material Design.

> ⚠️ **Nota:** nesta versão o número de destino do SMS está fixado em `5554` para testes no emulador. O contato cadastrado aparece na tela inicial, mas ainda não é usado como destinatário. Veja [Estado atual e próximos passos](#-estado-atual-e-próximos-passos).

---

## ✨ Funcionalidades

- 📇 **Cadastro de contato de confiança** — nome, telefone e mensagem salvos localmente com `SharedPreferences`.
- 🔔 **Boas-vindas guiadas** — ao abrir o app sem contato cadastrado, um diálogo convida o usuário a configurar um.
- 🆘 **Botão de Socorro** — aciona o envio do alerta com um toque.
- 📍 **Localização atual** — obtida via `FusedLocationProviderClient` (Google Play Services).
- 💬 **SMS com mapa** — mensagem no formato `SOCORRO! Preciso de ajuda...` + link `https://maps.google.com/?q=latitude,longitude`.
- 🔐 **Permissões em tempo de execução** — solicita localização e envio de SMS somente quando necessário.
- ⚙️ **Tela de configurações** — revise e atualize os dados do contato quando quiser.
- 🎨 **Interface Material 3** — tema claro/escuro com apoio a *edge-to-edge*.

---

## 🛠️ Tecnologias

| Camada | Tecnologia | Versão |
| --- | --- | --- |
| Linguagem | Kotlin | 1.9.24 |
| Plataforma | Android (minSdk 24 / compileSdk e targetSdk 35) | Android 7.0 → 15 |
| Build | Gradle Wrapper / Android Gradle Plugin | 8.13 / 8.12.3 |
| UI | ConstraintLayout + Material Components | 2.2.0 / 1.12.0 |
| Localização | Google Play Services Location | 21.3.0 |
| Armazenamento | `SharedPreferences` | nativo |
| Testes | JUnit 4 + AndroidX Test / Espresso | 4.13.2 / 1.2.1 / 3.6.1 |

As dependências são centralizadas no catálogo [`gradle/libs.versions.toml`](gradle/libs.versions.toml).

---

## 📱 Como funciona

1. **Configurar** — na primeira abertura, o app pede um contato de confiança. A tela de configurações salva nome, telefone e mensagem.
2. **Acionar** — o botão circular **Socorro** fica na tela principal, ao lado do ícone de configurações.
3. **Permitir** — o app solicita acesso à localização e permissão para enviar SMS.
4. **Localizar** — a última posição conhecida é lida pelo `FusedLocationProviderClient`.
5. **Alertar** — um SMS é enviado com o pedido de ajuda e o link da localização no Google Maps.

---

## 📂 Estrutura do projeto

```text
minajuda/
├── app/
│   ├── build.gradle.kts                 # configuração do módulo Android
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml      # permissões e Activities
│       │   ├── java/com/etec/minajuda/
│       │   │   ├── MainActivity.kt      # tela principal + botão de Socorro
│       │   │   └── ConfigActivity2.kt   # cadastro do contato
│       │   └── res/
│       │       ├── layout/              # activity_main.xml, activity_config2.xml
│       │       ├── values/              # cores, textos e tema
│       │       ├── values-night/        # tema noturno
│       │       └── drawable/            # botão circular e ícone de configuração
│       ├── test/                        # testes unitários (JVM)
│       └── androidTest/                 # testes instrumentados (dispositivo)
├── gradle/
│   ├── libs.versions.toml               # versões das dependências
│   └── wrapper/                         # Gradle Wrapper 8.13
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

---

## 🚀 Rodando localmente

### Pré-requisitos

- **Android Studio** (versão recente, compatível com AGP 8.12) — recomendado;
- **JDK 17 ou superior** para o Gradle (o código Kotlin compila com alvo JVM 11). O Android Studio já traz o seu (JBR); no terminal, aponte `JAVA_HOME` para ele, como mostrado no início rápido no topo deste arquivo;
- **Android SDK Platform 35** instalada (SDK Manager → *SDK Platforms* → Android 15);
- **Google Play Services** no emulador/dispositivo (necessário para a localização);
- Conexão com a internet para baixar as dependências do Google Maven e Maven Central;
- O **Gradle Wrapper já vem no repositório** — não é preciso instalar o Gradle manualmente.

### 1. Abra o projeto

No Android Studio: **File → Open…** e selecione a pasta raiz `minajuda` (ela já contém o Gradle Wrapper, então não é preciso instalar o Gradle). Se você baixou o projeto de um repositório, clone-o antes e abra a pasta clonada.

### 2. Configure o SDK

O arquivo `local.properties` aponta para o seu SDK e **não deve ser versionado** (já está no `.gitignore`). Ele é gerado automaticamente pelo Android Studio; para criar/editar manualmente:

```properties
# Windows (use "\\" como separador)
sdk.dir=C:\\Users\\Usuario\\AppData\\Local\\Android\\Sdk

# macOS / Linux
sdk.dir=/home/usuario/Android/Sdk
```

Também é possível definir a variável de ambiente `ANDROID_HOME` apontando para o SDK.

### 3. Sincronize e rode

Clique em **Sync Now** quando o Android Studio solicitar. Depois, escolha um dispositivo/emulador e pressione **Shift + F10** (ou o botão ▶️ *Run 'app'*).

Pela linha de comando, na raiz do projeto:

```powershell
# Windows (PowerShell) — obrigatório apontar para um JDK 17+ (o Java do sistema é 8)
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew assembleDebug          # gera o APK de debug
.\gradlew installDebug           # instala em um dispositivo conectado
```

```bash
# macOS / Linux — ajuste JAVA_HOME para o JDK do Android Studio ou outro JDK 17+
export JAVA_HOME=/Applications/Android\ Studio.app/Contents/jbr/Contents/Home
./gradlew assembleDebug
./gradlew installDebug
```

O APK gerado fica em:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Para instalar via `adb`:

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

### 4. Testando o botão de Socorro

1. Abra o app e **cadastre um contato** na tela de configurações (ou pelo diálogo inicial).
2. Conceda as permissões de **localização** e **SMS** quando solicitadas.
3. Deixe o **GPS ligado** — se a localização voltar nula, o app avisa.
4. Toque em **Socorro**. O destino do SMS hoje é `5554`:
   - com **dois emuladores**, o segundo normalmente responde pelo número `5556` — ajuste o destinatário em `MainActivity.kt` (`sendSMS`) para testar de um para o outro;
   - em um aparelho real, troque `5554` pelo número desejado antes de compilar.

> Dica: em um emulador com Google Play Services, defina um ponto de teste em **Extended controls → Location** para garantir que a localização seja retornada.

---

## 🧪 Testes

```powershell
# Windows
.\gradlew test                  # testes unitários (JVM)
.\gradlew connectedAndroidTest  # testes instrumentados (emulador/dispositivo)
```

```bash
# macOS / Linux
./gradlew test
./gradlew connectedAndroidTest
```

Os arquivos de teste estão em `app/src/test` e `app/src/androidTest` (modelos padrão do projeto Android). Em um terminal novo, configure o `JAVA_HOME` novamente antes dos comandos, conforme o [passo 3](#3-sincronize-e-rode).

---

## 📌 Estado atual e próximos passos

- [ ] Usar o **telefone cadastrado** como destinatário real do SMS (hoje fixo em `5554` e `getContactPhone()` retorna o nome).
- [ ] Enviar a **mensagem personalizada** salva nas configurações.
- [ ] Validar nome e telefone antes de salvar.
- [ ] Tratar a resposta das solicitações de permissão (`onRequestPermissionsResult`) para orientar o usuário em caso de negação.
- [ ] Corrigir a chave de leitura do nome salvo em `ConfigActivity2.loadPreferences()`.
- [ ] Suporte a múltiplos contatos e histórico de alertas enviados.

---

## ❓ Solução de problemas

<details>
<summary><b>"Unsupported class file version" / erro de Java ao rodar o Gradle</b></summary>

O `java` do sistema é versão 8. Antes de usar `gradlew`, configure `JAVA_HOME` com o JDK do Android Studio:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
```

Dentro do Android Studio não é necessário: a IDE usa o JBR automaticamente.

</details>

<details>
<summary><b>SDK do Android não encontrado</b></summary>

Verifique o `sdk.dir` em `local.properties` ou a variável `ANDROID_HOME`. Instale a plataforma **Android 15 (API 35)** no SDK Manager e sincronize o Gradle novamente.

</details>

<details>
<summary><b>Falha na sincronização do Gradle</b></summary>

Confirme o acesso à internet e aos repositórios `google()` e `mavenCentral()`. O wrapper baixa o Gradle 8.13 automaticamente; em redes com proxy, configure-o no `gradle.properties`.

</details>

<details>
<summary><b>"Não foi possível obter sua localização"</b></summary>

Ative o GPS, aceite a permissão de localização e aguarde o aparelho obter um *fix*. Em emuladores, use **Extended controls → Location** e confirme que a imagem inclui Google Play Services.

</details>

<details>
<summary><b>O SMS não chega</b></summary>

Lembre-se de que o destinatário está fixo em `5554`. Verifique a permissão `SEND_SMS`, troque o número no código se necessário e observe o `Toast` de sucesso/erro exibido pelo app.

</details>

---

## 📄 Licença

Ainda não definida. Sinta-se à vontade para adicionar um arquivo `LICENSE` com a licença desejada.

---

<div align="center">

Feito com ❤️, ☕ e Kotlin.

</div>
