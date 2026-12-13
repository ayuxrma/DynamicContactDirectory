# Dynamic Contact Directory

A dual-interface **Contact Management System** built with **Java** (custom singly linked list, OOP, and CSV persistence) alongside a responsive **HTML, CSS, and JavaScript** web interface[cite: 8, 9, 11].

🔗 **Live Web Demo:** [Open Dynamic Contact Directory](https://iusharmaa.github.io/DynamicContactDirectory/)

---

## Key Features
- **Add & Validate Contacts:** Add entries with Name, Phone Number, and Category (`General`, `Family`, `College`, `Work`) with required-field checks and duplicate phone number prevention.
- **Category Filtering & Instant Search:** Filter contacts by category pills or search dynamically by name, phone number, or category.
- **Alphabetical Sorting:** View contacts sorted dynamically in ascending (`A → Z`) or descending (`Z → A`) order.
- **Delete & Persistence:** Remove contacts by ID with automatic local saving (`contacts.csv` in the Java console app and `localStorage` in the web UI).

---

## Tech Stack
- **Backend / Console Logic:** Java (Core OOP, Custom Singly Linked List, File I/O with `BufferedReader` / `BufferedWriter`)[cite: 1, 8, 10]
- **Frontend / Web UI:** HTML5, CSS3, Vanilla JavaScript (`localStorage` state persistence)[cite: 1, 11]
- **IDE & Version Control:** IntelliJ IDEA, Git, GitHub[cite: 1, 9, 10]

---

## Project Structure

```text
DynamicContactDirectory/
├── Contact.java            # Contact model, getters, and CSV serialization/deserialization
├── ContactNode.java        # Node class for the custom singly linked list
├── ContactDirectory.java   # Linked list operations (add, search, sort, delete) and CSV file I/O
├── Main.java               # Menu-driven Java console application entry point
├── index.html              # Web UI layout, form, category tabs, and contact table
├── style.css               # Styling for cards, category badges, responsive layout, and table
├── script.js               # Client-side add, search, filter, sort, delete, and localStorage logic
└── README.md               # Project documentation
