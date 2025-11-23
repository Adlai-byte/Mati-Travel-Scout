# Mati City Travel Scout - Setup Guide

## Quick Setup for Hackathon (2 minutes)

### 1. Enable Vertex AI in Firebase

Since you already have `google-services.json`, you just need to enable Vertex AI:

1. Go to [Firebase Console](https://console.firebase.google.com)
2. Select your project
3. In the left menu, find **Build** → **Vertex AI in Firebase**
4. Click **Get Started** or **Enable**
5. That's it! No API key needed.

### 2. Sync Gradle Dependencies

1. Open the project in Android Studio
2. Click "Sync Project with Gradle Files" (elephant icon in toolbar)
3. Wait for sync to complete

### 3. Run the App

1. Connect your Android device or start an emulator
2. Click the "Run" button (green play icon)
3. The app will build and install on your device

## App Features

### Budget-Based Itinerary Generation
- **Budget Categories**: Choose from Budget (₱2K-5K), Mid-Range (₱5K-10K), or Luxury (₱10K+)
- **Group Size**: Solo, Couple, Family, or Group
- **Personalization**: Add your name and travel preferences
- **AI-Generated**: Comprehensive day-trip plans for Mati City

### What the Itinerary Includes
1. **Morning Activities** (6AM-12PM)
   - Breakfast recommendations with costs
   - Attractions and activities
   - Transportation details

2. **Afternoon Adventures** (12PM-6PM)
   - Lunch spots
   - Main attractions
   - Getting around

3. **Evening Experiences** (6PM-10PM)
   - Dinner recommendations
   - Optional nighttime activities

4. **Budget Breakdown**
   - Food costs
   - Activity/entrance fees
   - Transportation
   - Total estimate

5. **Travel Tips**
   - Best times to visit
   - What to bring
   - Local insights

## Mati City Highlights

The AI knows about:
- **Dahican Beach** - Famous surfing spot
- **Sleeping Dinosaur Island** - Iconic landmark
- **Mount Hamiguitan** - UNESCO World Heritage Site
- **Fresh Seafood** - Local culinary delights
- **Water Sports** - Surfing, snorkeling, island hopping
- **Waterfalls and coastlines**

## Demo Tips for Hackathon

1. **Test before presenting**: Generate itineraries for different budgets
2. **Show variety**: Demonstrate Budget vs Luxury categories
3. **Highlight practicality**: Show the detailed budget breakdown
4. **Emphasize local focus**: Mati City-specific recommendations
5. **Showcase AI power**: Each generation creates unique, detailed plans

### Sample Demo Flow

1. "This is an AI travel assistant for Mati City, Davao Oriental"
2. Select "Budget" category (₱2K-5K)
3. Choose "Couple" group size
4. Add preference: "beaches and water sports"
5. Generate and show the detailed itinerary
6. "Now let's see how it changes for luxury travelers"
7. Select "Luxury" category, generate again
8. Show how budget, activities, and recommendations adapt

## Troubleshooting

### Firebase/Vertex AI Issues
- Make sure Vertex AI is enabled in your Firebase Console
- Check that `google-services.json` is in the `app/` directory
- Verify your Firebase project is on the Blaze (pay-as-you-go) plan (required for Vertex AI)

### Build Errors
- Sync Gradle files in Android Studio
- Check internet connection
- Verify SDK 36 is installed

### Runtime Errors
- Ensure INTERNET permission is in AndroidManifest.xml (already added)
- Check device has internet connection
- Verify Firebase Vertex AI is enabled
- Check Logcat for detailed error messages (see DEBUGGING_GUIDE.md)

## Architecture Highlights (for judges)

- **MVVM Architecture**: Clean separation with Repository, ViewModel, and UI
- **Jetpack Compose**: Modern declarative UI framework
- **Kotlin Coroutines**: Async AI calls without blocking
- **Material 3**: Latest design system with travel theme
- **State Management**: Flow-based reactive updates
- **Smart Prompting**: Optimized AI prompts for quality itineraries

## Customization Ideas

Want to extend the app? Try:

1. **Save/Share**: Add ability to save or share itineraries
2. **Multi-day trips**: Extend to 2-3 day itineraries
3. **Map integration**: Show locations on Google Maps
4. **Offline mode**: Save generated itineraries locally
5. **Photos**: Add images of Mati City attractions
6. **Reviews**: Include user ratings for recommendations
7. **Weather**: Integrate weather forecasts
8. **Bookings**: Link to hotel/activity booking sites

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose + Material 3
- **AI**: Firebase Vertex AI with Gemini 1.5 Flash
- **Architecture**: MVVM
- **Async**: Kotlin Coroutines + Flow
- **Backend**: Firebase
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 36

## Why This Wins Hackathons

1. **Practical use case**: Real travel planning problem
2. **Local focus**: Specifically for Mati City
3. **AI-powered**: Shows modern tech skills
4. **Budget-aware**: Solves actual traveler needs
5. **Clean UI**: Professional, polished design
6. **Complete solution**: All features work end-to-end
7. **Scalable**: Easy to extend to other cities

Good luck with your hackathon! 🗺️✈️
