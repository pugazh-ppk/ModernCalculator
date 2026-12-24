# Modern Calculator

A modern Android calculator application developed using Kotlin and XML in Android Studio. The application features a dark-themed interface, rounded buttons, purple operator keys, and an interactive calculator display.

## Project Overview

Modern Calculator is a simple Android application designed to perform everyday mathematical calculations. This project demonstrates Android UI development, event handling, dynamic button creation, and arithmetic logic using Kotlin.

## Features

- Addition (+)
- Subtraction (−)
- Multiplication (×)
- Division (÷)
- Percentage (%)
- Decimal calculations
- Positive and negative number switching (±)
- All Clear (AC)
- Backspace (⌫)
- Calculation expression display
- Dark-themed user interface
- Rounded calculator buttons
- Error display for division by zero

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Application logic and calculations |
| XML | User interface layout |
| Android Studio | Development environment |
| Android SDK | Android application development |
| LinearLayout | Calculator screen and keypad layout |
| GradientDrawable | Rounded button backgrounds |
| Gradle | Build and dependency management |

## Application Design

The application uses a modern dark interface with:

- Dark navy background
- Purple mathematical operator buttons
- Rounded number and function buttons
- Large, right-aligned result display
- Separate expression display
- Four-column calculator keypad

## Calculator Keypad

| AC | ± | % | ÷ |
|---|---|---|---|
| 7 | 8 | 9 | × |
| 4 | 5 | 6 | − |
| 1 | 2 | 3 | + |
| ⌫ | 0 | . | = |

## Project Structure

```text
ModernCalculator/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/pycompany/moderncalculator/
│   │   │   │       └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   ├── drawable/
│   │   │   │   ├── mipmap/
│   │   │   │   └── values/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## Source Code Explanation

### 1. activity_main.xml

Defines the main calculator screen using a vertical LinearLayout.

The layout contains:

- Application title
- Expression TextView
- Result display TextView
- Keypad container
- Dark background and spacing

### 2. MainActivity.kt

Contains the main application logic and handles user interactions.

#### onCreate()

Initializes the calculator layout, connects the display components, and dynamically creates the calculator buttons.

#### handleKey()

Handles button clicks and performs actions such as:

- Entering numbers
- Selecting mathematical operators
- Clearing the display
- Deleting the last digit
- Adding decimal points
- Switching number signs
- Calculating percentages
- Displaying results

#### calculate()

Performs arithmetic operations based on the selected operator.

#### format()

Formats numerical results to display up to eight decimal places and returns an error for non-finite results.

#### dp()

Converts density-independent pixels into pixels for button spacing and corner radius.

### 3. GradientDrawable

Used to customize the calculator buttons with rounded corners and different background colors for numbers, operators, and function keys.

### 4. AndroidManifest.xml

Contains the Android application configuration and activity declaration.

### 5. build.gradle.kts

Manages the Android application build configuration, SDK settings, and dependencies.

## How the Calculator Works

1. The user enters a number using the keypad.
2. The user selects a mathematical operator.
3. The application stores the first operand.
4. The user enters the second operand.
5. The user presses the equal button.
6. The calculation logic evaluates the operation.
7. The result appears on the display.

## Installation and Setup

### Prerequisites

- Android Studio
- Android SDK
- Android Emulator or compatible Android device
- Internet connection for the initial Gradle dependency download

### Steps to Run

1. Download or clone the project repository.
2. Open Android Studio.
3. Select **Open** and choose the project folder.
4. Wait for Gradle Sync to complete.
5. Select an available Android emulator or connected device.
6. Click the Run button.
7. The calculator application will launch on the selected device.

## How to Use

- Press number buttons to enter values.
- Press an operator to select an operation.
- Enter the next number.
- Press `=` to calculate the result.
- Press `AC` to reset the calculator.
- Press `⌫` to delete the last digit.
- Press `±` to change the number's sign.
- Press `%` to divide the current value by 100.
- Press `.` to enter a decimal number.

## Example Calculations

| Input | Expected Output |
|---|---|
| 10 + 5 = | 15 |
| 20 − 8 = | 12 |
| 6 × 4 = | 24 |
| 100 ÷ 5 = | 20 |
| 25 % | 0.25 |
| 5.5 + 2.5 = | 8 |
| 10 ÷ 0 = | Error |

## Concepts Implemented

- Android Activity lifecycle
- XML-based UI development
- Kotlin programming
- Dynamic UI creation
- Click event handling
- Conditional statements
- Arithmetic operations
- Custom button styling
- Number formatting
- Basic error handling

## Future Enhancements

- Scientific calculator functions
- Calculation history
- Memory functions
- Light and dark theme switching
- Button animations
- Advanced mathematical expressions
- Landscape mode optimization

## Project Objective

To develop a functional and visually modern Android calculator while gaining practical experience in Kotlin, XML, Android Studio, UI design, and event-driven programming.

## Author

YUVARAJESHWARI S

Electronics and Communication Engineering

## Project Status

Development version — core calculator UI and arithmetic logic implemented. Build verification and testing pending.
