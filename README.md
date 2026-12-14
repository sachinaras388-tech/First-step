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
5. Deploy the included `firestore.rules` and `storage.rules` to the same Firebase
   project. They restrict profile, task, review, vote, roast, and image access
   to authenticated users and keep roast author IDs private.

## Run the Android app

Open the project root in Android Studio and run the `app` configuration on an
Android 8.0+ emulator or device. Start the backend first. Debug builds default
to `http://10.0.2.2:3000/`, which reaches the host computer from the standard
Android emulator; HTTP is allowed only in debug builds.

For a physical device, set `FIRSTSTEP_AI_BASE_URL` to the computer's reachable
LAN address, for example `http://192.168.1.20:3000/`, and allow port 3000 through
the computer's firewall. For a release build, set the same Gradle property to
the deployed backend's HTTPS origin, including the trailing slash. You can set
it in a local Gradle properties file rather than committing a machine-specific
address.

## Firebase data

- Onboarding answers: `users/{uid}/profile/answers`
- Marketplace tasks: `tasks`
- Review posts, anonymous roasts, and votes: `reviews/{postId}` and subcollections
- Review images: Firebase Storage under `reviews/{postId}/`

The marketplace's “Funds held” badge is a UI mock, not real escrow or payment
processing.
