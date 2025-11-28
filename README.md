# Clarity – Simple Task Management App

Clarity is a lightweight productivity app designed to help users organize tasks with category-based filtering and a clean, modern UI.  
This project was built for a Mobile Application Development exam.

---

##  Installation & Running the App

1. Download or clone the project folder.
2. Open the project in **Android Studio**.
3. Android Studio will detect that `local.properties` is missing and will show a popup:
    - Click **“Set SDK Path Automatically”**
    - Android Studio will generate a new `local.properties` pointing to the correct SDK on your machine.
4. Wait for **Gradle Sync** to complete.
5. Run the app on an emulator or physical device.

No additional configuration is required.

---

##  Features (User-Facing / Functional)

- **Task List**  
  View all tasks in a clean card-based layout.

- **Category Filters**  
  Filter tasks by *All, School, Important,* or *Home* using Material Design chips.

- **Add New Tasks**  
  A floating **+** button allows users to quickly add tasks to the database.

- **Tag Display**  
  Each task shows its associated category tags.

- **Multi-Screen Navigation**  
  Bottom navigation bar gives access to:
    - Tasks
    - Habits
    - Reminders
    - Settings

- **Material Design UI**  
  Uses Material 3 components for a modern look and smooth user experience.

---

##  User Manual

### **Tasks Screen**
- Scroll to view all tasks.
- Use category chips to filter.
- Press **+** to add a new task.

### **Habits, Reminders & Settings**
- Accessed via the bottom navigation bar.
- Currently simple placeholder screens for potential future expansion.

---

## Testing

Manual testing was completed on emulator devices:

- App launches successfully.
- Bottom navigation works across all screens.
- Task list loads correctly from the local Room database.
- Adding tasks updates both the database and UI instantly.
- Category filters correctly show only matching tasks.
- UI remains functional after screen rotation.

All core features work as intended for the scope of this project.

---

## 🛠️ Tech Stack

- **Kotlin**
- **Android Studio**
- **Room Database**
- **Material Components**
- **Navigation Component**
- **RecyclerView**

---

