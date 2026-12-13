# Dynamic Contact Directory

A Java console application for managing contacts dynamically using a custom node-based linked structure (`ContactNode` and `ContactDirectory`) with automatic CSV persistence (`contacts.csv`).

## Key Features
- **Add & View Contacts:** Create new contact entries with ID, name, and phone number, and display all stored records.
- **Search & Alphabetical Sorting:** Look up contacts quickly and view records sorted alphabetically by name (`A–Z`).
- **Delete by ID:** Remove specific entries dynamically by contact ID.
- **Persistent Storage:** Automatically loads existing contacts at startup and saves changes to `contacts.csv` on exit.

## Project Structure
- `Main.java` — Console menu loop and user input handling
- `Contact.java` — Contact data model
- `ContactNode.java` — Custom linked-list node structure
- `ContactDirectory.java` — Core operations (add, search, sort, delete, and CSV file I/O)

## Tech Stack
- **Language:** Java (Core OOP, Custom Linked Nodes, File I/O)
- **IDE:** IntelliJ IDEA
## Web Interface (HTML, CSS, JavaScript)
- Open `index.html` in any browser to add, filter by category, search, sort (A–Z / Z–A), and delete contacts using `localStorage`.
