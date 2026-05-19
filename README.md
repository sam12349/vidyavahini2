# Vidya-Vahini(Transport) 🚌📱

Vidya-Vahini is a hardware-independent, real-time, community-driven student transit monitoring mobile platform designed to eliminate vehicle schedule ambiguity, route opacity, and wait-time anxiety within regional and peripheral institutional transport networks.

Unlike traditional fleet management systems that depend on mounting expensive tracking hardware into every vehicle, Vidya-Vahini leverages a completely software-based approach. It shifts telemetry generation directly to a decentralized, crowdsourced student layer—transforming active commuting student smartphones into dynamic tracking nodes.

---

## 🚀 Problem Statement & Core Value

Reliable and predictable institutional transport is vital for ensuring student safety and attendance. However, regional transport fleets frequently suffer from arbitrary route diversions, unexpected mechanical breakdowns, and schedule desynchronization. High capital expenditure prevents budget-conscious educational institutes from deploying traditional physical GPS tracking modules.

**Vidya-Vahini resolves this infrastructure barrier by:**
* **Eliminating Hardware Costs:** No physical IoT tracking modules or expensive server-polling telemetry packages are required.
* **Community-Led Crowdsourcing:** Uses active student commuters already on board to manually submit location milestone updates ("Pings").
* **Reducing Wait-Time Ambiguity:** Downstream peers waiting at unmonitored road junctions receive instant ETA modifications and progress updates.
* **Environmental Impact Awareness:** Computes and displays fractional carbon savings to encourage sustainable multi-passenger transport over private travel.

---

## ✨ Features

### 👨‍🎓 Student Passenger Module
* **Secure Authentication:** Robust user registration and account authorization handled via the Firebase Authentication framework.
* **Interactive Route Menu:** A clean, elevated vertical listing catalog of all active institutional transit paths.
* **Live Tracking Dashboard:** Real-time milestone tracker illustrating current vehicle progress checkpoint status.
* **Crowdsourced Telemetry Action ("Ping Bus"):** Single-tap button allowing active passengers to update the vehicle's position instantly.
* **Dynamic ETA Countdown:** Interactive clock displaying estimated minutes remaining before destination arrival.
* **Personalized Eco-Dashboard:** Tracks cumulative eco-contribution points and fractional carbon reduction savings ($0.5\text{ kg}$ of $CO_2$ saved per milestone checkout).

### 🚨 Peer Security Framework
* **One-Touch "Peer SOS":** Instantly broadcasts route-wide warnings to downstream peers during mechanical breakdowns or unexpected delays.
* **State-Driven Interface Theme Swapping:** Changes the entire UI to a highly visible alert theme (`0xFFFFEBEE` container base / `0xFFC62828` typography) upon emergency trigger.

---

## 🛠️ Tech Stack & Architecture

* **Language:** [Kotlin](https://kotlinlang.org/) (100%)
* **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Native Declarative UI)
* **Architecture Pattern:** MVVM (Model-View-ViewModel) utilizing Unidirectional Data Flow (UDF)
* **Backend Utilities:** * **Firebase Authentication:** Secure multi-role profile gating.
  * **Firebase Firestore:** Low-latency NoSQL real-time document synchronization database.
* **Design Guidelines:** Material Design 3 (M3) Standards.

💻 Installation & Setup
InstructionsTo get a local copy of this project up and running on your machine, follow these steps:PrerequisitesAndroid Studio (Ladybug or newer recommended)Android SDK API Level 26 or higherGradle 8.0+Setup StepsClone the Repository:Bashgit clone [https://github.com/yourusername/Vidya-Vahini.git](https://github.com/yourusername/Vidya-Vahini.git)
Firebase Backend Setup:Go to the Firebase Console.Create a new project named Vidya-Vahini.Add an Android App to the project utilizing your app package name.Download the google-services.json config file and place it into your project's /app root directory.Enable Email/Password Authentication and launch a Cloud Firestore instance.Build the Application:Open the project inside Android Studio.Allow Gradle to download and sync dependencies automatically.Click Run (Shift + F10) to compile and deploy the system on your target device or emulator.📐 Algorithmic Computation FormulationsTelemetry Mitigation Mechanics$$\text{Updated ETA} = \text{Baseline Route Duration} - \left(\sum \text{Successful Telemetry Pings} \times \text{Checkpoint Milestone Weight Factor}\right)$$Environmental Offset Accumulation$$\text{Net Carbon Reduction } (CO_2) = \text{Cumulative User Pings} \times 0.5\text{ kg per update milestone}$$
