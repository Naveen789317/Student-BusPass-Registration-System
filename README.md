# 🚌 Student Bus Pass Registration System

A full-stack **Spring Boot** web application that digitizes the student bus pass registration, verification, approval, and e-pass generation workflow. Students can register, submit pass applications with supporting documents, track approval status, re-apply if rejected, and download a printable e-pass—while administrators review and approve/reject requests from a centralized dashboard.

---

## 🌐 Live Demo

* **Welcome / Home Page:** [https://student-buspass-registration-system.onrender.com/student/](https://student-buspass-registration-system.onrender.com/student/)
* **Login Page:** [https://student-buspass-registration-system.onrender.com/student/login](https://student-buspass-registration-system.onrender.com/student/login)

> *Note: Hosted on Render's Free Tier. The service sleeps after 15 minutes of inactivity, so the first request after a break may take ~50–60 seconds to wake up.*

---

## 🏗️ System Architecture & Workflow

![Student Bus Pass Registration System Architecture](Screenshot%202026-12-24%20221439.png)

### Application Flow
1. **Home Page:** Landing page with Login / Sign Up options.
2. **Student Dashboard:**
   * **Registration Form:** Submit personal details (Name, USN, College Name, Aadhaar Number, Phone, Email, Father's & Mother's Name), route details (From, To, Via 1, Via 2), fee, and document uploads (Photo, College Fee Receipt, College ID / Govt ID).
   * **Check Status:** View real-time status (`Approved` / `Rejected`). If rejected, students can use the **Re-apply** option.
   * **Download E-BusPass:** Access and print the generated digital bus pass containing student details, photo, route, and validity date.
3. **Admin Dashboard:** View incoming Bus Pass Requests with validity dates and take action to **Approve** or **Reject** applications.

---

## ✨ Key Features

* **Role-Based Access:** Separate workflows for **Students** and **Admins**.
* **End-to-End Pass Management:** Registration, application submission, document upload, status tracking, and re-application support.
* **Printable E-Pass:** Generates a clean, ready-to-print digital bus pass upon approval.
* **Cloud Database Integration:** Persistent MySQL-compatible storage using **TiDB Cloud Starter** with automatic table creation via Hibernate.
* **Containerized Deployment:** Packaged as a Dockerized `.war` application and deployed live on **Render**.

---

## 🛠️ Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot (Spring MVC, Spring Data JPA, Hibernate) |
| **Frontend** | Thymeleaf, HTML5, CSS3, Bootstrap, JavaScript |
| **Database** | MySQL (Local Development) / TiDB Cloud Starter — AWS Singapore (Production) |
| **Build & Packaging** | Maven (`.war` packaging) |
| **Containerization** | Docker (`maven:3.9-eclipse-temurin-17` & `eclipse-temurin:17-jre`) |
| **Hosting** | Render (Web Service, Free Tier) |

---

## 🗄️ Database Schema (`studentPass_db`)

Hibernate automatically creates the following tables on startup:

* **`student_details`** — Stores user accounts (`id`, `name`, `email`, `password`, `phone`, `role`).
* **`pass_application`** — Stores student bus pass applications, route details, uploaded document info, validity dates, and approval status.
* **`announcement`** — Stores notices and announcements.

---

## ⚙️ Environment Variables (Production)

To run this application on Render or any cloud platform with TiDB Cloud, configure these three environment variables:

| Key | Description |
| :--- | :--- |
| `DB_URL` | `jdbc:mysql://<TIDB_HOST>:4000/studentPass_db?sslMode=VERIFY_IDENTITY&useSSL=true&requireSSL=true` |
| `DB_USERNAME` | Your TiDB Cloud database username |
| `DB_PASSWORD` | Your TiDB Cloud database password |

---

## 💻 Running Locally

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Naveen789317/Student-BusPass-Registration-System.git](https://github.com/Naveen789317/Student-BusPass-Registration-System.git)
   cd Student-BusPass-Registration-System
   👨‍💻 Author
Chinnathimmannagari Naveen Kumar Reddy
