<div align="center">

# 📱 Multi-Activity Android App

### **A Beginner-Friendly Android Application built with Kotlin & XML**

*Turn simple logic into interactive Android experiences — Calculator, Factorial & Even/Odd Checker in one app.*

<br/>

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android Studio](https://img.shields.io/badge/IDE-Android%20Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white)](https://developer.android.com/studio)
[![XML](https://img.shields.io/badge/UI-XML%20Layouts-F80000?style=for-the-badge&logo=xml&logoColor=white)](https://developer.android.com/develop/ui/views/layout/declaring-layout)

<br/>

[![GitHub](https://img.shields.io/badge/GitHub-your--username-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/your-username/MultiActivityApp)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)
[![API](https://img.shields.io/badge/Min%20SDK-API%2021-brightgreen?style=for-the-badge&logo=android)](https://developer.android.com/about/versions/lollipop)
[![Multi Activity](https://img.shields.io/badge/Pattern-Multi%20Activity-blue?style=for-the-badge)](https://developer.android.com/guide/components/activities/intro-activities)

</div>

---

## 📖 Project Overview

This is a **Multi-Activity Android Application** developed in **Android Studio** using **Kotlin** as the programming language and **XML** for UI design. The app consists of three separate activities, each performing a different task:

- 🔢 **Basic Calculator** — Performs addition, subtraction, multiplication, and division
- ❗ **Factorial Calculator** — Calculates the factorial of any non-negative integer
- 🔁 **Even / Odd Checker** — Determines whether a given number is even or odd

The app is designed to be simple, clean, and easy to understand — making it a great learning project for Android beginners.

---

## ✨ Features

- ✅ **Basic Calculator** with support for `+`, `-`, `*`, `/` operations and an `AC` (All Clear) button
- ✅ **Factorial Calculator** using a loop-based logic in Kotlin
- ✅ **Even / Odd Checker** using the modulus (`%`) operator
- ✅ Navigation between activities using **Intents**
- ✅ User interactions handled with **Button Click Events** and **OnClickListener**
- ✅ Clean white background UI — simple and distraction-free
- ✅ Beginner-friendly code structure with clear separation of concerns

---

## 🛠️ Technologies Used

| Technology | Details |
|---|---|
| **Language** | Kotlin |
| **UI Design** | XML Layouts |
| **IDE** | Android Studio |
| **Min SDK** | API 21 (Android 5.0 Lollipop) |
| **Navigation** | Android Intents |
| **Event Handling** | OnClickListener / Button Click Events |

---

## 📂 Project Structure

```
MultiActivityApp/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/multiactivityapp/
│   │       │   ├── MainActivity.kt          # Home screen with navigation buttons
│   │       │   ├── SecondActivity.kt        # Factorial Calculator logic
│   │       │   └── ThirdActivity.kt         # Even / Odd Checker logic
│   │       │
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml    # Basic Calculator UI
│   │       │   │   ├── activity2_main.xml   # Factorial Calculator UI
│   │       │   │   └── activity3_main.xml   # Even / Odd Checker UI
│   │       │   │
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       ├── colors.xml
│   │       │       └── themes.xml
│   │       │
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle
│
└── build.gradle
```

---

## 🚀 Getting Started

Follow these steps to run the project on your local machine:

### Prerequisites

- Android Studio installed ([Download here](https://developer.android.com/studio))
- Android device or emulator running Android 5.0 (API 21) or higher
- Basic knowledge of Kotlin and Android development

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/MultiActivityApp.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Click on `File` → `Open`
   - Navigate to the cloned folder and select it

3. **Sync Gradle**
   - Android Studio will automatically prompt you to sync Gradle
   - Click `Sync Now` if prompted

4. **Run the App**
   - Connect an Android device via USB **or** start an emulator
   - Click the ▶️ **Run** button (or press `Shift + F10`)
   - Select your device and the app will launch

---

## ⚙️ How It Works

### 🏠 MainActivity — Basic Calculator
- The **main screen** acts as a calculator with number buttons (0–9), operator buttons (`+`, `-`, `*`, `/`), an equals (`=`) button, and an `AC` button to clear all input.
- Tapping operator and number buttons builds the expression on screen.
- Pressing `=` evaluates the expression and displays the result.
- Pressing `AC` resets everything.
- Navigation buttons on the main screen use **Intents** to open `SecondActivity` and `ThirdActivity`.

```kotlin
// Example: Navigate to Second Activity using Intent
val intent = Intent(this, SecondActivity::class.java)
startActivity(intent)
```

---

### ❗ SecondActivity — Factorial Calculator
- The user enters a number and clicks the **Calculate** button.
- The app uses a **loop** to compute the factorial of the number.
- The result is displayed directly on the screen.

```kotlin
// Factorial logic using a loop
fun factorial(n: Int): Long {
    var result = 1L
    for (i in 1..n) {
        result *= i
    }
    return result
}
```

---

### 🔁 ThirdActivity — Even / Odd Checker
- The user types a number and clicks the **Check** button.
- The app uses the **modulus operator (`%`)** to determine if the number is even or odd.
- The result (e.g., `"42 is Even"` or `"7 is Odd"`) is displayed on screen.

```kotlin
// Even / Odd logic using modulus
if (number % 2 == 0) {
    resultText.text = "$number is Even"
} else {
    resultText.text = "$number is Odd"
}
```

---

## 📸 Screenshots

> *Screenshots will be added once the app is running on a device/emulator.*

| Main Screen (Calculator) | Factorial Calculator | Even / Odd Checker |
|:---:|:---:|:---:|
| `[Screenshot Here]` | `[Screenshot Here]` | `[Screenshot Here]` |

---

## 🔮 Future Improvements

Here are some features that can be added to make the app even better:

- [ ] Add a **navigation drawer** or **bottom navigation bar** for smoother activity switching
- [ ] Add **input validation** to handle edge cases (e.g., negative factorial, division by zero)
- [ ] Support **decimal numbers** in the calculator
- [ ] Add **animations** during activity transitions
- [ ] Improve the **UI design** with Material Design components
- [ ] Add a **history log** to store previous calculations
- [ ] Add **dark mode** support
- [ ] Write **Unit Tests** for calculator and factorial logic

---

## 🤝 Contributing

Contributions are welcome! If you'd like to improve this project:

1. Fork the repository
2. Create a new branch (`git checkout -b feature/your-feature-name`)
3. Make your changes and commit (`git commit -m 'Add some feature'`)
4. Push to the branch (`git push origin feature/your-feature-name`)
5. Open a **Pull Request**

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

---

## 👨‍💻 Author

**Rishi Jain**
- 🎓 Student / Android Developer
- 📧 Email: rishijain30a@gmail.com
- 🐙 GitHub: [@rishijain544](https://github.com/rishijain544)
- 💼 LinkedIn: [Rishi Jain](https://www.linkedin.com/in/rishi-jain-837b75312/)

---

<div align="center">

⭐ **If you found this project helpful, please give it a star!** ⭐

Made with ❤️ using Kotlin and Android Studio

</div>
