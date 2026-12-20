# Cheng Bookkeeping - Project 1

An Android bookkeeping application for **Mobile Programming / Mobile Application Programming (2213), Project 1**. The app is based on **United Nations Sustainable Development Goal 1: No Poverty** and encourages better day-to-day financial awareness.

## Problem statement

Many people face financial difficulties because of limited income and poor money management. Without clear records of daily income and expenses, it can be difficult to understand spending habits, control unnecessary expenses, and plan a budget.

## Proposed solution

Cheng Bookkeeping provides a simple mobile place to record income and expenses, review the remaining balance, see a monthly summary, and inspect individual transactions. It supports more informed personal budgeting; it does not claim to eliminate poverty on its own.

## Features

- Home screen with remaining balance, income, expenses, and recent transactions
- Add income or expense transactions
- Monthly income and expense summary
- Transaction detail and delete flow
- View all transactions
- Five-screen navigation flow

## Technology

- Kotlin
- Android Jetpack Compose and Material 3
- Navigation Compose
- ViewModel state

## Setup

1. Install Android Studio, Android SDK 37, and a compatible JDK. The app uses minSdk 24 and Java 11 source compatibility.
2. Clone this repository and open its root folder in Android Studio.
3. Sync Gradle and run the app on an Android emulator or device.

The Project 1 baseline keeps its sample transactions in ViewModel state. It does not require Firebase configuration.

## Project materials

- [SDG 1 problem statement](docs/Project1-SDG-Problem-Statement.docx)
- [Project 1 VSR video on YouTube](https://youtu.be/8gamULHFzls)
- [VSR link document](docs/Project1-VSR-Link.docx)

## Project 2 · Cheng Bookkeeping

Project 2 extends Cheng Bookkeeping with persistent local records, cloud integration, live API data, and camera-based receipt input.

![Project 2 Cheng Bookkeeping screenshot](docs/assets/project2-showcase.png)

**Problem statement:** Personal finance records can be less useful when they are hard to maintain or disconnected from timely information. Project 2 brings local storage, cloud data, live services, and camera input together in one bookkeeping app.

**Video:** [Watch the Project 2 video-stimulated recall](https://youtu.be/tnH4hhhPWnQ)

**Source:** [View Project 2 on GitHub](https://github.com/zhoud5508-rgb/A214534_ZHOUQIANRUI_DrNorizalAbdullah_Project2)

**Lessons learned:** While building Project 2, I encountered code errors, version incompatibilities, and failures when trying to run the app. The hardest part was knowing which file or layer to change; tracing a feature from the Compose screen through the ViewModel to the data layer is a skill I am still improving. I learned to check Gradle, SDK, and library versions together and investigate one error at a time.

