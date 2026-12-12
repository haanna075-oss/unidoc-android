# UniDoc Android (Kotlin + Jetpack Compose + Material 3)

Bu taslama `talyp.zip` (UniDoc) ulgamy üçin häzirki zaman Android 15 (API 35) standartlaryna laýyklykda taýýarlanan **Android Studio** taslamasydyr.

## Aýratynlyklary
- **Material 3 & Edge-to-Edge** (Android 15/16 doly ekran dizaýny, açyk we garaňky tema)
- **SplashScreen API** (UniDoc nyşany bilen başlangyç ekran)
- **Serwer URL sazlamasy** (Kody üýtgetmezden islendik XAMPP/LAN IP ýa-da HTTPS domene birikdirip bolýar)
- **Faýl ýüklemek we göçürip almak** (Surat, PDF, resminama ýüklemek we DownloadManager arkaly PDF saklamak)
- **Pull-to-Refresh**, **Yza düwmesi dolandyryşy** we **Offline/Tor ýalňyşlygy ekrany**
- **Kamera we Bildiriş rugsatlary** (Android 13+ üçin)

## APK ýygnamak (2 usul)

### 1-nji usul: Android Studio arkaly (kompýuterde)
1. Şu arhiwi açyň we Android Studio-da **Open** ediň.
2. Gradle sinhronizasiýasynyň gutarmagyna garaşyň.
3. Ýokarky menýudan **Build → Build Bundle(s) / APK(s) → Build APK(s)** basyň.
4. Taýýar APK şu ýerde peýda bolar: `app/build/outputs/apk/debug/app-debug.apk`.

### 2-nji usul: GitHub Actions arkaly (Android Studio-syz)
1. Taslamany GitHub-a ýükläň (`.github/workflows/build-apk.yml` içinde taýýar).
2. GitHub-da **Actions → Build UniDoc APK → Run workflow** basyň.
3. 2–3 minutdan taýýar `UniDoc-debug-apk` faýlyny göçürip alyň.
