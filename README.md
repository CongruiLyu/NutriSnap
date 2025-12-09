# NutriSnap 

<div align="center">

![NutriSnap Logo](https://img.shields.io/badge/NutriSnap-Food%20Recognition-blue?style=for-the-badge)
![Android](https://img.shields.io/badge/Android-24%2B-green?style=for-the-badge&logo=android)
![PyTorch](https://img.shields.io/badge/PyTorch-1.13.1-orange?style=for-the-badge&logo=pytorch)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)


## Introduction
An Android food health app based on deep learning that supports real-time recognition of 221 types of food, and provides nutrition tracking, automatic calorie calculation and other features. An essential APP to help you live a healthy life.

## Acknowledgement
「NutriSnap」is inseparable from the contribution of every member.

Team members: Congrui Lyu(Lv), Yunpeng Li, Xiangyu Li.

[Features](#-features) • [Tech Stack](#-tech-stack) • [Quick Start](#-quick-start) • [Project Structure](#-project-structure) • [Contributing](#-contributing)

## 🎥 Demo Video (MP4 in repo)
- File path: `docs/demo.mp4` 
- Play/Download: [docs/demo.mp4](docs/demo.mp4)

</div>

---

## 📱 Features

### Core Features
- **Real-time Food Recognition** - Real-time food recognition using CameraX and PyTorch
- **Photo Recognition** - Support taking photos or selecting images from gallery for recognition
- **Nutrition Tracking** - Record daily diet, automatically calculate calories and nutritional components
- **Food Details** - View detailed nutrition information for 221 types of food
- **Local Storage** - Persistently store diet records using Room database

### Additional Features
- **Home Recommendations** - Food categories, food rankings, recommended meals
- **Search Function** - Quickly search for food information
- **Profile Center** - BMI calculation, personal information management
- **Social Features** - Post and view social feed content

## 🛠 Tech Stack

### Deep Learning
- **Model Architecture**: YOLOv5 DetectionModel (Object detection model based on YOLOv5)
- **Deep Learning Framework**: PyTorch Android 1.13.1
- **Model Format**: TorchScript (.pt)
- **Recognition Categories**: 221 types of food

### Android Development
- **Development Language**: Java
- **Min SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 14 (API 34)
- **Build Tool**: Gradle with Kotlin DSL

### Main Dependencies
- **Camera**: CameraX 1.3.0
- **Database**: Room 2.5.1
- **UI Components**: Material Design, ViewPager2, RecyclerView
- **Image Processing**: Picasso 2.71828
- **Others**: Gson, ExoPlayer, CircleImageView

## 🚀 Quick Start

### Requirements
- Android Studio Hedgehog (2023.1.1) or higher
- JDK 8 or higher
- Android SDK API 24+
- Gradle 8.5+

### Installation

1. **Clone repository**
   ```bash
   git clone https://github.com/yourusername/NutriSnap.git
   cd NutriSnap/NutriSnap
   ```

2. **Open project**
   - Open the project with Android Studio
   - Wait for Gradle sync to complete

3. **Configure model files**
   - Ensure `app/src/main/assets/model_scripted.pt` file exists
   - Ensure `app/src/main/assets/labels.txt` file exists

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click the run button or use `./gradlew installDebug`

### Permissions
The app requires the following permissions:
- `CAMERA` - For taking photos and real-time recognition
- `READ_EXTERNAL_STORAGE` - For selecting images from gallery
- `WRITE_EXTERNAL_STORAGE` - For saving images (Android 10 and below)

## 📁 Project Structure

```
NutriSnap/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── assets/
│   │       │   ├── model_scripted.pt    # PyTorch model file
│   │       │   └── labels.txt           # Food category labels
│   │       ├── java/com/example/foodidentrealtime/
│   │       │   ├── MainActivity.java           # Main page
│   │       │   ├── RecognizeActivity.java      # Real-time recognition
│   │       │   ├── PhotographActivity.java     # Photo recognition
│   │       │   ├── NotepadActivity.java        # Records page
│   │       │   ├── FoodDetailActivity.java     # Food details
│   │       │   ├── MineActivity.java           # Profile center
│   │       │   ├── FoodClassification/         # Database related
│   │       │   ├── RecognizeToolclass/          # Recognition utility classes
│   │       │   └── MainHomeToolClass/          # Home page feature modules
│   │       └── res/                      # Resource files
│   └── build.gradle.kts
├── gradle/
└── README.md
```

## 🎯 Model Information

### Model Architecture
- **Base Model**: YOLOv5 DetectionModel
- **Input Size**: 640×640×3 (RGB)
- **Output Format**: [batch, anchors, features] = [1, 25200, 226]
- **Number of Classes**: 221 types of food

### Model Features
- Uses SiLU activation function
- Supports multi-scale feature fusion
- Contains residual connections
- Optimized for mobile devices (prepacked conv2d)

### Model Source
The model is trained based on the `yolov5-now` project and optimized for 221 food categories.

## 🤝 Contributing

### How to Contribute
1. Fork this repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request


## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.


##  Acknowledgments

- [PyTorch](https://pytorch.org/) - Deep learning framework
- [YOLOv5](https://github.com/ultralytics/yolov5) - Object detection model
- [CameraX](https://developer.android.com/training/camerax) - Camera API
- [Room](https://developer.android.com/training/data-storage/room) - Database framework

## 📮 Feedback and Suggestions

If you have any questions, suggestions, or found a bug, please:
- Submit an [Issue](https://github.com/CongruiLyu/NutriSnap/issues)
- Send an email to rebeccalv47@gmail.com


</div>

