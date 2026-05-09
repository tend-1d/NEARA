NEARA FINAL BUILD NOTES
=======================

This build applies the latest corrections:
- User chooses role during registration only: customer/provider/supplier.
- Admin is backend-only: create an auth user, then set users/{uid}/role = admin in Realtime Database.
- Login checks the saved role and opens the correct dashboard automatically.
- Firebase keeps the user logged in until the user logs out from Settings.
- Settings is linked from dashboards/profile and includes logout, reset password and dark-mode toggle.
- Dark-mode toggle now controls the app theme through ThemeController.
- Supplier Add Product no longer asks for manual image URL: it allows image selection from phone and uploads to Cloudinary.
- Product data saves globally to products/{productId}, so customer dashboard can display supplier-added products.
- Products show images using Coil/Cloudinary image URLs.
- Provider availability can switch online/offline and saves status to Realtime Database.
- Customer order tracking has optional rating prompt after Finish/Mark Completed.
- Order History uses a month dropdown instead of a separate month-filter button.
- Admin dashboard metrics are read from Realtime Database instead of static-only values.
- Button text fonts were reduced so labels are less likely to split awkwardly.

IMPORTANT CONFIGURATION STILL REQUIRED
--------------------------------------
1. Cloudinary:
   Cloud name: dmrgbtegg
   In Cloudinary Dashboard, create an unsigned upload preset named:
   neara_unsigned
   Or change CloudinaryService.UPLOAD_PRESET to your actual preset name.

2. Google Sign-In:
   Replace this string in app/src/main/res/values/strings.xml:
   REPLACE_WITH_FIREBASE_WEB_CLIENT_ID
   with your Firebase Web Client ID.

3. Firebase Realtime Database:
   During testing you can temporarily use open rules, but secure them before production.

4. MapLibre:
   Map tracking runs on emulator/device, not Android Studio Preview.

5. Build:
   Open in Android Studio, set Gradle JDK to Java 17, then Sync and Run.
