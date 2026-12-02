# JARVIS (com.jarvis.assistant) v1.8.7 (code 143) - recovered from APK

1_java_readable/           jadx output. App code = com/jarvis/assistant (38 files). Library/obfuscated
                           packages (p0xx...) are in all_sources_incl_libs.
2_apktool_rebuildable/     apktool output (smali + decoded res + manifest). Rebuild exactly:
                           java -jar apktool.jar b 2_apktool_rebuildable -o rebuilt.apk  (then sign it)
                           Vosk models removed from assets to save size - copy them back from the original APK
                           (assets/model-en-us, assets/model-spk) before rebuilding.
3_original_web_assets/     HUD, orb, settings UI, overlay toys: plain HTML/JS = original source, unmodified.

Stack found: Kotlin, Room (memory DB), Vosk offline speech (libvosk.so), JNA, OkHttp,
Gemini Live realtime WebSocket (BidiGenerateContent), AccessibilityService automation, WebView UI (three.js).
Min SDK 26, target 34. NOTE: Kotlin names/comments/generics are lost; R8 renamed many classes.

---
## UPDATE: Vosk models wapas add kar diye gaye hain
2_apktool_rebuildable/assets/model-en-us aur model-spk original APK se copy kiye gaye (byte-identical verified).
Ab zip complete hai.

Build:
- Termux: `pkg install openjdk-17 apktool apksigner zipalign aapt2 -y` phir `bash build.sh`
- GitHub: poora folder repo mein push karo, Actions tab > "Build APK" > Run workflow, phir Artifacts se jarvis-apk download karo.
  (Note: Gr.fst/HCLr.fst ~24MB hain, GitHub ki 100MB/file limit ke andar hain.)

---
## UPDATE: Baingan Buddy (brinjal) overlay avatar added
Naya cute baingani mascot ab Jarvis ka default floating avatar hai (Settings > Overlay avatar mein "brinjal" bhi dikhega).

Kya kya hai:
- `assets/overlay-toys/brinjal.html`  -> poora mascot (offline, internet nahi chahiye). SVG + JS, ~25KB.
  Realistic jhapakti aankhen (double-blink, lashes, glossy iris), fluffy fur kinare, blush, star-antenna, haath, speech bubble.
- States jo Jarvis se auto aate hain: idle / listening / thinking / speaking (munh khulta hai).
- PASSWORD: jaise hi koi password field focus hota hai, baingan apne haathon se aankhen dhak leta hai ("Main nahi dekh raha!").
- INSTAGRAM / koi bhi app: app badalne par aur scroll karne par aankhen scroll ke saath upar-neeche follow karti hain, kabhi kabhi comment bhi karta hai.
- Tum kuch bolo to jo Jarvis ne suna wo text mascot ke upar bubble mein aata hai.
- Idle mein khud dance / dizzy / nap / wave / think karta hai. Tap = "Boop!", double-tap = giggle.

Code changes (smali):
- NEW  smali/com/jarvis/assistant/BuddyBridge.smali (+ BuddyBridge$R.smali): Jarvis -> mascot ka pul.
- O1/c.smali: overlay WebView bridge ko diya + window 88dp -> 150dp (bubble ke liye jagah).
- JarvisConversationService.smali: f0() state bhejta hai, Vosk heard text bubble mein bhejta hai.
- JarvisAccessibilityService.smali: onAccessibilityEvent() ke shuru mein bridge call.
- res/xml/accessibility_service_config.xml: typeViewFocused|typeViewTextChanged|typeViewScrolled add kiye.
- J1/b.smali + F/n.smali: default avatar "brinjal", picker whitelist mein bhi allowed.

Mascot ko chhota karna ho: O1/c.smali mein 0x96 (=150dp) ko 0x78 (=120dp) kar do.
Rebuild same: `bash build.sh` (ya GitHub Actions). Accessibility service ek baar OFF/ON karna padega (naye event types ke liye).
