# SSC Expense Tracker 📱💰
**Mobile Programming (CACS351) - BCA Practical Coursework & Teaching App**

Welcome to the **SSC Expense Tracker** Android application repository! This project is designed specifically for bachelor-level computer science / IT students (BCA) learning Android development in Java using native XML layouts. It demonstrates practical implementation of Android programming concepts step-by-step across **10 structured labs** following the CACS351 syllabus.

---

## 📚 Syllabus & 10-Lab Curriculum Structure

| Lab | Unit | Topic Covered | Key Concepts & Components |
| :--- | :--- | :--- | :--- |
| **Lab 1** | Unit 2 | Project Setup & View Hierarchy | Android Platform, SDK setup, `ConstraintLayout`, Widget Attributes, String Resources, `MainActivity`, Toasts. |
| **Lab 2** | Unit 3 | Layout Types & Basic Widgets | Linear, Relative & Constraint Layouts, `TextView`, `EditText`, Input validation for Add Expense form. |
| **Lab 3** | Unit 3 | Advanced Widgets & Event Handling | `CheckBox`, `RadioButton`, `Spinner` (Category selection), Click listeners, Confirmation Modals (`AlertDialog`). |
| **Lab 4** | Unit 4 | Activity Lifecycle & Multiple Activities | Activity Lifecycle states (`onCreate`, `onStart`, `onResume`, etc.), Intent navigation between Dashboard & Add Expense. |
| **Lab 5** | Unit 4 | Intents, Passing Data & Getting Results | Explicit Intents, Bundles, `putExtra`, `ActivityResultLauncher` for returning result data. |
| **Lab 6** | Unit 5 | Fragments & FragmentManager | Fragment lifecycle, Fragment transactions, Tabbed Fragments for Summary & Categories. |
| **Lab 7** | Unit 5 | Menus, Dialogs & Custom Dialogs | Options Menu, Context Menu, Popup Menu, `AlertDialog`, and Custom Dialogs for editing entries. |
| **Lab 8** | Unit 6 | RecyclerView, Adapters & ViewHolders | `RecyclerView`, `CardView`, Custom Adapter, ViewHolder pattern, `LinearLayoutManager`. |
| **Lab 9** | Unit 7 | SQLite Database (CRUD Operations) | `SQLiteOpenHelper`, Cursor, Insert, Read, Update, Delete transactions with long-press management. |
| **Lab 10** | Unit 7 | API Integration, JSON Parsing & Maps | REST API integration (`HttpURLConnection`), `JSONObject`/`JSONArray` parsing, GET/POST/PUT/DELETE remote CRUD. |

---

## 📝 10 Student Lab Work Tasks & Practice Exercises

Students can use the interactive **"Start Lab Works"** screen inside the app or follow these lab assignments to master each syllabus unit:

### **Lab 1 Task (Unit 2): Setup & View Hierarchy**
- **Concept**: Environment setup, XML layout view hierarchies, and string externalization.
- **Practice Task**: Create a custom welcome screen for the expense tracker featuring your name and student ID using `ConstraintLayout` and externalized string resources in `strings.xml`.

### **Lab 2 Task (Unit 3): Basic Input Form**
- **Concept**: Layout types (`ConstraintLayout` + `LinearLayout`), `EditText` input types (`text`, `numberDecimal`), and validation.
- **Practice Task**: Build an Add Expense form with title and amount inputs, ensuring empty fields display an error Toast.

### **Lab 3 Task (Unit 3): Advanced Widgets & Modals**
- **Concept**: `Spinner`, `RadioGroup`, `RadioButton`, `CheckBox`, and confirmation `AlertDialog` modals.
- **Practice Task**: Add a category dropdown spinner, payment method radio buttons, and a confirmation modal displaying summary details before saving.

### **Lab 4 Task (Unit 4): Activity Lifecycle**
- **Concept**: Lifecycle callback hooks (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`).
- **Practice Task**: Implement a live lifecycle logger screen where students can watch state transitions in real time.

### **Lab 5 Task (Unit 4): Intents & Data Passing**
- **Concept**: Explicit Intents, `putExtra()`, and `ActivityResultLauncher`.
- **Practice Task**: Pass expense details between activities and return result feedback codes back to the parent screen.

### **Lab 6 Task (Unit 5): Fragments & FragmentManager**
- **Concept**: Modular fragments, `FragmentManager`, and `FragmentTransaction`.
- **Practice Task**: Build a dashboard with tabbed summary and category fragments.

### **Lab 7 Task (Unit 5): Menus & Dialogs**
- **Concept**: Options Menu, Context Menu, Popup Menu, and Custom Dialog XML inflation.
- **Practice Task**: Implement an options menu in the action bar, long-press context menus, and custom input dialogs.

### **Lab 8 Task (Unit 6): RecyclerView & Adapters**
- **Concept**: `RecyclerView`, custom Adapter, `ViewHolder` pattern, and `LinearLayoutManager`.
- **Practice Task**: Render a high-performance dynamic list of expenses inside `CardView` rows.

### **Lab 9 Task (Unit 7): SQLite Database CRUD**
- **Concept**: `SQLiteOpenHelper`, `ContentValues`, `Cursor`, Insert, Read, Update, and Delete.
- **Practice Task**: Build a local SQLite database manager supporting real-time inserts, RecyclerView lists, and long-press Edit/Delete CRUD.

### **Lab 10 Task (Unit 7): REST API Integration & JSON**
- **Concept**: `HttpURLConnection`, background networking threads, `JSONObject`/`JSONArray` parsing, and REST CRUD (GET, POST, PUT, DELETE).
- **Practice Task**: Consume a free public REST API (JSONPlaceholder) to fetch, create, update, and delete remote posts.

---

## 🚀 Getting Started

1. **Prerequisites**: Android Studio (Koala/Iguana or newer) with Android SDK (API 24 to 34+).
2. **Running the App**: Open the project folder in Android Studio, allow Gradle sync, and click **Run** to launch on an emulator or physical device.
3. **Reference Code**: Explore the [`lab_reference/`](lab_reference/) folder for fully commented solutions for all 10 labs.
