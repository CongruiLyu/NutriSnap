plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.foodidentrealtime"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.foodidentrealtime"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    //轮播图依赖
    implementation("androidx.viewpager2:viewpager2:1.0.0")

    //以下是滚动视图所需要的依赖
    implementation("androidx.core:core-ktx:1.9.0") // 确保包含 Kotlin 扩展包
    implementation("androidx.constraintlayout:constraintlayout:2.1.4") // 使用较新版本
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.appcompat:appcompat:1.3.1")
    implementation("androidx.recyclerview:recyclerview:1.2.1")

    //以下是实时识别食物所需要的依赖
    //------------------------------------------------------------------
    /*这个错误通常是由于缺少必要的 Kotlin 脚本运行时库 (kotlin-script-runtime.jar) 导致的。
    在 Kotlin DSL 环境下，正确配置构建脚本的依赖项非常重要。
    以下是详细的解决方案步骤，帮助您在 Android Studio 中使用 Kotlin DSL 时解决该问题。
    **/
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.8.10")
    implementation("org.jetbrains.kotlin:kotlin-script-runtime:1.8.10") // 添加此行
    // 使用统一的 CameraX 版本
    val camerax_version = "1.3.0" // 请根据实际情况调整

    implementation("androidx.camera:camera-core:$camerax_version")
    implementation("androidx.camera:camera-camera2:$camerax_version")
    implementation("androidx.camera:camera-lifecycle:$camerax_version")
    implementation("androidx.camera:camera-view:$camerax_version")
    implementation("androidx.camera:camera-extensions:$camerax_version")

    // PyTorch Android 依赖
    implementation("org.pytorch:pytorch_android:1.13.1")
    implementation("org.pytorch:pytorch_android_torchvision:1.13.1") // 如果需要 TorchVision 支持

    // 其他依赖（如需要）
    // implementation("com.google.android.material:material:1.8.0")
    // implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")

    //用户图像圆角使用的权限
    implementation("com.google.android.material:material:1.4.0") // 或更高版本

    implementation("com.google.android.exoplayer:exoplayer:2.14.1")
    implementation("androidx.localbroadcastmanager:localbroadcastmanager:1.0.0")
    implementation("androidx.activity:activity:1.2.0")
    implementation("androidx.fragment:fragment:1.3.0")
    implementation("de.hdodenhof:circleimageview:3.1.0")


    implementation("de.hdodenhof:circleimageview:3.1.0")




    //发布朋友圈的依赖
    implementation("androidx.appcompat:appcompat:1.4.2")
    implementation("com.google.code.gson:gson:2.8.8")
    implementation("com.squareup.picasso:picasso:2.71828")
    implementation("androidx.constraintlayout:constraintlayout:2.1.3")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.3")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.4.0")




    //记录的依赖
    // Room components
    implementation("androidx.room:room-runtime:2.5.1")
    annotationProcessor("androidx.room:room-compiler:2.5.1")

    // For Kotlin projects, use kapt instead of annotationProcessor
    // kapt("androidx.room:room-compiler:2.5.1")

    // Optional - RxJava support for Room
    implementation("androidx.room:room-rxjava3:2.5.1")

    // Optional - Kotlin Extensions and Coroutines support for Room
    implementation("androidx.room:room-ktx:2.5.1")


}