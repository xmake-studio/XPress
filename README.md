# XPress

XPress compresses videos on Android and Windows to fit a file size limit. It defaults to 20 MB for
Discord and uses as much of the available budget as possible to preserve video quality.

## Features

- **Open videos** from the gallery's Share menu, Android's Open with menu, or the system media
  picker. Use **Open file** to browse your files.
- **Support for modern formats** including H.264, HEVC/H.265 (including 10-bit), AV1, VP9, and
  other formats FFmpeg 8.1 can decode. XPress tone maps HDR footage (HLG, HDR10, and Dolby Vision
  8.4) to SDR to preserve colors in Discord and applies the rotation stored in the source metadata.
- **Trim a video** using the filmstrip handles or the **Set start here** and **Set end here**
  buttons. On Android, you can play the selected segment.
- **Choose a compression mode** for a target file size, a video bitrate, or constant quality (CRF).
  Pick a size preset (20, 25, 50, or 100 MB) or enter your own limit. You can also adjust the codec,
  resolution, frame rate, audio bitrate, and encoding speed.
- **Remove audio** with any preset and give its share of the size budget to the video.
- On Android, output goes straight to the gallery (`Movies/XPress`) and can be sent with the
  in-app **Share** button. A foreground service keeps compression running and shows progress in a
  notification.
- XPress processes videos offline and strips source metadata such as GPS and phone model from
  the output.

## Language

Open the globe menu on the home screen or in the editor. **System default** uses Russian when the
operating system's display language is Russian and English for every other language. Choose
**English** or **Русский** to override the system language. Changes apply immediately and XPress
remembers your choice between launches.

## Windows

The Windows version brings the same compression settings and screens to Windows 10 and 11.

- Select **Choose video**, drag a file into the window, or drop a file on the XPress shortcut.
- The editor shows still frames that update as you move the trim handles. Select Play on the result
  screen to open the output in your system player.
- Output goes to `Videos\XPress`, including when Windows has moved your Videos folder to OneDrive.
  **Copy file** puts the file on the clipboard so you can paste it into apps such as Discord or
  Telegram with Ctrl+V.
- The taskbar button shows progress. XPress keeps the PC awake during compression.
- The installer bundles FFmpeg 8.1 and runs without administrator rights.

## How XPress uses the 20 MB budget

1. **Set the bitrate budget.** XPress reserves space for AAC audio and estimated MP4 container
   overhead. Auto mode drops the audio bitrate from 128 to 96 or 64 kbps as the budget shrinks.
   Video gets the remaining bytes.
2. **Choose resolution and frame rate.** XPress picks the highest automatic resolution up to
   1080p that leaves enough bits per pixel per frame. It can reduce 60 fps to 30 fps when needed.
3. **Encode in two passes.** x264 uses the `slow` preset and `aq-mode=3`. The first pass analyzes
   the source, and the second allocates bits to the parts of the video that need them most.
4. **Check the output size.** If the output exceeds the limit or uses less than about 95.5% of it,
   XPress adjusts the bitrate and retries the second pass using the existing analysis. The result
   typically fills 96–99% of the budget. If XPress can't produce a file within the limit, it
   reports an error.

XPress uses decimal units. A 20 MB limit is 20,000,000 bytes.

### Default codec

H.264 is the default for broad playback compatibility, including Discord's inline player. H.265
and AV1 can deliver higher quality at the same size, with more limited playback support. Both
are available under **Advanced**.

## Build from source

XPress uses Kotlin Multiplatform and has three modules.

- `shared` contains the compression planner, FFmpeg commands, size adjustment, and Compose
  Multiplatform screens.
- `app` contains the Android Activity, foreground service, FFmpegKit, and ExoPlayer integration.
- `desktop` contains the Windows window, native shell integration, FFmpeg executables, and installer.

Install JDK 17 or later and Android SDK 36.

```bash
./gradlew :app:assembleRelease
```

Find the APKs in `app/build/outputs/apk/release/`. Use `app-arm64-v8a-release.apk` for most phones
and `app-x86_64-release.apk` for x86-64 emulators.

Release builds use the `SIGNING_*` environment variables in CI or
`~/.xpress-signing/signing.properties` locally. Override the path with `-Pxpress.signing=…`.

```properties
storeFile=C:/path/to/xpress-release.jks
storePassword=…
keyAlias=xpress
keyPassword=…
```

Without a release key, Gradle signs the APK with the debug key.

On Windows, run the desktop app from source or build the installer. Gradle downloads WiX and
FFmpeg as needed and verifies the FFmpeg archive using SHA-256.

```bash
./gradlew :desktop:run
```

```bash
./gradlew :desktop:packageReleaseMsi
```

Find the MSI in `desktop/build/compose/binaries/main-release/msi/`.

## Releases

Download the Android APKs and Windows installer from [Releases](https://github.com/xmake-studio/XPress/releases).
To publish a version, create and push a tag for that version.

```bash
git tag v1.2.3
git push origin v1.2.3
```

The [release workflow](.github/workflows/release.yml) runs tests, builds the signed Android APKs
and Windows MSI, and publishes them as a GitHub release. It derives Android's `versionName` and
`versionCode` from the tag. For example, `v1.2.3` becomes `1.2.3` and `10203`.

- `XPress-<version>-arm64-v8a.apk` for most Android devices.
- `XPress-<version>-x86_64.apk` for x86-64 Android devices and emulators.
- `XPress-<version>-windows-x64.msi` for 64-bit Windows 10 and 11.

Tags with a suffix such as `v1.2.0-beta` are published as prereleases. CI reads the signing key from
the repository secrets `SIGNING_KEYSTORE_BASE64`, `SIGNING_STORE_PASSWORD`, `SIGNING_KEY_ALIAS`,
and `SIGNING_KEY_PASSWORD`.

## Tests

```bash
./gradlew :shared:desktopTest
./gradlew :desktop:test
./gradlew connectedDebugAndroidTest
```

The Windows desktop tests and Android instrumentation tests generate synthetic HDR, HEVC, and
rotated source videos and run the platform's FFmpeg build against them.

## Technology

Kotlin Multiplatform, Compose Multiplatform with Material 3 (dynamic colors on Android), Media3
ExoPlayer, and [FFmpegKit (maintained fork)](https://github.com/ffmpegkit-maintained/ffmpeg) based
on FFmpeg 8.1 with libx264, libx265, libaom, dav1d, and zimg. The minimum Android version is 10
(API 29). The Windows app uses the static GPL build of FFmpeg 8.1 from
[gyan.dev](https://www.gyan.dev/ffmpeg/builds/) and JNA to locate system folders and keep the PC awake.

## License

XPress is licensed under GPL-3.0 and uses a GPL build of FFmpeg with x264 and x265. See [LICENSE](LICENSE).
