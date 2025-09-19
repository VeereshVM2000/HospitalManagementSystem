# HospitalManagementSystem
🏥 Hospital Management System (Java + SQLite)

A simple console-based Hospital Management System built in Java with SQLite database.
This project manages patients, appointments, and staff through a clean, menu-driven interface.

✨ Features
👨‍⚕️ Patient Module

Add new patients

View all patients

Update patient details

Delete patient records

📅 Appointment Module

Schedule appointments

View all appointments

Cancel appointments

👩‍💼 Staff Module

Add staff members

View staff list

Delete staff members

🛠️ Tech Stack

Java (Core Java, JDBC)

SQLite (lightweight embedded database)

Eclipse IDE for development

📂 Project Structure
src/
 ├─ hospital/db/
 │   └─ Database.java
 ├─ hospital/modules/
 │   ├─ PatientModule.java
 │   ├─ AppointmentModule.java
 │   └─ StaffModule.java
 └─ hospital/main/
     └─ MainMenu.java

⚙️ Setup & Run

Clone repository

git clone https://github.com/YOUR_USERNAME/HospitalManagementSystem.git
cd HospitalManagementSystem


Open in Eclipse

File → Import → Existing Projects → Browse to this folder.

Add SQLite JDBC Driver

Download sqlite-jdbc
.

In Eclipse: Right-click project → Build Path → Add External Archives → select the JAR.

Run

Right-click MainMenu.java → Run As → Java Application.

A new file hospital.db will be created automatically.

▶️ Sample Run
✅ Database initialized successfully.
--- Hospital Management System ---
1. Patient Module
2. Appointment Module
3. Staff Module
4. Exit
Choose an option: 1
--- Patient Module ---
1. Add Patient
2. View Patients
3. Update Patient
4. Delete Patient
5. Back
Choose an option: 1
Enter Patient Name: Ravi
Enter Age: 30
Enter Gender: Male
Enter Address: Bengaluru
✅ Patient added.


--- Hospital Management System ---
1. Patient Module
2. Appointment Module
3. Staff Module
4. Exit
Choose an option: 1
--- Patient Module ---
1. Add Patient
2. View Patients
3. Update Patient
4. Delete Patient
5. Back
Choose an option: 1
Enter Patient Name: Ravi
Enter Age: 30
Enter Gender: Male
Enter Address: Bengaluru
✅ Patient added.

Example:

Patient added successfully

Viewing all appointments

Staff list

🚀 Future Enhancements :
Add billing & invoice management

Add medicine/inventory module

Create a GUI (JavaFX or Swing) version
