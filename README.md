[README.md](https://github.com/user-attachments/files/24581727/README.md)
# 🌿 Cinnamon Processor Calculator

An Android application designed to calculate and distribute payments among cinnamon processing team members. This app handles complex calculations involving different cinnamon types, team expenses, and individual debts to determine each member's take-home amount.

![Android](https://img.shields.io/badge/Platform-Android-green.svg)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)
![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

## 📱 Screenshots

![cal app](https://github.com/user-attachments/assets/97c0a64d-61eb-4fa8-9294-d66cca07e03f)


## ✨ Features

### 🌿 Multi-Type Cinnamon Calculation
- Supports **4 cinnamon types**: C4, C5, H1, H2
- Individual weight, price, and tar calculations for each type
- Formula: `Price × (Weight - Tar)`
- Automatic 15% deduction and equal division

### 💰 Team Expense Management
- **Food expenses**
- **Coconut expenses**
- **Bills**
- **Transport costs**
- **Other miscellaneous expenses**
- Real-time total calculation

### 👥 Team Distribution System
- Flexible team size configuration
- Per-person share calculation
- Individual debt deduction
- Optional member names
- Clear breakdown of final amounts

### 🎨 User Interface
- Clean, intuitive step-by-step workflow
- Modern Material Design
- Card-based layout
- Color-coded sections (Green, Orange, Blue, Purple)
- Responsive design for all screen sizes
- Real-time calculation results

## 📐 Calculation Workflow

### Step 1: Cinnamon Processing
```
C4 Value = Price × (Weight - Tar)
C5 Value = Price × (Weight - Tar)
H1 Value = Price × (Weight - Tar)
H2 Value = Price × (Weight - Tar)

Total Price = Sum of all values
After 15% Deduction = Total Price × 0.85
Team Share = After 15% Deduction ÷ 2
```

### Step 2: Expense Deduction
```
Total Expenses = Food + Coconut + Bills + Transport + Others
Money Left = Team Share - Total Expenses
```

### Step 3: Per Person Calculation
```
Per Person Share = Money Left ÷ Team Size
```

### Step 4: Final Distribution
```
Individual Take-Home = Per Person Share - Personal Debt
```

## 🚀 Getting Started

### Prerequisites
- **Android Studio** Arctic Fox (2020.3.1) or newer
- **JDK** 8 or higher
- **Android SDK** API 24+ (Android 7.0+)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/cinnamon-processor-calculator.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory
   - Click "OK"

3. **Sync Gradle**
   - Wait for Android Studio to sync Gradle
   - If prompted, click "Sync Now"

4. **Run the app**
   - Connect your Android device or start an emulator
   - Click the "Run" button (▶️) or press `Shift+F10`

## 📖 Usage Example

### Basic Calculation

**Step 1: Enter Cinnamon Data**
```
C4: Weight = 100 kg, Price = Rs. 500/kg, Tar = 5 kg
C5: Weight = 80 kg, Price = Rs. 600/kg, Tar = 3 kg
H1: 0 (not available)
H2: 0 (not available)
```

**Step 2: Add Expenses**
```
Food: Rs. 5,000
Coconut: Rs. 2,000
Bills: Rs. 1,000
Transport: Rs. 500
Others: Rs. 0
```

**Step 3: Configure Team**
```
Team Size: 4 members
```

**Step 4: Enter Member Details**
```
Member 1 (John): Debt = Rs. 1,000
Member 2 (Mary): Debt = Rs. 500
Member 3 (Peter): Debt = Rs. 0
Member 4 (Sarah): Debt = Rs. 750
```

**Result:**
```
Total Cinnamon Value: Rs. 93,700
After 15% Deduction: Rs. 79,645
Team Share: Rs. 39,822.50
After Expenses: Rs. 31,322.50
Per Person: Rs. 7,830.63

Individual Take-Home:
- John: Rs. 6,830.63
- Mary: Rs. 7,330.63
- Peter: Rs. 7,830.63
- Sarah: Rs. 7,080.63
```

## 🛠️ Built With

- **[Kotlin](https://kotlinlang.org/)** - Programming language
- **[Android SDK](https://developer.android.com/)** - Android development platform
- **[Material Components](https://material.io/develop/android)** - UI components
- **[CardView](https://developer.android.com/jetpack/androidx/releases/cardview)** - Card-based layout
- **[ConstraintLayout](https://developer.android.com/training/constraint-layout)** - Flexible layout

## 📂 Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/cinnamonprocessor/calculator/
│   │   │   └── MainActivity.kt          # Main application logic
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml    # Main UI layout
│   │   │   │   └── team_member_item.xml # Team member input layout
│   │   │   ├── values/
│   │   │   │   ├── colors.xml           # Color definitions
│   │   │   │   ├── strings.xml          # String resources
│   │   │   │   └── styles.xml           # App theme
│   │   │   └── mipmap/                  # App icons
│   │   └── AndroidManifest.xml          # App configuration
│   └── build.gradle                     # Build configuration
└── README.md                            # This file
```

## 🎨 Color Scheme

| Step | Color | Hex Code |
|------|-------|----------|
| Step 1 (Cinnamon) | Green | `#27AE60` |
| Step 2 (Expenses) | Orange | `#E67E22` |
| Step 3 (Team Config) | Blue | `#3498DB` |
| Step 4 (Distribution) | Purple | `#9B59B6` |
| Reset | Red | `#E74C3C` |

## 🔧 Customization

### Change Currency Format
Edit the `formatCurrency()` function in `MainActivity.kt`:
```kotlin
private fun formatCurrency(amount: Double): String {
    return String.format("Rs. %.2f", amount)  // Change "Rs." to your currency
}
```

### Adjust Percentage Deduction
Modify the calculation in `calculateStep1()`:
```kotlin
val after15Percent = totalPrice * 0.85  // Change 0.85 to desired value
```

### Add More Cinnamon Types
1. Add input fields in `activity_main.xml`
2. Declare variables in `MainActivity.kt`
3. Update calculation in `calculateStep1()`

## 🐛 Known Issues

- None at this time

## 📝 TODO / Future Enhancements

- [ ] Save calculation history
- [ ] Export reports to PDF
- [ ] Multi-currency support
- [ ] Cloud backup and sync
- [ ] Analytics dashboard
- [ ] Custom expense categories
- [ ] Photo attachments for records
- [ ] WhatsApp/SMS sharing
- [ ] Dark mode support
- [ ] Multiple language support

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork the repository**
2. **Create a new branch** (`git checkout -b feature/AmazingFeature`)
3. **Commit your changes** (`git commit -m 'Add some AmazingFeature'`)
4. **Push to the branch** (`git push origin feature/AmazingFeature`)
5. **Open a Pull Request**

Please make sure to update tests as appropriate and follow the existing code style.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- Email: your.email@example.com

## 🙏 Acknowledgments

- Thanks to all cinnamon processing teams who provided requirements
- Material Design for excellent UI components
- Android community for helpful resources

## 📞 Support

If you encounter any issues or have questions:

1. Check the [Issues](https://github.com/YOUR_USERNAME/cinnamon-processor-calculator/issues) page
2. Create a new issue with detailed information
3. Contact via email: your.email@example.com

## 📊 Version History

- **v1.0.0** (January 2026)
  - Initial release
  - Multi-type cinnamon calculation
  - Expense management
  - Team distribution system
  - Material Design UI

## 🌟 Show Your Support

Give a ⭐️ if this project helped you!

---

**Made with ❤️ for cinnamon processing teams**
