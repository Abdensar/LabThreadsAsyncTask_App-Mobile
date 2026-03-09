# LabThreadsAsyncTask - Android Threading & AsyncTask

![Android](images/scenario1.png)
![Java](images/scenario2.png)

## 📱 Overview
This Android application demonstrates how to perform long-running operations without blocking the User Interface (UI). It implements two approaches for background processing:
- **Thread + Handler** - For image loading
- **AsyncTask** - For heavy calculations with progress updates

## 🎯 Learning Objectives
- Understand UI Thread (Main Thread) vs Worker Thread
- Implement background threads using Runnable
- Update UI from background threads using Handler
- Use AsyncTask with progress updates
- Prevent Application Not Responding (ANR) errors

## 🏗️ App Structure
MainActivity/
├── UI Components
│ ├── TextView (Status display)
│ ├── ProgressBar (Horizontal)
│ ├── ImageView
│ └── 3 Control Buttons
├── Thread Implementation
│ └── loadImageViewWithThread()
└── AsyncTask Implementation
└── HeavyCalcTask
├── onPreExecute()
├── doInBackground()
├── onProgressUpdate()
└── onPostExecute()