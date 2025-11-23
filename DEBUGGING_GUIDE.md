# Debugging Guide - Mati Travel Scout

## Viewing Logs in Android Studio

### 1. Open Logcat Window
- **Location**: Bottom of Android Studio → Click "Logcat" tab
- **Shortcut**: `Alt + 6` (Windows/Linux) or `Cmd + 6` (Mac)

### 2. Filter by App
Make sure the filter is set to show only your app's logs:
- In the dropdown, select your device/emulator
- Select "com.example.mylove" from the package dropdown

### 3. Filter by Tag

Our app uses these log tags:

#### Main Tags:
```
TravelViewModel      - UI state and user interactions
TravelRepository     - AI API calls and responses
```

**How to filter:**
- In Logcat search box, type: `tag:TravelViewModel OR tag:TravelRepository`
- Or create individual filters for each tag

### 4. Log Levels

We use different log levels:

- **VERBOSE (V)**: Detailed information (user inputs, state changes)
- **DEBUG (D)**: General flow and important events
- **ERROR (E)**: Errors and exceptions

**Filter by level:**
- Use the dropdown in Logcat to select "Verbose", "Debug", or "Error"

## What Gets Logged

### On App Initialization
```
TravelRepository: TravelItineraryRepository initialized
TravelRepository: API Key length: 39 characters
TravelRepository: API Key starts with: AIzaSyDgXK...
TravelRepository: Model: gemini-pro

TravelViewModel: TravelViewModel initialized
TravelViewModel: Initial state: TravelUiState(...)
```

### When User Interacts
```
TravelViewModel: Traveler name updated: Juan
TravelViewModel: Budget category updated: Budget
TravelViewModel: Group size updated: Couple
TravelViewModel: Preferences updated: beaches and surfing
```

### When Generating Itinerary
```
TravelViewModel: ========================================
TravelViewModel: Generate Itinerary Button Clicked
TravelViewModel: ========================================
TravelViewModel: Traveler: Juan
TravelViewModel: Budget: Budget (₱2,000 - ₱5,000)
TravelViewModel: Group: Couple
TravelViewModel: Preferences: beaches and surfing

TravelViewModel: Setting loading state to true...
TravelViewModel: Calling repository.generateItinerary()...

TravelRepository: Starting itinerary generation...
TravelRepository: Budget: Budget (₱2,000 - ₱5,000)
TravelRepository: Group Size: Couple
TravelRepository: Preferences: beaches and surfing
TravelRepository: Prompt length: 1234 characters
TravelRepository: Calling Gemini API...
```

### On Success
```
TravelRepository: API call successful! Response length: 1856 characters

TravelViewModel: ✅ SUCCESS! Itinerary generated successfully
TravelViewModel: Itinerary preview: MORNING (6:00 AM - 12:00 PM)...
TravelViewModel: UI state updated with itinerary
TravelViewModel: ========================================
```

### On Error
```
TravelRepository: Error generating itinerary: API key not valid...
TravelRepository: Error type: GoogleGenerativeAIException

TravelViewModel: ❌ FAILURE! Error generating itinerary
TravelViewModel: Exception type: GoogleGenerativeAIException
TravelViewModel: Exception message: API key not valid...
TravelViewModel: UI state updated with error: Error: API key not valid...
TravelViewModel: ========================================
```

## Common Issues & What to Look For

### Issue: API Key Invalid
**Look for:**
```
Error type: GoogleGenerativeAIException
Exception message: API key not valid
```
**Fix:** Check your API key in MainActivity.kt line 50

### Issue: Model Not Found
**Look for:**
```
Error message: models/gemini-pro is not found
```
**Fix:** Model name might be wrong, check TravelItineraryRepository.kt

### Issue: Network Error
**Look for:**
```
Error type: IOException
Exception message: Unable to resolve host
```
**Fix:** Check internet connection on device/emulator

### Issue: Empty Response
**Look for:**
```
TravelRepository: API call successful! Response length: 0 characters
```
**Fix:** Prompt might be too restrictive, check API quotas

### Issue: Slow Response
**Look for the time between:**
```
TravelRepository: Calling Gemini API...
[wait time here]
TravelRepository: API call successful!
```
**Normal:** 3-5 seconds for first call, 2-3 seconds after
**Too slow (>10s):** Network issue or API throttling

## Advanced Debugging

### View Full Prompt
The prompt sent to AI is logged at VERBOSE level:
```
TravelRepository: Full prompt: Create a detailed one-day travel itinerary...
```

**To see it:**
1. Change Logcat level to "Verbose"
2. Look for `Full prompt:` in TravelRepository logs

### View Full Response
The complete AI response is logged at VERBOSE level:
```
TravelRepository: Generated itinerary: [full itinerary text]
```

### Export Logs
To save logs for analysis:
1. Right-click in Logcat window
2. Select "Copy" or "Export to Text File"
3. Share with team or save for debugging

## Quick Logcat Filters

### Show Everything
```
package:com.example.mylove
```

### Show Only Errors
```
package:com.example.mylove level:ERROR
```

### Show API Calls Only
```
tag:TravelRepository level:DEBUG
```

### Show User Actions Only
```
tag:TravelViewModel level:VERBOSE
```

### Show Generation Flow
```
tag:TravelViewModel OR tag:TravelRepository
```

## Performance Monitoring

Track how long generation takes:

1. Find: `Generate Itinerary Button Clicked`
2. Find next: `✅ SUCCESS!` or `❌ FAILURE!`
3. Check timestamp difference

**Good performance:**
- First request: 3-5 seconds
- Subsequent: 2-3 seconds

**Needs investigation:**
- >10 seconds consistently
- Timeouts
- Repeated failures

## Tips

1. **Keep Logcat open** during development
2. **Clear logs** before each test (trash icon in Logcat)
3. **Use filters** to reduce noise
4. **Check both success AND error cases**
5. **Save logs** when you find bugs

## Hackathon Tip

During your demo, if something goes wrong:
1. Check Logcat immediately
2. Look for ERROR level logs
3. The error message will tell you exactly what failed
4. Show judges you know how to debug (bonus points!)

---

Happy debugging! 🐛🔍
