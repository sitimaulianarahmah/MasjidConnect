# MasjidConnect - Dashboard Kegiatan Masjid dan Jadwal Kajian

## 📱 Tentang Aplikasi
MasjidConnect adalah aplikasi mobile Android untuk mengelola kegiatan masjid, jadwal kajian, laporan fasilitas, dan pengumuman. Aplikasi ini memiliki dua role: User dan Admin.

## 🚀 Teknologi
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM + Clean Architecture
- **Navigation**: Jetpack Navigation Compose
- **Local Storage**: DataStore & Room Database
- **Async**: Kotlin Coroutines & Flow
- **Dependency Injection**: Hilt (optional, bisa manual)

## 📦 Package ID
```
id.antasari.masjidconnect
```

## 🎨 Fitur Utama

### User Features:
- ✅ Splash Screen & Onboarding (3 screens)
- ✅ Authentication (Login, Register, Forgot Password)
- ✅ Home Dashboard dengan Jadwal Shalat
- ✅ Laporan Masalah Fasilitas (Create, Preview, History, Detail)
- ✅ Jadwal Kajian (List & Detail)
- ✅ Kegiatan Masjid (List & Detail)
- ✅ Pengumuman (List & Detail)
- ✅ User Profile & Edit Profile
- ✅ Notifikasi

### Admin Features:
- ✅ Admin Dashboard dengan Statistik
- ✅ Kelola Laporan Masalah
- ✅ Kelola Jadwal Kajian
- ✅ Kelola Kegiatan
- ✅ Kelola Pengumuman
- ✅ Kelola Pemateri
- ✅ Pengaturan Masjid

### Additional:
- ✅ No Internet Screen
- ✅ Empty State Screens
- ✅ Dark Mode Support

## 📂 Struktur Project

```
app/
├── src/
│   └── main/
│       ├── java/id/antasari/masjidconnect/
│       │   ├── MainActivity.kt
│       │   ├── MasjidConnectApp.kt
│       │   ├── navigation/
│       │   │   ├── NavGraph.kt
│       │   │   └── Screen.kt
│       │   ├── ui/
│       │   │   ├── theme/
│       │   │   │   ├── Color.kt
│       │   │   │   ├── Theme.kt
│       │   │   │   └── Type.kt
│       │   │   ├── splash/
│       │   │   ├── onboarding/
│       │   │   ├── auth/
│       │   │   ├── home/
│       │   │   ├── report/
│       │   │   ├── kajian/
│       │   │   ├── event/
│       │   │   ├── announcement/
│       │   │   ├── profile/
│       │   │   ├── admin/
│       │   │   └── common/
│       │   ├── data/
│       │   │   ├── model/
│       │   │   ├── repository/
│       │   │   └── local/
│       │   └── viewmodel/
│       ├── res/
│       │   ├── drawable/
│       │   ├── values/
│       │   │   ├── strings.xml
│       │   │   └── colors.xml
│       │   └── xml/
│       └── AndroidManifest.xml
├── build.gradle.kts (app)
└── build.gradle.kts (project)
```

## 🛠️ Cara Install

### 1. Buat Project Baru di Android Studio
- File → New → New Project
- Pilih "Empty Activity"
- Name: `MasjidConnect`
- Package name: `id.antasari.masjidconnect`
- Language: Kotlin
- Minimum SDK: API 24 (Android 7.0)

### 2. Copy Semua File
Salin semua file yang telah saya generate ke dalam project Anda sesuai struktur folder.

### 3. Sync Gradle
Klik "Sync Now" atau File → Sync Project with Gradle Files

### 4. Run
Klik Run (Shift + F10) atau tombol hijau Play

## 🎨 Color Scheme
- **Primary Green**: #2E7D32 (Hijau Masjid)
- **Light Green**: #A5D6A7
- **Background**: #F5F5F5
- **Surface**: #FFFFFF
- **Error**: #D32F2F

## 📝 Catatan Penting

### Mock Data
Aplikasi ini menggunakan mock data (data dummy) untuk testing. Untuk implementasi production:
1. Ganti repository dengan API calls menggunakan Retrofit
2. Implementasi Room Database untuk offline storage
3. Setup Firebase untuk authentication dan push notification

### Permissions
Aplikasi memerlukan permissions:
- INTERNET (untuk API calls)
- CAMERA (untuk upload foto laporan/kajian)
- READ_EXTERNAL_STORAGE (untuk pilih foto dari galeri)

### Build Variants
- Debug: Untuk development
- Release: Untuk production (jangan lupa setup ProGuard)

## 🔐 Default Login Credentials

### User Account:
- Email: `user@masjid.com`
- Password: `user123`

### Admin Account:
- Email: `admin@masjid.com`
- Password: `admin123`

## 📱 Minimum Requirements
- Android 7.0 (API 24) or higher
- 2GB RAM
- 100MB storage space

## 🐛 Troubleshooting

### Build Error
- Pastikan Android Studio versi terbaru (Hedgehog atau lebih baru)
- Clean Project: Build → Clean Project
- Rebuild: Build → Rebuild Project
- Invalidate Caches: File → Invalidate Caches / Restart

### Compose Preview Not Showing
- Enable Compose Preview: Settings → Editor → Compose → Enable Preview

### Gradle Sync Failed
- Check internet connection
- Update Gradle wrapper: gradle/wrapper/gradle-wrapper.properties
- Check JDK version (JDK 17 recommended)

## 📞 Support
Untuk pertanyaan atau issue, silakan hubungi developer.

## 📄 License
© 2025 MasjidConnect. All rights reserved.