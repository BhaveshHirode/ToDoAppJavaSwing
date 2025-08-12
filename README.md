
#   To-Do App Using Java Swing 

A stylish Java Swing To-Do desktop app featuring task addition/deletion, timestamps, keyboard shortcuts, and a clean, polished UI.

---

##  Features

- ADD tasks with timestamps indicating when they were created. 
- DELETE selected tasks with confirmation. 
- Auto-save tasks to a local text file (tasks.txt), so your tasks persist after closing the app. 
- Color-coded task list indicating task age for quick visual prioritization:
- Bright Green: Tasks added within last 5 minutes 
- Dark Green: Tasks added within last hour 
- Orange: Tasks added within last day 
- Gray: Older tasks 
- Responsive UI with modern colors, fonts, and button hover effects. 
- Keyboard shortcut: Press Enter to quickly add tasks without clicking the button. 
- Clean and intuitive interface suitable for daily productivity.

---

##  Technologies Used

- Java 8+ with Swing GUI framework for the user interface. 
- File I/O for persistent task storage using a plain text file (tasks.txt). 
- Event-driven programming for smooth user interactions. 
- Java Time API (java.time) for handling task timestamps and durations. 
- Custom ListCellRenderer for dynamic task coloring and formatting.

---

##  Project Structure

ToDoAppJavaSwing/
│
├── src/
│   └── ToDoApp.java          # Main Java class and GUI implementation
│
├── README.md                 # This documentation file
├── screenshot.png            # (Add a screenshot of the app here)
├── tasks.txt                 # Task persistence file (generated automatically)
---

##  How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/BhaveshHirode/ToDoAPP---JavaSwing.git
Open the project in IntelliJ IDEA.
Ensure your Java SDK (17+) is properly set up.
Locate and open ToDoApp.java in the src folder.
Run the file (▶) or press Shift + F10.
The GUI will launch—start adding and managing tasks right away!

---

##  Learning Outcomes

- Built a desktop GUI using Java Swing
- Handled UI events with ActionListener and key event listeners
- Applied layout managers like BorderLayout for component organization 
- Designed a user-friendly interface with thoughtful visual styling.

---

##  Licence
This project is licensed under the MIT License—see the LICENSE file for details.

---

##  Author
Bhavesh S. Hirode
MCA Student | Java Full Stack Developer | UI/UX Enthusiast
📧 bhaveshhirode7038@gmail.com  
🔗 LinkedIn - https://www.linkedin.com/in/bhaveshhirode7038/
🔗 GitHub - https://github.com/BhaveshHirode