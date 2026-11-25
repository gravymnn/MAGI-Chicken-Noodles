
# MAGI Chicken Noodles
## Student Timetable and Schedule Management System

A Java-based application designed to help students organize, manage, and monitor their class schedules and academic activities efficiently.

---

## 1. Project Title

**Student Timetable and Schedule Management System**

Developed by: **MAGI Chicken Noodles**

---

## 2. Project Description

The Student Timetable and Schedule Management System is a Java-based application developed to help students manage their academic schedules in an organized and convenient way.

Managing class schedules, meetings, project deadlines, and personal tasks can sometimes become difficult, especially when students have multiple academic activities. This system provides a centralized platform where users can add, view, edit, delete, and manage their schedules.

It also includes schedule conflict detection to identify overlapping activities and a JSON-based storage feature to save and load schedule information, allowing users to access their saved schedules even after closing and reopening the application.

The system aims to make academic schedule management easier, more organized, and more efficient for students.

---

## 3. Problem Being Addressed

Students often experience difficulties managing their academic schedules, especially when handling multiple subjects, class times, meetings, project deadlines, and personal activities.

Using handwritten timetables or separate notes can result in confusion, forgotten schedules, and overlapping activities. Students may also find it difficult to update their schedules whenever changes occur.

The Student Timetable and Schedule Management System addresses these problems by providing a centralized application where students can organize and manage their schedules efficiently. Through its schedule management and conflict detection features, users can keep track of their activities and identify possible overlapping schedules.

---

## 4. Project Objectives

The main objective of this project is to develop a Java-based application that helps students organize, manage, and monitor their class schedules and academic activities efficiently.

Specifically, the project aims to:

- Allow students to add and save their subject and class schedules.
- Provide an organized view of class timetables.
- Allow users to update and delete existing schedules.
- Identify and prevent overlapping class schedules.
- Allow users to clear all saved schedules when needed.
- Develop a user-friendly interface that allows students to access the system's features easily.

---

## 5. Target Users

The system is intended for the following users:

- **College Students** – Can use the system to organize their class schedules, subjects, and academic activities.
- **Student Leaders and Organization Officers** – Can manage different schedules, such as regular classes, meetings, projects, and personal tasks while checking for possible schedule conflicts.

---

## 6. Main Features

The system provides the following features:

- **Add Schedules** – Allows users to add new class schedules, meetings, projects, and personal tasks.
- **View Schedules** – Displays all saved schedules in an organized format.
- **Edit Schedules** – Allows users to modify or update existing schedule information.
- **Delete Schedules** – Allows users to remove a selected schedule from the system.
- **Clear All Schedules** – Allows users to remove all saved schedules at once.
- **Saved Schedules** – Saves schedule information using JSON storage so it can be loaded again when the application is reopened.
- **Schedule Conflict Detection** – Checks for overlapping schedules to help prevent time conflicts.

---

## 7. Technologies Used

The following technologies and tools are used in developing the application:

- **Programming Language:** Java
- **Data Storage:** JSON
- **JSON Library:** Gson
- **Data Handling:** Arrays
- **Development Approach:** Object-Oriented Programming (OOP)
- **Version Control:** Git and GitHub

---

## 8. Team Members and Roles

**Team Name:** MAGI Chicken Noodles

**Section:** IT-2104

| No. | Team Member | GitHub Username | Assigned Role |
|---|---|---|---|
| 1 | Buelo, Margareth Allaen A. | [@mxrgarth](https://github.com/mxrgarth) | Documentation, System/Design Lead |
| 2 | Dimalibot, Adriel Lauren M. | [@evrluv](https://github.com/evrluv) | Project Leader, Lead Programmer, System/Design Lead, Documentation |
| 3 | Domingo, Gwyneth Chloe D. | [@gwysteria](https://github.com/gwysteria) | Documentation, System/Design Lead |
| 4 | Perez, Immanuel Kit A. | [@gravymnn](https://github.com/gravymnn) | Lead Programmer, System/Design Lead |

---

## 9. OOP Concepts Demonstrated
The project demonstrates the following Java and Object-Oriented Programming concepts:

- **Classes and Objects**: Classes represent the different components of the system, such as schedules, schedule managers, and storage. Objects are created from these classes to manage schedule information.
- **Encapsulation**: Private attributes are used to protect schedule information. Public getter and setter methods provide controlled access to these attributes.
- **Abstraction**: Abstract classes such as `Schedule` and `TimedSchedule` define common structures and methods for different schedule types.
- **Inheritance**: Schedule subclasses inherit common attributes and methods from their parent classes to promote code reuse.
- **Polymorphism**: Methods such as `getType()` and `getDetails()` behave differently depending on the type of schedule object.
- **Exception Handling**: Try-catch statements are used to handle invalid inputs and possible errors during program execution.
- **Arrays and Data Handling**: Arrays are used to store and manage schedule objects. Schedules are organized and sorted based on their dates and times.

---

## 10. Instructions for Running the Program

Follow these steps to download and run the project:

1. Clone the GitHub repository:

   ```bash
   git clone https://github.com/gravymnn/MAGI-Chicken-Noodles.git
   ```

2. Open the downloaded project folder using a Java IDE such as IntelliJ IDEA, Eclipse, or NetBeans.

3. Make sure that the Java Development Kit (JDK) is installed on your computer.

4. Configure the required Gson library for JSON storage.

5. Locate the main Java file, `Main.java`.

6. Run the application.

**Note:** Make sure all required dependencies are properly configured before running the application. The exact setup may depend on the project's build configuration.

---

## 11. Sample Screenshots

Screenshots of the application's interface and features are provided below.
These screenshots demonstrate the system's main functionalities and provide a visual representation of the application.

- Main Interface
![Main Interface](screenshots/main-menu.png)

- Add Schedule
![Add Schedule](screenshots/add-schedule.png)

- Edit Schedules
![Edit Schedules](screenshots/edit-schedule.png)

- Delete Schedules
![Delete Schedules](screenshots/delete-schedule.png)

- Schedule Conflict
![Schedule Conflict](screenshots/schedule-conflict.png)
---

## 12. Known Limitations

The system focuses mainly on organizing and managing students' academic schedules. The following features are outside the scope of the project:

- No automatic synchronization with Google Calendar or other external calendar applications.
- No real-time notifications or reminders through SMS or email.
- No simultaneous schedule management by multiple users.
- No online account registration or login system.
- No cloud-based data storage.
- No automatic retrieval of class schedules from the university's official enrollment system.
- Schedule information must be entered manually by the user.

---

## 13. Future Improvements

The system may be improved in the future by adding the following features:

- **Calendar Integration** – Allow users to synchronize their schedules with Google Calendar or other calendar applications.
- **Notification and Reminder System** – Provide reminders for upcoming classes, meetings, and project deadlines.
- **User Authentication** – Add login and registration features to support individual user accounts.
- **Cloud-Based Storage** – Allow users to access their saved schedules across different devices.
- **Improved User Interface** – Further enhance the application's design and navigation for a better user experience.
- **Automatic Schedule Importing** – Allow users to import their class schedules instead of entering them manually.

---

## 14. Project Contributors

The Student Timetable and Schedule Management System was developed by the following members of MAGI Chicken Noodles:

| Contributor | GitHub Profile |
|---|---|
| Buelo, Margareth Allaen A. | [mxrgarth](https://github.com/mxrgarth) |
| Dimalibot, Adriel Lauren M. | [evrluv](https://github.com/evrluv) |
| Domingo, Gwyneth Chloe D. | [gwysteria](https://github.com/gwysteria) |
| Perez, Immanuel Kit A. | [gravymnn](https://github.com/gravymnn) |

---

## GitHub Repository

**Repository Name:** MAGI Chicken Noodles

**Repository Link:** [https://github.com/gravymnn/MAGI-Chicken-Noodles](https://github.com/gravymnn/MAGI-Chicken-Noodles)

---

**Course:** Object-Oriented Programming  
**Section:** IT-2104  
**Academic Year:** 2026–2027  
**Semester:** 1st Semester  
**Instructor:** Mr. Jayson Abratique

---

**Developed by MAGI Chicken Noodles**
