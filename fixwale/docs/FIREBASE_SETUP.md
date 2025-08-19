## Firebase Setup (Spark Plan - Free)

1. Create project in Firebase Console (no billing needed for Spark).
2. Enable products:
   - Authentication: Google, Phone (OTP)
   - Firestore (Native mode)
   - Storage
   - Cloud Functions
   - Cloud Messaging
3. Add Android app:
   - Package: `com.fixwale.app`
   - Download `google-services.json` → place in `android/app/`
4. Firestore rules: paste from `firebase/firestore.rules`
5. Storage rules: paste from `firebase/storage.rules`
6. Deploy Functions:
   - Install CLI: `npm i -g firebase-tools`
   - Login: `firebase login`
   - `cd firebase/functions && npm i`
   - `firebase deploy --only functions`
7. Optional Emulator (free):
   - `firebase emulators:start` from `firebase/`

### Collections (suggested indexes minimal)
- users, providers, service_categories, requests, bids, bookings, reviews, chat_messages

### FCM Token Handling
- Save device FCM token to `users/{uid}.fcmToken` after login.

