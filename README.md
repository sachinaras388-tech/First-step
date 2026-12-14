# FirstStep

FirstStep is an Android app with Firebase-backed sign-in, onboarding, a micro-task
marketplace, anonymous work reviews, and AI-powered job tryouts.

## Run the AI backend

Requirements: Node.js 20 or newer, an OpenAI-compatible API key, and a MongoDB
database accessible from the machine running the backend.

1. Copy `backend/.env.example` to `backend/.env`.
2. Set `OPENAI_API_KEY`, `MONGODB_URI`, and `MONGODB_DATABASE` to your own values.
   Never commit `backend/.env`. Rotate credentials that have been shared in chat.
3. Keep `OPENAI_BASE_URL=https://api.openai.com/v1` for OpenAI. For an
   OpenAI-compatible provider, set its documented API base URL and a supported
   model using `OPENAI_MODEL`.
4. Install and start the backend from PowerShell:

   ```powershell
   npm --prefix backend install
   npm --prefix backend start
   ```

The backend connects to MongoDB before it starts listening and saves successful
AI request history in `ai_history`. `MONGODB_STORE_READABLE_DATA=true` stores
the full submitted text and AI output; set it to `false` to store only field
names and request metadata. History currently has no automatic expiry.

## Configure Firebase

1. Create a Firebase project and register Android package
   `com.firststep.app`.
2. Download that app's `google-services.json` into the `app/` directory. Do not
   commit it if your repository policy treats Firebase project identifiers as
   private configuration.
3. Enable Email/Password and Google under Firebase Authentication. Add the
   debug signing certificate SHA fingerprints to the Firebase Android app for
   Google sign-in.
4. Create a Cloud Firestore database and a Storage bucket.
5. Enable Firebase Cloud Messaging and deploy the included Firestore rules,
   Storage rules, and Cloud Functions to the same Firebase project. Cloud
   Functions use the supported Node.js 24 runtime and require the Blaze
   billing plan. The callable account-deletion function requires a recent
   sign-in.

With Firebase CLI installed and the project selected:

```powershell
npm --prefix functions install
firebase deploy --only functions,firestore:rules,storage
```

FCM is sent only by trusted Functions, never directly from one app client to
another. The notification switch in Settings stores the opt-in at
`users/{uid}/profile/settings`; device tokens are stored privately at
`users/{uid}/devices/{tokenHash}`. The functions notify task posters when a
task is accepted, task takers when a task is marked complete (a **mock payment
release**, not a real transfer), and review authors when they receive a roast.
Android 13+ also requires the user to grant notification permission.

Firebase Analytics logs `task_posted`, `task_accepted`,
`unboxing_completed`, and `roast_posted`. The TaskBoard uses Room to show
previously downloaded open tasks while offline; Firestore remains the source
of truth and refreshes the cache whenever snapshots arrive.

Account deletion calls the authenticated `deleteAccount` function. It removes
the private user tree and avatar, deletes the Firebase Auth account, removes
identifying references from shared tasks and review posts, and reopens
unfinished tasks accepted by that user. Shared task/review content is kept.
If the sign-in is older than 10 minutes, sign out and sign in again before
retrying deletion.

## Run the Android app

Open the project root in Android Studio and run the `app` configuration on an
Android 8.0+ emulator or device. Start the backend first. Debug builds default
to `http://10.0.2.2:3000/`, which reaches the host computer from the standard
Android emulator; HTTP is allowed only in debug builds.

From PowerShell, the debug APK can also be built with
`.\gradlew.bat :app:assembleDebug`. A valid Firebase `google-services.json` is
required in `app/` for the build and runtime Firebase connections.

For a physical device, set `FIRSTSTEP_AI_BASE_URL` to the computer's reachable
LAN address, for example `http://192.168.1.20:3000/`, and allow port 3000 through
the computer's firewall. For a release build, set the same Gradle property to
the deployed backend's HTTPS origin, including the trailing slash. You can set
it in a local Gradle properties file rather than committing a machine-specific
address, or pass it to Gradle as `-PFIRSTSTEP_AI_BASE_URL=https://your-host/`.
Release builds stop with a configuration error until this HTTPS endpoint is set.

## Deploy the AI backend

The Node.js API lives in `backend/` and listens on `PORT` (default `3000`).
Keep secrets in the hosting provider's environment settings; do not commit
`.env` or put `OPENAI_API_KEY` in the Android app.

### Render

1. Create a Web Service from the repository and set its root directory to
   `backend`.
2. Select Node.js, use `npm install` as the build command, and `npm start` as
   the start command.
3. Add `OPENAI_API_KEY`, `MONGODB_URI`, and `MONGODB_DATABASE` to the service's
   environment. Add `OPENAI_BASE_URL` and `OPENAI_MODEL` only when overriding
   their defaults. Set `MONGODB_STORE_READABLE_DATA=false` unless retaining
   submitted text and model output is explicitly needed.
4. Deploy and copy the HTTPS service URL. Set the Android Gradle property
   `FIRSTSTEP_AI_BASE_URL` to that URL with a trailing slash before building a
   release APK.

### Railway

1. Create a Railway project from the repository and configure the service root
   directory as `/backend`.
2. Set the start command to `npm start` (Railway installs `package.json`
   dependencies automatically).
3. Add the same backend environment variables as for Render, including
   `PORT` only if you need to override Railway's assigned port.
4. Generate a public HTTPS domain, then configure the Android release
   `FIRSTSTEP_AI_BASE_URL` Gradle property with that URL and a trailing slash.

Confirm the deployed service responds at `/health` before building the Android
release. MongoDB network access must allow the selected host to connect.

## Firebase data

- Onboarding answers: `users/{uid}/profile/answers`
- Editable profile and notification preferences: `users/{uid}/profile/public`
  and `users/{uid}/profile/settings`
- FCM device registrations: `users/{uid}/devices/{tokenHash}`
- Marketplace tasks: `tasks`
- Review posts, anonymous roasts, and votes: `reviews/{postId}` and subcollections
- Review images: Firebase Storage under `reviews/{postId}/`
- Profile avatars: Firebase Storage under `users/{uid}/avatar/`

To grant a Verified Veteran badge, set `yearsExperience` on the user's
`users/{uid}` profile through a trusted administrative process. Client rules
prevent users from awarding themselves the badge.

The marketplace's “Funds held” badge is a UI mock, not real escrow or payment
processing.
