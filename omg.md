# SM Smart — Android Social Media App

SM Smart is a modern, real-time Android social media application built with Jetpack Compose, Material Design 3, Firebase Authentication, and Cloud Firestore. It combines a crisp white editorial canvas and royal blue-purple brand identity with photo and video sharing, 24-hour stories, user discovery, private messaging, and real-time activity notifications.

---

## User Review & Critical Decisions

> [!IMPORTANT]
> Please review the confirmed preferences and platform architectural choices below before approving the build.

- **Confirmed Video & Media Strategy**: Photos (posts, stories, avatars, chat attachments) are picked via the zero-permission Android Photo Picker, compressed on-device, and synced directly through Cloud Firestore. Video posts and stories use **attached video stream URLs paired with cloud-synced cover thumbnails**, played inline via AndroidX Media3 (ExoPlayer).
- **Home Feed Layout *(Recommended Default)***: Classic visual feed with a horizontal **Stories** tray pinned at the top, followed by full-bleed photo/video post cards and a quick **All / Following** filter pill.
- **Visual Direction *(Recommended Default)***: Crisp pure-white canvas (`#FFFFFF`) and cool alabaster surfaces (`#F8F9FE`) anchored by royal cobalt-blue (`#3B5BFF`) and vivid indigo-violet (`#7C3AED`) accents.
- **Notifications *(Recommended Default)***: Real-time in-app **Activity Center** with unread badges, paired with **local Android status-bar notifications** when new likes, comments, follows, or messages arrive (with graceful Android 13+ runtime permission handling).
- **Authentication Provider *(Platform Requirement)***: Accounts and sign-in are powered by **Firebase Authentication using Google Sign-In via Jetpack Credential Manager**, followed by a first-time **Profile Setup** flow where users choose their `@username`, display name, bio, and avatar. *(Email/password and anonymous authentication are not provisioned in this environment; Google Sign-In provides secure, one-tap cross-device accounts.)*
- **App Launcher Label**: The launcher label will use title case (`SM Smart`) to stay compliant with Google Play metadata guidelines while displaying the **SM SMART** brand identity inside the app.

---

## 1. Overview & Core Concept

- **What It Does**: SM Smart is a complete social network where users create personalized profiles, publish photo posts and streamable video posts, share ephemeral 24-hour stories, like and comment in real time, follow creators, search for accounts, exchange private 1-on-1 messages, and stay updated via live notifications.
- **Target Audience**: Everyday creators, friends, and community members looking for a clean, distraction-free social experience that feels fast, bright, and refined rather than cluttered.
- **Key Value**: Brings all nine core social workflows together in a single real-time cloud-backed Android app with zero-trust multi-user data security, edge-to-edge ergonomics, and immediate visual feedback.

---

## 2. User Experience & Visual Design

### Screens & Navigation Map

SM Smart uses a clean, predictable **5-tab bottom navigation** for primary destinations (adapting to a **Navigation Rail** on tablets/foldables), paired with focused full-screen flows for authentication, profile onboarding, story viewing, post details, public profiles, and private chat threads.

```text
┌───────────────────────────────────────────────────────────────────────────┐
│                         AUTH & ONBOARDING GATE                            │
│   ┌──────────────────────┐         ┌───────────────────────────────────┐  │
│   │   Welcome & Sign-In  │ ──────▶ │   First-Time Profile Setup        │  │
│   │  (Google One-Tap)    │  new    │  (@handle, Name, Bio, Avatar)     │  │
│   └──────────────────────┘  user   └─────────────────┬─────────────────┘  │
└──────────────────────────────────────────────────────┼────────────────────┘
                                                       ▼
┌───────────────────────────────────────────────────────────────────────────┐
│                        MAIN SHELL (5 PRIMARY TABS)                        │
│                                                                           │
│  [ Home ]        [ Search ]       [ + Create ]     [ Alerts ]   [ Profile]│
│     │                │                  │              │            │     │
│     ├─ Stories Bar   ├─ User Search     ├─ Photo Post  ├─ Unread    ├─ Own│
│     │  └─ Story      ├─ Suggested       ├─ Video URL   │  Feed      │ Grid│
│     │     Viewer     │  Creators        │  + Thumbnail ├─ Tap to    ├─Edit│
│     ├─ Feed Stream   └─ Explore Grid    └─ 24h Story   │  Deep-Link │ Prof│
│     ├─ Comments Sheet                                  └─ Mark Read └─Out │
│     └─ Top Bar DM Icon ──▶ [ Inbox ] ──▶ [ Private Chat Thread ]          │
│                                                                           │
│  Any tapped username/avatar anywhere ──▶ [ Public User Profile ]          │
│                                           ├─ Follow / Unfollow            │
│                                           ├─ Message (opens Chat Thread)  │
│                                           └─ User's Posts & Videos Grid   │
└───────────────────────────────────────────────────────────────────────────┘
```

### Step-by-Step Screen Breakdown & Key User Flows

1. **Welcome & Sign-In Screen**:
   - Features a custom minimal blue-purple abstract brand hero illustration, the **SM SMART** wordmark, value highlights, and a prominent **"Continue with Google"** button backed by Jetpack Credential Manager.
   - Silently restores existing sessions on launch so returning users land straight in their feed.
2. **Profile Onboarding Screen (New Accounts)**:
   - Shown automatically the first time a signed-in Google account has no Firestore user profile yet.
   - Users pick a profile photo via Android Photo Picker, enter a unique `@username` (validated for lowercase alphanumeric/underscore format), display name, and short bio, then tap **Launch Profile**.
3. **Home Feed & Stories Screen**:
   - **Top App Bar**: Clean `SM SMART` wordmark styled with a blue-purple accent mark on the left, plus a **Direct Messages** button with live unread badge on the right.
   - **Stories Tray**: Horizontal row starting with **"Your Story"** (`+` badge to publish a story) followed by circular avatars wrapped in a vibrant blue-to-violet gradient ring for unseen stories. Tapping opens the full-screen **Story Viewer**.
   - **Feed Filter Pills**: Quick toggle between **Discover (All)** and **Following** streams.
   - **Post Cards**: Author avatar, display name, `@handle`, timestamp, follow quick-pill (if not already followed), full-width photo or inline **ExoPlayer** video player with mute/play controls, interactive action bar (**Like** with spring heart animation + count, **Comment** + count, **Share/Copy Caption**), and caption preview. Double-tapping media triggers a floating heart burst and likes the post.
4. **Full-Screen Story Viewer**:
   - Edge-to-edge dark cinema scrim so photos and videos pop, segmented auto-advancing progress bars along the top, author header with relative time, tap left/right edges to jump stories, press-and-hold to pause, optional caption pill at bottom, and delete option for the story's author.
5. **Comments Bottom Sheet**:
   - Modal Material 3 bottom sheet anchored to any post, displaying real-time comments with author avatars, `@handles`, timestamps, author-only delete action, and an IME-aware composer bar with instant submit validation.
6. **Search & Explore Screen**:
   - Pinned rounded pill search bar filtering users live by `@username` or display name.
   - Displays matching user rows (avatar, name, `@handle`, bio snippet, and one-tap **Follow / Following** button).
   - When the query is empty, shows a **Suggested Creators** carousel and a 3-column **Explore Visual Grid** of recent community photos and video posts (with video play-badge indicators).
7. **Create Post / Story Screen**:
   - Segmented mode switcher: **Feed Post** vs **24h Story**, and media type switcher: **Photo** vs **Video URL**.
   - **Photo Mode**: Opens the zero-permission Android Photo Picker, displays a live cropped preview, and compresses the image automatically before saving.
   - **Video URL Mode**: Accepts a valid `https://` video stream URL, provides quick sample/format validation, lets the user pick a custom cloud thumbnail photo (optional), and previews playback before publishing.
   - Includes a caption field with character counter and a gradient primary **Publish** CTA with progress feedback.
8. **Messages Inbox & Private Chat Thread**:
   - **Inbox**: Lists all active 1-on-1 conversations ordered by most recent message, showing partner avatar, name, last message preview, timestamp, and unread indicator dot, plus a **"New Message"** button to pick any user and start chatting.
   - **Chat Thread**: Real-time bidirectional message list with royal blue-purple gradient outgoing bubbles (white text) and crisp tinted-frost incoming bubbles (dark slate text), optional photo attachment sharing, day/time labels, and an inset-aware input bar.
9. **Notifications / Activity Center**:
   - Real-time chronological list of activity items: **Likes** (heart icon), **Comments** (chat bubble), **Follows** (person-add icon), and **Direct Messages** (mail/send icon).
   - Unread items carry a subtle lavender-tinted highlight and blue-violet dot; tapping marks the item read and navigates directly to the target post, user profile, or chat thread. Includes a **"Mark all read"** header action and a clear prompt to enable Android status-bar alerts on Android 13+.
10. **Profile & Edit Profile Screens**:
    - Header with avatar (tappable to view active story if present), display name, `@handle`, bio, and 3-column metrics (**Posts**, **Followers**, **Following**).
    - Own profile shows **Edit Profile** and **Sign Out** actions; another user's profile shows **Follow / Following** and **Message** buttons.
    - Tabbed **Posts** and **Videos** 3-column thumbnail grid below; tapping any tile opens the full **Post Detail** view.

### Visual Identity & Theme

- **Aesthetic Direction**: High-craft **Modern Editorial White** with disciplined **Royal Blue-Purple** energy — airy whitespace, razor-sharp 1dp hairline dividers, elevated rounded cards, and saturated blue-to-violet accents reserved strictly for primary actions, active story rings, and outgoing chat bubbles.
- **Color Palette (Material 3 Light Color Scheme)**:
  - `background` / `surface`: `#FFFFFF` (Pure Crisp White)
  - `surfaceContainerLow`: `#F7F8FD` (Cool Alabaster Tint for cards and search bars)
  - `surfaceContainer`: `#EEF0FA` (Soft Periwinkle Surface for incoming chat bubbles & chips)
  - `primary`: `#4F46E5` (Royal Indigo — primary buttons, active tabs, links)
  - `secondary`: `#7C3AED` (Vivid Amethyst Violet — gradient partner, story rings, unread dots)
  - `tertiary`: `#2563EB` (Electric Cobalt Blue — video badges, secondary highlights)
  - `primaryContainer`: `#E8EAFF` / `onPrimaryContainer`: `#1E1B4B`
  - `onSurface`: `#0F172A` (Deep Ink Slate — high-contrast readable copy)
  - `onSurfaceVariant`: `#64748B` (Muted Cool Slate — timestamps, `@handles`, secondary labels)
  - `outlineVariant`: `#E2E6F3` (Subtle cool hairline borders)
  - `error` / Like Accent: `#E11D48` (Crisp Rose Red for likes and destructive actions)
- **Typography & Hierarchy**:
  - Bundled locally via `font-util` (no runtime downloadable fonts): **Plus Jakarta Sans** (Bold/SemiBold for wordmark, screen headers, display counts, usernames) paired with **Inter** (Regular/Medium for captions, chat messages, bios, metadata).
  - Strict `sp` scaling and generous line height for effortless scanning.
- **Component Styling, Motion & Visual Polish**:
  - Custom adaptive launcher icon designed with a crisp geometric blue-purple **SM** monogram on a white/indigo layered icon.
  - Custom bundled hero artwork for the Welcome screen and tasteful empty-state illustrations when a feed, inbox, or notifications tab has no items yet.
  - Spring-based animations (`spring()`) for like hearts, follow toggles, story ring transitions, and bottom sheet reveals; full edge-to-edge `WindowInsets` support across status bar, gesture bar, and soft keyboard (IME).

---

## 3. Key Product Decisions & Trade-Offs

- **Decision 1: Authentication via Google Sign-In + In-App Profile Onboarding**
  - *Chosen Approach*: Firebase Authentication powered by Jetpack Credential Manager (`GetSignInWithGoogleOption` + silent `GetGoogleIdOption` auto-restore), paired with a mandatory one-time username/bio/avatar onboarding screen for new users.
  - *Why*: Aligns with the automatically provisioned Firebase Auth backend in this environment, eliminates password-reset friction, ensures verified unique identities (`uid`), and still gives every user a full social media account creation experience (`@handle`, avatar, bio).
  - *Alternatives Considered*: Email/password or anonymous auth were excluded because they are unprovisioned in this environment and prohibited for multi-user cloud security.

- **Decision 2: Cloud-Synced Compressed Photos + Streamable Video URLs with Media3**
  - *Chosen Approach*: Picked photos are decoded, center-scaled (max 960px for posts/stories, 360px for avatars), JPEG-compressed, and stored as compact Base64 data URIs inside Cloud Firestore documents (< 350 KB, well inside Firestore's 1 MiB document cap). Video posts and stories store a validated `https://` stream URL alongside an optional compressed cloud cover thumbnail, played via AndroidX Media3 ExoPlayer.
  - *Why*: Delivers 100% real cross-device cloud sync for photos, avatars, stories, and video metadata/thumbnails using only provisioned Cloud Firestore—zero external storage bucket setup required—while providing real smooth video playback.
  - *Alternatives Considered*: Firebase Storage (requires manual console setup not provisioned automatically) and local-only video URIs (cannot be viewed by other users on different devices).

- **Decision 3: Zero-Trust Multi-User Firestore Architecture**
  - *Chosen Approach*: Flat, query-optimized top-level collections (`users`, `posts`, `stories`, `follows`, `chats`, `notifications`) with subcollections for `likes`, `comments`, and `messages`. Participant IDs (`participantUids`) are denormalized onto chat messages so Firestore Security Rules authorize every read/write without costly parent document lookups.
  - *Why*: Supports real-time snapshot listeners across all screens, enforces strict per-user ownership (users can only edit/delete their own profiles, posts, stories, and comments; private chats are readable/writable strictly by the two participants), and stays cleanly within Firestore quota and rule complexity limits.

- **Decision 4: Real-Time In-App Notifications + Local Android Alerts**
  - *Chosen Approach*: Social actions (like, comment, follow, direct message) write a scoped notification document to `notifications` targeting `recipientId`. An active Firestore snapshot listener updates the in-app **Activity Center** and unread badge instantly and triggers a local `NotificationCompat` alert when new items arrive.
  - *Why*: Works out of the box with zero external push server infrastructure while delivering immediate visual and system-tray feedback.

---

## 4. Technical Architecture & Data Strategy *(Technical Reference)*

### System & Component Architecture

```text
┌────────────────────────────────────────────────────────────────────────────┐
│                        JETPACK COMPOSE UI LAYER                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  ┌────────────────┐  │
│  │ Auth & Setup │  │ Feed/Stories │  │ Search/Create│  │ Chat & Alerts  │  │
│  │ (Cred. Mgr)  │  │ (ExoPlayer)  │  │ (PhotoPicker)│  │ (NotifCompat)  │  │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘  └───────┬────────┘  │
│         └─────────────────┴────────┬────────┴──────────────────┘           │
│                                    ▼ (StateFlow<UiState>)                  │
├────────────────────────────────────────────────────────────────────────────┤
│                       USER-SCOPED VIEWMODEL LAYER                          │
│         (Scoped via key(uid) + viewModelFactory for safe sign-out)         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  ┌────────────────┐  │
│  │ AuthViewModel│  │ FeedViewModel│  │SocialViewMod.│  │ Chat/Notif VM  │  │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘  └───────┬────────┘  │
│         └─────────────────┴────────┬────────┴──────────────────┘           │
│                                    ▼ (Flow / suspend Result<T>)            │
├────────────────────────────────────────────────────────────────────────────┤
│                     DATA & MEDIA REPOSITORY LAYER                          │
│  ┌─────────────────────┐  ┌─────────────────────┐  ┌────────────────────┐  │
│  │ AuthRepository      │  │ SocialRepository    │  │ MediaCodecHelper   │  │
│  │ (FirebaseAuth +     │  │ (Users, Posts,      │  │ (Bitmap resize &   │  │
│  │  CredentialManager) │  │  Stories, Follows,  │  │  JPEG Base64 codec)│  │
│  └──────────┬──────────┘  │  Chats, Alerts)     │  └────────────────────┘  │
│             │             └──────────┬──────────┘                          │
├─────────────┼────────────────────────┼─────────────────────────────────────┤
│             ▼                        ▼                                     │
│   ┌───────────────────┐    ┌───────────────────────────────────────────┐   │
│   │   Firebase Auth   │    │  Cloud Firestore (Named Database ID)      │   │
│   │ (Google Provider) │    │  Zero-Trust Rules + Local Emulator Tests  │   │
│   └───────────────────┘    └───────────────────────────────────────────┘   │
└────────────────────────────────────────────────────────────────────────────┘
```

### Firestore Database Schema & Security Model

All Firestore access uses the provisioned named database (`R.string.firestore_database_id`) and server-generated timestamps (`FieldValue.serverTimestamp()`):

- **`users/{uid}`**: `uid`, `username`, `usernameLower`, `displayName`, `displayNameLower`, `bio`, `avatarData`, `followersCount`, `followingCount`, `postsCount`, `createdAt`, `updatedAt`.
  - *Rules*: Signed-in users can read profiles; only `request.auth.uid == uid` can create/edit profile fields (counter updates validated cleanly via scoped rules).
- **`posts/{postId}`**: `authorId`, `authorName`, `authorUsername`, `authorAvatarData`, `mediaType` (`"PHOTO"` | `"VIDEO"`), `imageData` (photo or video thumbnail), `videoUrl` (optional `https://` URL), `caption`, `likesCount`, `commentsCount`, `createdAt`.
  - *Subcollection* **`posts/{postId}/likes/{uid}`**: `userId`, `createdAt` (only `uid` can create/delete their own like).
  - *Subcollection* **`posts/{postId}/comments/{commentId}`**: `postId`, `authorId`, `authorName`, `authorUsername`, `authorAvatarData`, `text`, `createdAt` (any signed-in user can create with their own `authorId`; only comment author can delete).
- **`stories/{storyId}`**: `authorId`, `authorName`, `authorUsername`, `authorAvatarData`, `mediaType` (`"PHOTO"` | `"VIDEO"`), `imageData`, `videoUrl`, `caption`, `viewerIds` (list of UIDs), `createdAt`, `expiresAt` (24 hours ahead).
  - *Rules*: Signed-in users can read active stories; only `authorId` can create/delete; signed-in users can append only their own `uid` to `viewerIds`.
- **`follows/{followerId}_{targetId}`**: `followerId`, `targetId`, `createdAt`.
  - *Rules*: Signed-in users can read; only `followerId == request.auth.uid` can create/delete (preventing self-follows).
- **`chats/{chatId}`** (deterministic ID `min(uidA, uidB)_max(uidA, uidB)`): `participantUids` (2-element list), `participantNames`, `participantAvatars`, `lastMessage`, `lastSenderId`, `lastMessageAt`, `unreadByUid` (map).
  - *Subcollection* **`chats/{chatId}/messages/{messageId}`**: `chatId`, `senderId`, `participantUids` (denormalized for zero-`get()` rules), `text`, `imageData` (optional), `createdAt`.
  - *Rules*: Strictly private—only users whose `request.auth.uid` is in `participantUids` can read or write messages.
- **`notifications/{notificationId}`**: `recipientId`, `actorId`, `actorName`, `actorUsername`, `actorAvatarData`, `type` (`"LIKE"` | `"COMMENT"` | `"FOLLOW"` | `"MESSAGE"`), `targetId` (postId / chatId / actorId), `previewText`, `isRead`, `createdAt`.
  - *Rules*: Only `recipientId == request.auth.uid` can read, mark read, or delete; any signed-in user can create a notification where `actorId == request.auth.uid` and `actorId != recipientId`.

### Interactive Component & State Mapping

- **Auth & Session Lifecycle**: `AuthViewModel` observes `FirebaseAuth.authStateFlow` and fetches `users/{uid}`. Transitions cleanly across `CheckingSession` → `SignedOut` → `NeedsProfileSetup` → `Ready(profile)`. Wrapping the signed-in shell in `key(uid)` guarantees zero cross-account data leaks on account switch or sign-out.
- **Optimistic Social Actions with Error Recovery**: Liking a post, following a user, or marking notifications read updates local UI state immediately and executes a Firestore write returning `Result<Unit>`. If a network or rule error occurs, the repository logs a structured error via `handleFirestoreError`, reverts optimistic UI state, and surfaces a non-blocking Snackbar message.
- **Input Validation Parity**: Every form (Onboarding `@username` & bio, Create Post caption & `https://` video URL, Comment input, Chat message input) enforces the exact same length, character, and URL format constraints on the client that `firestore.rules` validates on the server—preventing rejected writes and runtime crashes.
- **Media Loading & ExoPlayer Lifecycle**: Custom Coil `ImageLoader` / Base64 bitmap decoder caches decoded avatars and photos cleanly in memory. `VideoPlayerCard` manages a single scoped `ExoPlayer` instance tied to `DisposableEffect` and lifecycle visibility so videos pause and release cleanly when scrolled off-screen or backgrounded.

### Key Execution Sequence (Once Approved)

1. **Firebase Provisioning & Rules Verification**: Configure unique `applicationId`, provision Firebase Auth (Google Sign-In) + Cloud Firestore, write `firebase-blueprint.json` and `firestore.rules`, verify all security rules locally against the Firestore emulator via `firestore.test.js`, and deploy verified rules.
2. **Design System & Visual Assets**: Install `Plus Jakarta Sans` and `Inter` via `font-util`, generate custom adaptive launcher icon and welcome/empty-state illustrations, and build the Material 3 white and blue-purple theme.
3. **Core Feature Implementation**: Build the repository layer, user-scoped ViewModels, and all 10 screens/sheets (Auth, Onboarding, Home Feed & Stories, Story Viewer, Comments Sheet, Search & Explore, Create Post/Story, Inbox & Private Chat, Notifications + Local Alerts, Profile & Edit Profile).
4. **Build & Parity Verification**: Run full Kotlin compilation and code-to-rules parity checks to ensure a crash-free, production-ready APK.
