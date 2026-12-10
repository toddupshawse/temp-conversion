# Todd Upshaw - Temperature Conversion App

## Project Overview

The Temperature Conversion App is an Android mobile application developed using Kotlin and Android Studio. The application allows users to convert temperatures between Fahrenheit (°F) and Celsius (°C) through a simple, intuitive, and user-friendly interface.

This project was developed as part of the ECPI University Mobile Application Development Performance Assessment.

## Developer
**Todd Upshaw**

## Features

- Convert Fahrenheit to Celsius.
- Convert Celsius to Fahrenheit.
- Display converted temperatures with two decimal places.
- Validate temperature input.
- Display Toast messages when values are outside the permitted ranges.
- Clear temperature input and conversion results.
- Custom application interface and thermometer illustration.
- Single-screen Android application.

## Temperature Conversion Formulas

**Fahrenheit to Celsius**

`(°F - 32) × 5 / 9`

**Celsius to Fahrenheit**

`(°C × 9 / 5) + 32`

## Input Validation

The application enforces the following temperature limits:

| Temperature Unit | Minimum | Maximum |
|---|---:|---:|
| Fahrenheit (°F) | -100 | 250 |
| Celsius (°C) | -75 | 125 |

If a user enters a value outside the permitted range, the application displays a Toast notification.

## Technologies Used

- Android Studio
- Kotlin
- XML Layouts
- Android SDK
- Android Emulator
- Git and GitHub

## Application Structure

- `MainActivity.kt` - Handles user interactions, temperature calculations, input validation, and Toast notifications.
- `activity_main.xml` - Defines the application's user interface.
- `res/drawable/` - Contains application illustrations and graphical resources.
- `AndroidManifest.xml` - Defines application configuration and the main activity.

## Example Conversions

| Conversion | Input | Output |
|---|---:|---:|
| Fahrenheit to Celsius | 32°F | 0.00°C |
| Fahrenheit to Celsius | 212°F | 100.00°C |
| Celsius to Fahrenheit | 0°C | 32.00°F |
| Celsius to Fahrenheit | 100°C | 212.00°F |

## Installation and Execution

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronize.
4. Start an Android Emulator or connect an Android device.
5. Click the Run button to build and launch the application.

## Project Purpose

The purpose of this project is to demonstrate fundamental Android application development skills, including Kotlin programming, XML interface design, event handling, mathematical calculations, input validation, and application testing.

---

**Developer:** Todd Upshaw  
**Project:** Temperature Conversion App  
**Platform:** Android  
**Language:** Kotlin
