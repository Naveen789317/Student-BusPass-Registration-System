# 🚌 Student Bus Pass Registration System

A full-stack web application built with **Spring Boot**, **Thymeleaf**, **Hibernate (JPA)**, and **MySQL** that digitizes student bus pass applications, admin approvals, status tracking, and printable E-Pass generation.

---

## 🌐 Live Demo

* **Welcome Page:** [https://student-buspass-registration-system.onrender.com/student/](https://student-buspass-registration-system.onrender.com/student/)
* **Login Page:** [https://student-buspass-registration-system.onrender.com/student/login](https://student-buspass-registration-system.onrender.com/student/login)

> **Note:** Hosted on Render's free tier, so the first request after ~15 minutes of inactivity may take **50–60 seconds** to wake up.

---

## 🏗️ System Architecture & Workflow

![Student Bus Pass Registration System Architecture](./architecture.png)

### Application Flow
1. **Home Page:** Landing page with **Login / SignUp** options.
2. **Student Dashboard:**
   * **Registration Form:** Submit personal details (Name, USN, College Name, Aadhar Number, Phone, Email, Parents' Names), route details (From, Via 1, Via 2, To), fee, and document uploads (Photo, College Fee Receipt, College ID / Govt ID).
   * **Check Status:** View real-time application status (**Approved** / **Rejected**) with a **Re-apply** option if rejected.
   * **Download E-BusPass:** View and print the generated digital E-Pass displaying student details, photo, route, and validity date.
3. **Admin Dashboard:**
   * View all incoming bus pass requests with validity dates.
   * **Approve** or **Reject** student applications in one click.

---

## ✨ Key Features

* **Student Authentication:** Secure registration and login system with role-based access (`STUDENT` / `ADMIN`).
* **Online Pass Application:** Complete multi-field bus pass registration form with route selection (`From`, `Via 1`, `Via 2`, `To`) and document uploads.
* **Application Status Tracking:** Students can check whether their pass is Approved or Rejected and re-apply if needed.
* **Printable E-Pass:** Generates a clean, ready-to-print digital bus pass containing the student's photo, USN, route, and valid date.
* **Admin Panel:** Dedicated dashboard for administrators to review requests and approve/reject passes.
* **Announcements:** Database-backed announcement table for sharing updates with students.
* **Cloud Deployed:** Live 24/7 (with auto-sleep on idle) using **Render** (Docker) and **TiDB Cloud** (MySQL-compatible serverless database).

---

## 🛠️ Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot, Spring MVC, Spring Data JPA (Hibernate) |
| **Frontend** | Thymeleaf, HTML5, CSS3, JavaScript |
| **Database** | MySQL (Local) / TiDB Cloud Starter (Production) |
| **Build Tool** | Maven (`.war` packaging) |
| **Containerization** | Docker (Eclipse Temurin 17 JRE) |
| **Hosting** | Render (Web Service) + TiDB Cloud (Database) |
| **IDE & Tools** | Spring Tool Suite (STS), Git, GitHub |

---

## 🗄️ Database Schema (`studentPass_db`)

| Table | Purpose |
| :--- | :--- |
| `student_details` | Stores student & admin accounts (`id`, `name`, `email`, `password`, `phone`, `role`) |
| `pass_application` | Stores submitted bus pass applications, routes, documents, and approval status |
| `announcement` | Stores system announcements visible to students |

---

## ⚙️ Run Locally

### Prerequisites
* Java 17+
* Maven
* MySQL Server
* Spring Tool Suite (STS) or IntelliJ / Eclipse

### Steps
1. **Clone the repository**
   ```bash
   git clone [https://github.com/Naveen789317/Student-BusPass-Registration-System.git](https://github.com/Naveen789317/Student-BusPass-Registration-System.git)
   cd Student-BusPass-Registration-System
