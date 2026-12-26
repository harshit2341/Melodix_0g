MELODIX 7.1 — ANDROID CLOUD-BUILD PACKAGE

WHAT'S INCLUDED
- Original MELODIX interface, logo and intro MP4/WebM files.
- Eight requested theme names and palettes: Default, Midnight Black, Pure White,
  Ocean Blue, Royal Purple, Emerald Green, Sunset Orange and Rose Pink.
- Migration of saved selections from the previous theme names.
- Native Android WebView wrapper under /android, with local audio/lyrics file picker.
- Codemagic workflow at android/codemagic.yaml.

BUILD FROM A TABLET
1. Upload the ZIP contents to a GitHub repository, keeping the android folder.
2. Connect that repository in Codemagic.
3. Set the workflow configuration path to android/codemagic.yaml if prompted.
4. Start the MELODIX Android APK workflow.
5. Download the APK from the successful build's Artifacts section.

LIMITATIONS — IMPORTANT
- This is a native Android WebView wrapper around the supplied HTML app, not a full
  native rewrite.
- It does not include a native Android foreground playback service. The HTML player
  uses the Media Session API, but lock-screen controls and background playback are
  not guaranteed until a native media service is implemented and device-tested.
- The catalogue still depends on Audius and optional Jamendo. No 1m/5m licensed
  catalogue or release-monitoring backend is included.
- The interface currently has six translation languages: English, Hindi, Bengali,
  Tamil, Telugu and Marathi. More languages need verified translation packs.
- AI DJ, social, downloads and other functions retain their existing API-key,
  provider and browser-storage requirements.
- No private API keys are bundled. No advertising SDK or premium/paywall code added.
- A successful build confirms APK packaging, not that all online features work.


V7.2 LIVE MUSIC CATALOGUE UPDATE
- Audius requests now try the primary API host and a documented discovery-provider host.
- Read requests send the optional Audius API key in the x-api-key header; stream URLs retain the key query parameter for the audio element.
- Trending tracks load from Audius; New Releases tries the best-new-releases endpoint and falls back to recent search.
- Tracks remember the provider host used to fetch them, so playback/download requests use the matching host.
- The catalogue is streamed online; the ZIP still does not bundle copyrighted song files. A working internet connection is required.
- API access and availability depend on Audius service conditions. This update has not been live-tested from this build environment.
