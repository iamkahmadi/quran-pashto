# Quran Pashto – قرآن پښتو ترجمه

Quran Pashto is an **Android application** that allows users to **read the Quran with Pashto translation**. The app offers an intuitive interface for navigating Surahs, Parahs, and Quran pages, with the ability to save bookmarks for quick access. It is designed with a **right-to-left (RTL) layout** for Pashto readers.

---

## Features

- **Read from the beginning or last read page**
- **Browse Surahs (Chapters)** and navigate to their pages
- **Browse Parahs (Sections)** and navigate to their pages
- **Save bookmarks** for quick access to favorite pages
- **Lightweight and simple user interface**
- **Fully RTL-compatible** for Pashto users
- **Immersive reading experience**

---

## Screenshots

| Main Screen | Surah List | Parah List | Bookmarks | Reader Activity |
|-------------|------------|------------|-----------|-----------------|
| ![MainActivity](screenshots/main_activity.png) | ![SurahList](screenshots/surah_list.png) | ![ParahList](screenshots/parah_list.png) | ![Bookmarks](screenshots/bookmarks.png) | ![ReaderActivity](screenshots/reader.jpg)

---

## Installation

1. **Clone the repository**:

```bash
git clone https://github.com/iamkahmadi/quran-pashto.git
````

2. **Open in Android Studio**:

   * Go to **File → Open → Select the project folder**

3. **Build and Run**:

   * Ensure your **Android SDK** version is compatible (minimum SDK 21+ recommended)
   * Run on an emulator or physical device

---

## Project Structure

```
QuranPashto/
├── app/
│   ├── src/main/java/com/example/quranpashto/
│   │   ├── MainActivity.java
│   │   ├── ReaderActivity.java
│   │   ├── SurahListActivity.java
│   │   ├── ParahListActivity.java
│   │   ├── BookmarkActivity.java
│   │   ├── SurahAdapter.java
│   │   ├── ParahAdapter.java
│   │   ├── SurahNames.java
│   │   └── ParahIndex.java
│   ├── res/layout/
│   ├── res/drawable/
│   └── res/values/
└── README.md
```

* **MainActivity.java** – Home screen with buttons to read or view bookmarks
* **ReaderActivity.java** – Displays Quran pages
* **SurahListActivity.java** – Lists Surahs with navigation
* **ParahListActivity.java** – Lists Parahs with navigation
* **BookmarkActivity.java** – Displays saved bookmarks
* **SurahAdapter & ParahAdapter** – RecyclerView adapters for Surah and Parah lists
* **SurahNames.java & ParahIndex.java** – Data sources for Surahs and Parahs

---

## How to Use

1. Open the app
2. Choose **“Read from Start”** or **“Read Last Page”**
3. Browse **Surahs** or **Parahs** to jump to a specific page
4. Add bookmarks while reading for quick access later

---

## Dependencies

* AndroidX RecyclerView
* Material Components
* AppCompat
* ConstraintLayout

---

## Contributing

Contributions are welcome! You can:

* Report bugs or issues
* Suggest new features
* Submit pull requests

---

## License

This project is licensed under the **MIT License** – see the [LICENSE](LICENSE) file for details.

---

## Contact

**Developer:** Kahmadi
**GitHub:** [https://github.com/iamkahmadi](https://github.com/iamkahmadi)


