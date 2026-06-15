# ⚡ Flash Cart — Fullstack Grocery E-Commerce App

A premium, fullstack e-commerce Android application for grocery delivery. This repository features a reactive **Android Frontend** built with Jetpack Compose and a self-contained **Node.js Express Backend** complete with a Web Admin Dashboard for dynamic catalog management.

---

## 🚀 Repository Description (For GitHub Field)
> A fullstack grocery delivery Android application built using Jetpack Compose, Retrofit, and Kotlinx Serialization, connected to a local Node.js Express backend and Web Admin Dashboard.

---

## ✨ Features

### 📱 Android Mobile Client
- **Dynamic Category Browsing:** Loads 12+ categories dynamically from the backend API.
- **Responsive Adaptive Layout:** Handled using fluid column sizing and responsive spans, looking great on any screen size.
- **Reactive State Management:** Utilizes unidirectional data flow (MVI/MVVM) via `StateFlow` and Compose `MutableState`.
- **E-Commerce Cart Management:** Dynamic add/remove cart actions with automatic 25% discount logic, handling fees, and subtotal calculations.
- **Robust Networking:** Connected to local endpoints using Retrofit, OkHttp, and Kotlinx Serialization converters.

### 💻 Web Admin Dashboard & Backend
- **Express API:** Custom endpoints for product listings (`GET /api/items`), creating items (`POST /api/items`), and deleting items (`DELETE /api/items/:name`).
- **Premium Admin Interface:** Dark-themed glassmorphism panel served at `http://localhost:3000/` using vanilla HTML5/CSS3.
- **JSON Local Database:** Light, cross-platform local database initialized with 36 default product items.

---

## 🛠️ Tech Stack

### Android Frontend
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3)
- **Navigation:** Jetpack Compose Navigation
- **Networking:** Retrofit 2 & OkHttp 3
- **Serialization:** Kotlinx Serialization
- **Asynchronous Flow:** Kotlin Coroutines (Safe nullable Job cancellations)

### Backend API & Web Panel
- **Runtime:** Node.js (v22+)
- **Framework:** Express.js (REST API)
- **CORS Handler:** Cors middleware
- **Styling:** Vanilla CSS3 (Custom radial gradients, grid layouts, transitions, custom scrollbars)

---

## 📦 Setup & Installation

### 1. Run the Backend Server
Make sure you have [Node.js](https://nodejs.org/) installed:
1. Open a terminal and navigate to the `backend/` directory:
   ```bash
   cd backend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the server:
   ```bash
   npm start
   ```
   *The server is now running at `http://localhost:3000`. You can visit this address in your browser to manage products.*

### 2. Run the Android Frontend
1. Open **Android Studio** and click **File > Open**. Select the project's root folder.
2. Wait for the Gradle sync to complete.
3. Open the **Device Manager** (**Tools > Device Manager**) and launch your Android Emulator.
4. Ensure `app` is selected, and click the green **Run (Play)** button (`Shift + F10`) to build and launch the app.
*(The client automatically connects to the emulator gateway `http://10.0.2.2:3000` to access the local server).*

---

## 🛡️ Architecture & Best Practices Demonstrated
- **Encapsulated ViewModel States:** StateFlow variables are exposed as read-only streams (`asStateFlow()`) to guarantee state unidirectionality.
- **Coroutine Runtime Safety:** Background threads handle network tasks and safely coordinate cancellations using nullable references, shielding against uninitialized property errors.
- **String Localization:** Extracted all user-facing strings to `strings.xml` to comply with localization standards.
- **No Global Mutable State:** Navigation parameters and local flags are bound to Compose scopes instead of static global structures.
