DocFinder - Healthcare Consultation Booking App
Develop an app that helps users book appointments with doctors, view doctor profiles, and track medical history.

App run / navigation map (working) — UPDATED

1. Launcher: FirstPage (splash)

   - Shows a splash / VideoView when the app starts if a raw resource named `videoview` exists.
   - If the video finishes or is missing, navigates to `LoginPage`.

2. Login: LoginPage (Activity)

   - UI: username (`etUsername`), password (`etPassword`), login button (`btnLogin`).
   - Behavior: basic non-empty validation. On success starts `MainActivity` and finishes `LoginPage`.

3. Main screen: MainActivity (Activity)

   - Hosts a fragment container `@id/fragmentContainer` and a bottom navigation bar (`@id/bottomNav`) with 3 tabs: Home, Bookings, Settings.
   - On first launch `MainActivity` loads `DoctorListFragment` into the container.

4. Doctor list: DoctorListFragment (Fragment)

   - Shows a `RecyclerView` of doctor cards (adapter: `DoctorAdapter`).
   - Data source: `DoctorData.getDoctors()` (hard-coded list in `app/src/main/java/com/prog/DoctorApp/model/DoctorData.kt`).
   - Each card shows: photo (placeholder `R.mipmap.ic_launcher` until you add images), name, specialty, and years of experience.
   - On item tap: creates `DoctorDetailFragment` and passes doctor fields via a `Bundle` (no Parcelable):
     - id, name, specialty, bio, photoRes, experienceYears, qualifications, clinic, fee, phone, email, rating, reviews

5. Doctor profile: DoctorDetailFragment (Fragment)

   - Displays full doctor profile: photo, name, specialty, qualifications, bio, clinic address.
   - Fee, phone and email display use clear labels and dynamic values:
     - Fee shows as `Consultation fees: <fee>`
     - Phone shows as `Phone — <number>` (or "Not provided" if empty)
     - Email shows as `Email — <address>` (or "Not provided" if empty)
   - Review flow: the comment UI is provided in a child `ReviewFragment` (hosted inside `DoctorDetailFragment`):
     - This avoids conflicts with the Activity's fragment container and bottom navigation.
     - A `Write a Review` button (`@id/openReviewButton`) opens the child review UI in `@id/reviewContainer`.
     - The child `ReviewFragment` provides a comment EditText and Save/Cancel buttons. Per syllabus, star ratings were removed and comments are not persisted.
   - Interaction: tapping phone starts the dialer; tapping email opens a mail composer.
   - Booking CTA: `bookAppointmentButton` starts `BookingActivity` and passes the doctor's name (and id if needed).

6. Booking: BookingActivity (Activity)
   - UI: doctor's name, `DatePicker` (min = today, max = today + 30 days), `Spinner` with fixed time slots, and Confirm button.
   - Time slots (clinic rules): 09:00, 10:00, 11:00, 12:00, 13:00, 14:00, 15:00, 16:00, 17:00.
   - On confirm: shows a Toast like "Appointment set on YYYY-MM-DD at 09:00 AM".
   - (Optional) Persistence: bookings are not persisted by default; we can save to SharedPreferences (JSON array) or a DB later.

Key implementation details and current decisions

- Ratings: removed from the app (star-rating UI and persistence disabled).
- Comments: not cached or persisted by default to keep the app syllabus-aligned. The review comment field is provided for user entry but comments are not stored by the app. If you later want transient preservation across rotations consider an Activity-scoped `ViewModel`, or for durable storage integrate a database (Room/SQLite) when moving to the DB integration step.
- Review UI separation: the rating/comment UI was moved into `ReviewFragment` (child fragment) to avoid interfering with the Activity fragment container and the bottom navigation stack.
- Layout fixes: `fragment_doctor_detail.xml` uses `ScrollView` with `android:paddingBottom` and `android:clipToPadding="false"` so the review Save/Cancel buttons can scroll above the bottom nav and not be hidden. `reviewContainer` is initially `gone` and only shown when the review child is added.

Data shapes

- Doctor (model `Doctor`): id (Int), name (String), specialty (String), photoRes (Int), bio (String), experienceYears (Int), qualifications (String), clinic (String), fee (String), phone (String), email (String), rating (Float), reviews (Int)
- Booking (future/persisted shape): doctorId, doctorName, date (yyyy-mm-dd), timeSlot (e.g., "09:00 AM"), createdAt

Where to edit doctor data & photos

- Text / profile content: edit `app/src/main/java/com/prog/DoctorApp/model/DoctorData.kt` — this file holds the hard-coded list of doctors (10 samples). Modify names, specialties, bio, fees, contact info there.
- Photos: add image files to `app/src/main/res/drawable/` (or `mipmap/`) and reference them from `DoctorData.kt` (e.g., `R.drawable.doctor_1`). Until you add images the app uses `R.mipmap.ic_launcher` as placeholder.

Persistence choices (current vs future)

- Current: ratings & review summary are persisted per-doctor in SharedPreferences. Comments are cached in-memory and will be lost on app termination. Bookings are not persisted by default.
- Small-step upgrade (recommended, syllabus-aligned): persist bookings to SharedPreferences as a JSON array under key `bookings` and load them into `BookingsFragment`.
- Long-term/robust: use Room (SQLite) when you need queryable data, indexing, or migrations (suitable for a later syllabus unit).

Build & test notes

- To compile and run locally: open the project in Android Studio, ensure Gradle sync passes, run on an emulator or device.
- Quick check: `./gradlew :app:assembleDebug` will build an APK (I used this to validate compile during development).

Developer notes / next steps (optional)

- If you later want to preserve comments across rotations (but not app restarts) consider using an Activity-scoped `DoctorCommentViewModel`. For durable storage and querying, plan to integrate a database (Room) as the next step.
- Add animated show/hide for the review container and set `reviewContainer` initially `gone` (already done). Consider a small slide/fade animation for better UX.
- Persist bookings and show them in `BookingsFragment` (simple SharedPreferences JSON first, Room later).
- Add drawable placeholders (`doctor_1..doctor_10`) to `res/drawable` for visual variety.

If you'd like, I can implement any of the developer notes above (ViewModel swap, animations, bookings persistence). Just tell me which one to do next.
