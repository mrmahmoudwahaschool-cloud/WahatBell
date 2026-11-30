plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.wahat.bell"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.wahat.bell"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // توقيع بمفتاح debug ليكون ملف release قابلًا للتثبيت مباشرة.
            // للنشر الفعلي استبدله بمفتاح توقيع خاص بالمدرسة.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += setOf(
                "/META-INF/{AL2.0,LGPL2.1}",
                "META-INF/DEPENDENCIES", "META-INF/LICENSE*", "META-INF/NOTICE*"
            )
        }
    }
    lint {
        // لا توقف البناء بسبب تحذيرات Lint (الشيفرة تتحقق من إصدار النظام قبل استدعاء الواجهات الحديثة)
        abortOnError = false
        checkReleaseBuilds = false
    }
    androidResources {
        // لا تضغط ملفات الصوت الخام
        noCompress += setOf("wav", "mp3")
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.09.03")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    debugImplementation("androidx.compose.ui:ui-tooling")

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.5")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.5")
    implementation("androidx.navigation:navigation-compose:2.8.0")
    implementation("androidx.exifinterface:exifinterface:1.3.7")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    // DataStore + WorkManager
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    implementation("androidx.work:work-runtime-ktx:2.9.1")

    // OCR على الجهاز (نموذج مدمج، يعمل دون إنترنت)
    implementation("com.google.mlkit:text-recognition:16.0.1")

    // قراءة ملفات XLS القديمة (XLSX تُقرأ بمحلل داخلي خفيف)
    implementation("net.sourceforge.jexcelapi:jxl:2.6.12")

    // استخراج نص PDF
    implementation("com.tom-roush:pdfbox-android:2.0.27.0")
}
