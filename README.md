# YASH Android app + cloud bot starter

**Android app**
- App name: YASH
- Application ID: `com.yash.cloud`
- The app is a secure HTTPS WebView client for the bot's web dashboard.
- It does not itself host Python continuously. Deploy the Python service to a VPS/container host first, then enter its HTTPS URL in the app.

## Build the APK on GitHub
1. Upload the contents of this folder to your repository `yasheditor/yash-cloud-app` (repository root; do not upload the ZIP as a single file).
2. Open **Actions** and enable workflows if GitHub asks.
3. Run **Build YASH APK** (or let the first push trigger it).
4. Open the successful workflow run, then download **YASH-debug-apk** from Artifacts.
5. Install `app-debug.apk` on Android. This is a debug-signed APK for testing.

## Cloud bot service
The original uploaded Python wrapper is included at `bot/GOJOARMY_TERMUX.py` unchanged. `bot/Dockerfile` and `bot/requirements.txt` are a starting point for a Python 3.11 container that starts its web mode on port 25022.

Deploy the `bot` directory to a VPS/container host, expose port 25022 behind HTTPS, and then enter that HTTPS URL in YASH. For persistent 24/7 operation use a VPS with persistent storage and a restart policy. A free web app host may sleep or stop containers and is not a 24/7 guarantee.

## Important security notes
- Do not commit game account files, tokens, passwords, private keys, or `.env` files.
- Put secrets in your hosting provider's secret/environment-variable manager.
- Add authentication and HTTPS at the server/reverse-proxy layer before exposing the dashboard publicly.
- Review the game/service terms and only automate accounts and activity you are authorized to control.
- This starter intentionally does not contain cloud credentials or deploy anything to your GitHub account automatically.
