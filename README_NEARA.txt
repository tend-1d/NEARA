NEARA FINAL BUILD

Package: com.salvah.neara
minSdk: 24
Database: Firebase Realtime Database
Authentication: Firebase Email/Password + Google Sign-In entry point
Images: Cloudinary cloud name dmrgbtegg
Maps: MapLibre screen with OpenStreetMap tiles
Routing: OSRM demo route distance/ETA

IMPORTANT SETUP BEFORE RUNNING:
1. Open Firebase Console > Authentication > Sign-in method and enable Email/Password.
2. Enable Realtime Database.
3. During testing, set Realtime Database rules to:
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
Secure these before publishing.
4. For Google sign-in, configure Google provider in Firebase and add OAuth client details. The button is present but final OAuth client setup must be done in Firebase/Google Cloud.
5. For Cloudinary uploads, create an unsigned upload preset and replace UPLOAD_PRESET in services/CloudinaryService.kt.

NOTES:
- Splash and onboarding are dark themed.
- All main app screens use light theme with NEARA branding.
- Product image URLs are loaded using Coil from Cloudinary URLs stored in Realtime Database.
- Customer dashboard search filters products/services dynamically from Realtime Database with sample fallback data.
