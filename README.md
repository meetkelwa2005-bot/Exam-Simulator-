# Exam Simulator

A desktop-based examination simulation software built with Java Swing, Spring Framework, and Hibernate to conduct timed tests in a simulated exam environment with automatic evaluation.

---

## 🌟 Features
- **Interactive Desktop GUI**: Built using Java Swing, featuring custom forms for splash loading, authentication, and exam dashboards.
- **Audio-Synced Splash Screen**: Animated progress loader (`Flash.java`) integrated with media player sound playback.
- **Student Registration & Authentication**: Secure sign-up and login workflows for students and administrators.
- **Spring-Managed DAO Layer**: Utilizes Spring IoC and `HibernateTemplate` (`LogicalCode.java`) to handle database interactions cleanly.
- **Subject Question Engine**: Dynamic question and answer retrieval mapped by technology (Java, C++).
- **Exam Dashboard**: Interface for navigating through questions, selecting answers, and submitting test attempts.

---

## 🛠️ Tech Stack
- **Programming Language**: Java
- **User Interface**: Java Swing / AWT
- **Frameworks**: Spring Framework (IoC container, DAO support), Hibernate ORM 3+
- **Database & Pooling**: MySQL, Apache Commons DBCP (`BasicDataSource`), JDBC
- **Build System**: Apache Ant, NetBeans Project

---

## 📋 Prerequisites
- **Java Development Kit (JDK)**: JDK 8
- **Database**: MySQL Server 8.0+
- **IDE**: NetBeans IDE or IntelliJ IDEA (with Ant support)

---

## ⚙️ Database Configuration
1. Ensure your local MySQL server is running.
2. In MySQL, create or verify the target schema:
   ```sql
   CREATE DATABASE mysql;
   ```
3. Update database credentials in `src/SpringXMLConfig.xml`:
   ```xml
   <bean id="myDataSource" class="org.apache.commons.dbcp.BasicDataSource">
       <property name="url" value="jdbc:mysql://localhost:3306/mysql"/>
       <property name="driverClassName" value="com.mysql.jdbc.Driver"/>
       <property name="username" value="root"/>
       <property name="password" value="YOUR_PASSWORD"/>
   </bean>
   ```

---

## 🚀 How to Run
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/meetkelwa2005/Exam-Simulator-.git
   cd Exam-Simulator-
   ```
2. **Open in NetBeans IDE**:
   - Open NetBeans → **File → Open Project**.
   - Select the `Exam-Simulator-` project.
3. **Run the Application**:
   - Right-click the project → **Clean and Build**.
   - Set the Main Class to `Flash` (or `examsimulator.ExamSimulator`).
   - Run the project.

---

## 📂 Architecture Overview
- **UI Layer (`src/`)**: Swing forms including `Flash.java`, `LoginWindow.java`, `Student_Signup.java`, `StudentDashboard.java`, and `AdminDashboard.java`.
- **Business & Data Access Layer (`src/spring/dao/`)**: `LogicalCode.java` implementing test retrieval logic, answers evaluation, and student management.
- **Entity Mappings (`src/spr/hib/soft/`)**: Hibernate mapping files (`*.hbm.xml`) for `Student`, `Admin`, `Login`, and `Question`.
- **Spring IoC (`src/SpringXMLConfig.xml`)**: Configures DataSource, `LocalSessionFactoryBean`, `HibernateTemplate`, and DAO beans.

---

## 📄 License
This project is open source and available for educational use.
